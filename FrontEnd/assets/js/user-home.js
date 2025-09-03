// User home page functionality
document.addEventListener('DOMContentLoaded', function() {
    // Kiểm tra đăng nhập
    const user = AuthService.checkAuth();
    
    if (user) {
        // Hiển thị thông tin user
        displayUserInfo(user);
        // Hiển thị thông tin user ở menu trái
         const avatarChar = user.avatarPath ? '' : user.userFullName.charAt(0).toUpperCase();
        document.getElementById('userAvatar').textContent = avatarChar;
        document.getElementById('userName').textContent = user.userFullName;
        document.getElementById('userEmail').textContent = user.email;
        // Hiển thị giao diện chọn trường đại học mặc định
        showUniversityList();
    }

    // Xử lý menu
    document.getElementById('menu-universities').onclick = function() {
        setActiveMenu(this);
        showUniversityList();
    };
    document.getElementById('menu-joined-topics').onclick = function() {
        setActiveMenu(this);
        showJoinedTopics();
    };
});

function displayUserInfo(user) {
    const userInfoDiv = document.getElementById('userInfo');
    if (userInfoDiv) {
        userInfoDiv.innerHTML = `
            <p>Xin chào: ${user.userFullName}</p>
            <p>Email: ${user.email}</p>
            <p>Role: ${user.role}</p>
        `;
    }
}

function setActiveMenu(btn) {
    document.querySelectorAll('.menu-list button').forEach(b => b.classList.remove('active'));
    btn.classList.add('active');
}

function showUniversityList() {
    // Gọi API lấy danh sách trường đại học và render ra mainContent
    const main = document.getElementById('mainContent');
    main.innerHTML = `<h2>Trang chủ</h2><div class="card-list" id="universityList"></div>`;
    fetch('http://localhost:8080/api/universities')
        .then(res => {
            if (!res.ok) throw new Error('Lỗi tải danh sách trường đại học');
            return res.json();
        })
        .then(data => {
            const list = document.getElementById('universityList');
            if (!Array.isArray(data) || data.length === 0) {
                list.innerHTML = "<p>Không có trường đại học nào.</p>";
                return;
            }
            list.innerHTML = data.map(u => `
                <div class='card' onclick='showTopicList(${u.universityID}, "${(u.universityName || '').replace(/"/g, '&quot;')}")'>
                    <h3>${u.universityName}</h3>
                    <p>${u.address || ''}</p>
                </div>
            `).join('');
        })
        .catch(err => {
            console.error(err);
            const list = document.getElementById('universityList');
            if (list) list.innerHTML = "<p>Lỗi tải danh sách trường đại học.</p>";
        });
}

function showTopicList(universityId, universityName) {
    // Hiển thị danh sách chủ đề của trường
    const main = document.getElementById('mainContent');
    main.innerHTML = `<button class='btn-back' onclick='showUniversityList()'>&larr; Quay lại</button><h2>${universityName}</h2><div class="card-list" id="topicList"></div>`;
    fetch(`http://localhost:8080/api/topics/university/${universityId}`)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById('topicList');
            if (!Array.isArray(data) || data.length === 0) {
                list.innerHTML = "<p>Không có chủ đề nào.</p>";
                return;
            }
            list.innerHTML = data.map(t => `
                <div class='card' onclick='showTopicDetail(${JSON.stringify(t)})'>
                    <h3>${t.title}</h3>
                    <p>${t.description}</p>
                </div>
            `).join('');
        })
        .catch(err => {
            console.error(err);
            const list = document.getElementById('topicList');
            if (list) list.innerHTML = "<p>Lỗi tải danh sách chủ đề.</p>";
        });
}

function showTopicDetail(topic) {
    if (typeof topic === 'string') topic = JSON.parse(topic);
    const main = document.getElementById('mainContent');
    main.innerHTML = `
        <button class='btn-back' onclick='showTopicList(${topic.universityId}, "${topic.universityName}")'>&larr; Quay lại</button>
        <div class='topic-detail'>
            <h2>${topic.title}</h2>
            <p>${topic.description}</p>
            <div class='topic-actions' id='topicActions'></div>
        </div>
    `;
    // Kiểm tra đã tham gia chưa
    fetch(`http://localhost:8080/api/topics/${topic.id}/joined`)
        .then(res => res.json())
        .then(joined => {
            const actions = document.getElementById('topicActions');
            if (joined) {
                actions.innerHTML = `<button onclick='showChatBox(${JSON.stringify(topic)})'>Vào khung chat</button>`;
            } else {
                actions.innerHTML = `<button onclick='joinTopic(${topic.id})'>Tham gia chủ đề</button>`;
            }
        });
}

function joinTopic(topicId) {
    fetch(`http://localhost:8080/api/topics/${topicId}/join`, {
        method: 'POST'
    })
        .then(res => res.json())
        .then(() => {
            alert('Tham gia thành công!');
            // Reload lại chi tiết chủ đề
            fetch(`http://localhost:8080/api/topics/${topicId}`)
                .then(res => res.json())
                .then(showTopicDetail);
        });
}

function showChatBox(topic) {
    if (typeof topic === 'string') topic = JSON.parse(topic);
    const main = document.getElementById('mainContent');
    main.innerHTML = `
        <button class='btn-back' onclick='showTopicDetail(${JSON.stringify(topic)})'>&larr; Quay lại</button>
        <div class='chat-box' id='chatBox'>
            <div class='chat-messages' id='chatMessages'></div>
            <form class='chat-input' id='chatForm'>
                <input type='text' id='chatInput' placeholder='Nhập tin nhắn...'>
                <button type='submit'>Gửi</button>
            </form>
        </div>
        <button class='btn-exit-topic' onclick='exitTopic(${topic.id})'>Thoát chủ đề</button>
    `;
    // Lấy tin nhắn
    fetch(`http://localhost:8080/api/messages/topic/${topic.id}`)
        .then(res => res.json())
        .then(msgs => {
            const msgBox = document.getElementById('chatMessages');
            msgBox.innerHTML = msgs.map(m => `
                <div class='chat-message${m.isMine ? ' user' : ''}'>
                    <div class='msg-content'>${m.content}</div>
                </div>
            `).join('');
            msgBox.scrollTop = msgBox.scrollHeight;
        });
    // Gửi tin nhắn
    document.getElementById('chatForm').onsubmit = function(e) {
        e.preventDefault();
        const input = document.getElementById('chatInput');
        const content = input.value.trim();
        if (!content) return;
        fetch(`http://localhost:8080/api/messages`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({topicId: topic.id, content})
        }).then(() => {
            input.value = '';
            showChatBox(topic);
        });
    };
}

function exitTopic(topicId) {
    fetch(`http://localhost:8080/api/topics/${topicId}/exit`, {
        method: 'POST'
    })
        .then(res => res.json())
        .then(() => {
            alert('Đã thoát chủ đề!');
            showJoinedTopics();
        });
}

function showJoinedTopics() {
    document.getElementById('mainContent').innerHTML = `<h2>Chủ đề đã tham gia</h2><div class='card-list' id='joinedTopicsPageList'></div>`;
    fetch('http://localhost:8080/api/topics/joined')
        .then(res => {
            if (!res.ok) throw new Error('Lỗi tải danh sách chủ đề đã tham gia');
            return res.json();
        })
        .then(data => {
            const list = document.getElementById('joinedTopicsPageList');
            if (!Array.isArray(data) || data.length === 0) {
                list.innerHTML = "<p>Bạn chưa tham gia chủ đề nào.</p>";
                return;
            }
            list.innerHTML = data.map(t => `
                <div class='card'>
                    <h3>${t.title}</h3>
                    <p>${t.description}</p>
                    <button onclick='showChatBox(${JSON.stringify(t)})'>Vào chat</button>
                    <button onclick='exitTopic(${t.id})'>Thoát</button>
                </div>
            `).join('');
        })
        .catch(err => {
            console.error(err);
            const list = document.getElementById('joinedTopicsPageList');
            if (list) list.innerHTML = "<p>Lỗi tải danh sách chủ đề đã tham gia.</p>";
        });
}

function logout() {
    AuthService.logout();
}
