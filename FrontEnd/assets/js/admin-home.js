// Admin home page functionality
document.addEventListener('DOMContentLoaded', function() {
    // Kiểm tra quyền admin
    const user = AuthService.checkAdminRole();
    
    if (user) {
        // Hiển thị thông tin user
        displayUserInfo(user);
        // Hiển thị thông tin admin ở menu trái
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
    const main = document.getElementById('mainContent');
    if (!main) {
        console.error('Không tìm thấy mainContent');
        return;
    }
    main.innerHTML = `<h2 class="page-title">Trang chủ</h2><div class="card-list" id="universityList"></div>`;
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
                <div class='card' onclick='showTopicList(${u.uniID}, "${(u.uniName || '').replace(/"/g, '&quot;')}")'>
                    <h3>${u.uniName}</h3>
                    <h4>${u.uniShortName || ''}</h4>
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
    main.innerHTML = `<button class='btn-back' onclick='showUniversityList()'>&larr; Quay lại</button><h2 class="page-title">${universityName}</h2>
        <button class='btn-create-topic' onclick='showCreateTopicForm(${universityId}, "${(universityName || '').replace(/"/g, '&quot;')}")'>Tạo chủ đề mới</button>
        <div class="card-list" id="topicList"></div>`;
    fetch(`http://localhost:8080/api/topics/university/${universityId}`)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById('topicList');
            if (!Array.isArray(data) || data.length === 0) {
                list.innerHTML = "<p>Không có chủ đề nào.</p>";
                return;
            }
            list.innerHTML = data.map(t => `
                <div class='card'>
                    <h3>${t.title || 'Không có tiêu đề'}</h3>
                    <p>${t.description || ''}</p>
                    <button onclick='confirmJoinTopic(${JSON.stringify(t)})'>Tham gia</button>
                </div>
            `).join('');
        });
}

// Xác nhận tham gia chủ đề
function confirmJoinTopic(topic) {
    if (typeof topic === 'string') topic = JSON.parse(topic);
    
    // Hiển thị modal đẹp
    const modal = document.getElementById('confirmModal');
    const modalTitle = document.getElementById('modalTitle');
    const modalMessage = document.getElementById('modalMessage');
    const modalConfirm = document.getElementById('modalConfirm');
    const modalCancel = document.getElementById('modalCancel');
    
    modalTitle.textContent = 'Xác nhận tham gia chủ đề';
    modalMessage.textContent = `Bạn có muốn tham gia chủ đề "${topic.title || 'Không có tiêu đề'}" không?`;
    
    // Xóa event listeners cũ
    modalConfirm.onclick = null;
    modalCancel.onclick = null;
    
    // Xử lý sự kiện nút Tham gia
    modalConfirm.onclick = function() {
        hideModal();
        joinTopic(topic);
    };
    
    // Xử lý sự kiện nút Hủy
    modalCancel.onclick = function() {
        hideModal();
    };
    
    // Hiển thị modal
    showModal();
}

// Hiển thị modal
function showModal() {
    const modal = document.getElementById('confirmModal');
    modal.classList.add('show');
    
    // Đóng modal khi click bên ngoài
    modal.onclick = function(e) {
        if (e.target === modal) {
            hideModal();
        }
    };
    
    // Đóng modal khi nhấn ESC
    const escHandler = function(e) {
        if (e.key === 'Escape') {
            hideModal();
            document.removeEventListener('keydown', escHandler);
        }
    };
    document.addEventListener('keydown', escHandler);
}

// Ẩn modal
function hideModal() {
    const modal = document.getElementById('confirmModal');
    modal.classList.remove('show');
    
    // Xóa event listeners
    modal.onclick = null;
    
    // Xóa event listeners của buttons
    const modalConfirm = document.getElementById('modalConfirm');
    const modalCancel = document.getElementById('modalCancel');
    if (modalConfirm) modalConfirm.onclick = null;
    if (modalCancel) modalCancel.onclick = null;
}

// Tham gia chủ đề và vào khung chat
function joinTopic(topic) {
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) return alert('Không tìm thấy thông tin người dùng!');
    fetch('http://localhost:8080/api/topic-members', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({
            id: {
                topic: topic.id || topic.topicID, 
                user: user.userID
            }
        })
    })
    .then(res => {
        if (res.ok) {
            alert('Tham gia thành công!');
            showChatBox(topic);
        } else {
            alert('Tham gia thất bại!');
        }
    });
}

function showTopicDetail(topic) {
    if (typeof topic === 'string') topic = JSON.parse(topic);
    const main = document.getElementById('mainContent');
    main.innerHTML = `
        <button class='btn-back' onclick='showTopicList(${topic.universityId || topic.universityID}, "${topic.universityName || ''}")'>&larr; Quay lại</button>
        <div class='topic-detail'>
            <h2>${topic.title || 'Không có tiêu đề'}</h2>
            <p>${topic.description || ''}</p>
            <div class='topic-actions' id='topicActions'></div>
        </div>
    `;
    // Kiểm tra đã tham gia chưa
    const user = JSON.parse(localStorage.getItem('user'));
    if (user) {
        fetch(`http://localhost:8080/api/topic-members/check/${topic.id || topic.topicID}/${user.userID}`)
            .then(res => res.json())
            .then(joined => {
                const actions = document.getElementById('topicActions');
                let btns = '';
                if (joined) {
                    btns += `<button onclick='showChatBox(${JSON.stringify(topic)})'>Vào khung chat</button>`;
                    btns += `<button onclick='confirmExitTopic(${topic.id || topic.topicID})'>Thoát chủ đề</button>`;
                } else {
                    btns += `<button onclick='confirmJoinTopic(${JSON.stringify(topic)})'>Tham gia</button>`;
                }
                // Admin luôn có quyền xóa chủ đề
                btns += `<button class='btn-delete-topic' onclick='confirmDeleteTopic(${topic.id || topic.topicID})'>Xóa chủ đề</button>`;
                actions.innerHTML = btns;
            });
    }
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
        <button class='btn-exit-topic' onclick='confirmExitTopic(${topic.id || topic.topicID})'>Thoát chủ đề</button>
        <button class='btn-delete-topic' onclick='confirmDeleteTopic(${topic.id || topic.topicID})'>Xóa chủ đề</button>
    `;
    // Lấy tin nhắn
    fetch(`http://localhost:8080/api/messages/topic/${topic.id || topic.topicID}`)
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
            body: JSON.stringify({topicId: topic.id || topic.topicID, content})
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

function showJoinedTopics() {
    document.getElementById('mainContent').innerHTML = `<h2>Chủ đề đã tham gia</h2><div class='card-list' id='joinedTopicsPageList'></div>`;
    // Lấy userId từ localStorage (giả sử AuthService lưu user)
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) return;
    
    // Gọi API để lấy danh sách chủ đề đã tham gia
    fetch(`http://localhost:8080/api/topic-members/user/${user.userID}`)
        .then(res => res.json())
        .then(topicMembers => {
            if (!Array.isArray(topicMembers) || topicMembers.length === 0) {
                document.getElementById('joinedTopicsPageList').innerHTML = "<p>Bạn chưa tham gia chủ đề nào.</p>";
                return;
            }
            
            // Lấy thông tin chi tiết của từng chủ đề
            const topicPromises = topicMembers.map(tm => 
                fetch(`http://localhost:8080/api/topics/${tm.id.topic}`).then(res => res.json())
            );
            
            Promise.all(topicPromises).then(topics => {
                const list = document.getElementById('joinedTopicsPageList');
                list.innerHTML = topics.map(t => `
                    <div class='card'>
                        <h3>${t.title || 'Không có tiêu đề'}</h3>
                        <p>${t.description || ''}</p>
                        <button onclick='showChatBox(${JSON.stringify(t)})'>Vào chat</button>
                        <button onclick='confirmExitTopic(${t.topicID})'>Thoát</button>
                        <button class='btn-delete-topic' onclick='confirmDeleteTopic(${t.topicID})'>Xóa</button>
                    </div>
                `).join('');
            });
        })
        .catch(err => {
            console.error('Lỗi tải danh sách chủ đề đã tham gia:', err);
            document.getElementById('joinedTopicsPageList').innerHTML = "<p>Lỗi tải danh sách chủ đề đã tham gia.</p>";
        });
}

function showCreateTopicForm(universityId, universityName) {
    const main = document.getElementById('mainContent');
    main.innerHTML = `
        <button class='btn-back' onclick='showUniversityList()'>&larr; Quay lại</button>
        <h2>Tạo chủ đề mới cho trường: ${universityName}</h2>
        <form id='createTopicForm'>
            <label>Tiêu đề chủ đề:</label><br>
            <input type='text' id='topicTitle' required><br>
            <label>Mô tả:</label><br>
            <textarea id='topicDescription' required></textarea><br>
            <button type='submit'>Tạo chủ đề</button>
        </form>
    `;
    document.getElementById('createTopicForm').onsubmit = function(e) {
        e.preventDefault();
        const title = document.getElementById('topicTitle').value.trim();
        const description = document.getElementById('topicDescription').value.trim();
        if (!title || !description) return alert('Vui lòng nhập đủ thông tin!');
        const user = JSON.parse(localStorage.getItem('user'));
        if (!user) return alert('Không tìm thấy thông tin người dùng!');
        fetch('http://localhost:8080/api/topics', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({
                title: title,
                description: description,
                university: { uniID: universityId },
                createBy: { userID: user.userID }
            })
        })
        .then(res => {
            if (res.ok) {
                alert('Tạo chủ đề thành công!');
                showTopicList(universityId, universityName);
            } else {
                alert('Tạo chủ đề thất bại!');
            }
        });
    };
}

function logout() {
    AuthService.logout();
}
