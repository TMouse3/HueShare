// Register page functionality
document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('registerForm');
    const msg = document.getElementById('message');

    form.addEventListener('submit', async function(e) {
        e.preventDefault();

        const userFullName = document.getElementById('userFullName').value.trim();
        const email = document.getElementById('email').value.trim();
        const password = document.getElementById('password').value;

        if (!userFullName || !email || !password) {
            msg.innerHTML = '<p style="color:red;">Vui lòng nhập đầy đủ thông tin.</p>';
            return;
        }

        try {
            const data = await AuthService.register({ userFullName, email, password });

            if (data.user) {
                msg.innerHTML = '<p style="color:green;">Đăng ký thành công! Đang chuyển tới đăng nhập...</p>';
                setTimeout(() => {
                    window.location.href = 'dang-nhap.html';
                }, 1000);
            } else {
                const message = data.message || 'Đăng ký thất bại';
                msg.innerHTML = '<p style="color:red;">' + message + '</p>';
            }
        } catch (error) {
            msg.innerHTML = '<p style="color:red;">' + error.message + '</p>';
        }
    });
});
