// Login page functionality
document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    const messageDiv = document.getElementById('message');

    loginForm.addEventListener('submit', async function(e) {
        e.preventDefault();
        
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        
        try {
            const data = await AuthService.login(email, password);
            
            if (data.message === 'Đăng nhập thành công') {
                // Lưu thông tin user vào localStorage
                AuthService.saveUserToStorage(data.user);
                
                // Chuyển hướng dựa trên role
                AuthService.redirectBasedOnRole(data.user.role);
            } else {
                messageDiv.innerHTML = '<p style="color: red;">' + data.message + '</p>';
            }
        } catch (error) {
            messageDiv.innerHTML = '<p style="color: red;">' + error.message + '</p>';
        }
    });
});
