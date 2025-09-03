// Admin home page functionality
document.addEventListener('DOMContentLoaded', function() {
    // Kiểm tra quyền admin
    const user = AuthService.checkAdminRole();
    
    if (user) {
        // Hiển thị thông tin user
        displayUserInfo(user);
        // Hiển thị thông tin admin ở menu trái
        const avatarChar = user.avatarPath ? '' : user.userFullName.charAt(0).toUpperCase();
        document.getElementById('adminAvatar').textContent = avatarChar;
        document.getElementById('adminName').textContent = user.userFullName;
        document.getElementById('adminEmail').textContent = user.email;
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
    const main = document.getElementById('mainContent');
    if (!main) {
        console.error('Không tìm thấy mainContent');
        return;
    }
    main.innerHTML = `<h2>Trang chủ</h2><div class="card-list" id="universityList"></div>`;
    fetch('http://localhost:8080/api/universities')
        .then(res => {
            if (!res.ok) throw new Error('Lỗi tải danh sách trường đại học');
            return res.json();
        })
        .then(data => {
            const list = document.getElementById('universityList');
            if (!list) {
                console.error('Không tìm thấy universityList');
                return;
            }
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
    const main = document.getElementById('mainContent');
    main.innerHTML = `<button class='btn-back' onclick='showUniversityList()'>&larr; Quay lại</button><h2>${universityName}</h2><div class="card-list" id="topicList"></div>`;
    fetch(`http://localhost:8080/api/topics/university/${universityId}`)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById('topicList');
            list.innerHTML = data.map(t => `
                <div class='card' onclick='showTopicDetail(${JSON.stringify(t)})'>
                    <h3>${t.title}</h3>
                    <p>${t.description}</p>
                </div>
            `).join('');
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
            let btns = '';
            if (joined) {
                btns += `<button onclick='showChatBox(${JSON.stringify(topic)})'>Vào khung chat</button>`;
                btns += `<button onclick='confirmExitTopic(${topic.id})'>Thoát chủ đề</button>`;
            } else {
                btns += `<button onclick='confirmJoinTopic(${topic.id})'>Tham gia chủ đề</button>`;
            }
            // Admin luôn có quyền xóa chủ đề
            btns += `<button class='btn-delete-topic' onclick='confirmDeleteTopic(${topic.id})'>Xóa chủ đề</button>`;
            actions.innerHTML = btns;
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
        <button class='btn-exit-topic' onclick='confirmExitTopic(${topic.id})'>Thoát chủ đề</button>
        <button class='btn-delete-topic' onclick='confirmDeleteTopic(${topic.id})'>Xóa chủ đề</button>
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

function confirmDeleteTopic(topicId) {
    if (confirm('Bạn có chắc chắn muốn xóa chủ đề này? Hành động này không thể hoàn tác!')) {
        deleteTopic(topicId);
    }
}

function deleteTopic(topicId) {
    fetch(`http://localhost:8080/api/topics/${topicId}`, {
        method: 'DELETE'
    })
        .then(res => {
            if (res.ok) {
                alert('Đã xóa chủ đề thành công!');
                showUniversityList();
            } else {
                alert('Xóa chủ đề thất bại!');
            }
        });
}

function confirmExitTopic(topicId) {
    if (confirm('Bạn có chắc chắn muốn thoát chủ đề này?')) {
        exitTopic(topicId);
    }
}

function exitTopic(topicId) {
    // Lấy userId từ localStorage (giả sử AuthService lưu user)
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) return;
    fetch(`http://localhost:8080/api/topic-members/${topicId}/${user.userID}`, {
        method: 'DELETE'
    })
        .then(res => {
            if (res.ok) {
                alert('Đã thoát chủ đề!');
                showJoinedTopics();
            } else {
                alert('Thoát chủ đề thất bại!');
            }
        });
}

function confirmJoinTopic(topicId) {
    if (confirm('Bạn có muốn tham gia chủ đề này không?')) {
        joinTopic(topicId);
    }
}

function joinTopic(topicId) {
    // Lấy userId từ localStorage (giả sử AuthService lưu user)
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) return;
    fetch('http://localhost:8080/api/topic-members', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({id: {topic: topicId, user: user.userID}})
    })
    .then(res => res.json())
    .then(() => {
        alert('Tham gia thành công!');
        fetch(`http://localhost:8080/api/topics/${topicId}`)
            .then(res => res.json())
            .then(showTopicDetail);
    });
}

function showJoinedTopics() {
    document.getElementById('mainContent').innerHTML = `<h2>Chủ đề đã tham gia</h2><div class='card-list' id='joinedTopicsPageList'></div>`;
    // Lấy userId từ localStorage (giả sử AuthService lưu user)
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) return;
    fetch(`http://localhost:8080/api/topics/user/${user.userID}`)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById('joinedTopicsPageList');
            list.innerHTML = data.map(t => `
                <div class='card'>
                    <h3>${t.title}</h3>
                    <p>${t.description}</p>
                    <button onclick='showChatBox(${JSON.stringify(t)})'>Vào chat</button>
                    <button onclick='confirmExitTopic(${t.id})'>Thoát</button>
                    <button class='btn-delete-topic' onclick='confirmDeleteTopic(${t.id})'>Xóa</button>
                </div>
            `).join('');
        });
}

function logout() {
    AuthService.logout();
}
