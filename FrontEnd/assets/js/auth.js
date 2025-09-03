// Authentication functions
class AuthService {
    static async login(email, password) {
        try {
            const response = await fetch('http://localhost:8080/api/auth/login', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    email: email,
                    password: password
                })
            });
            
            const data = await response.json();
            return data;
        } catch (error) {
            throw new Error('Lỗi kết nối: ' + error.message);
        }
    }

    static async register(userData) {
        try {
            const response = await fetch('http://localhost:8080/api/auth/register', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(userData)
            });
            
            const data = await response.json();
            return data;
        } catch (error) {
            throw new Error('Lỗi kết nối: ' + error.message);
        }

    }

    static saveUserToStorage(user) {
        localStorage.setItem('user', JSON.stringify(user));
    }

    static getUserFromStorage() {
        const user = localStorage.getItem('user');
        return user ? JSON.parse(user) : null;
    }

    static removeUserFromStorage() {
        localStorage.removeItem('user');
    }

    static redirectBasedOnRole(role) {
        if (role === 'ADMIN') {
            window.location.href = 'admin-home.html';
        } else {
            window.location.href = 'user-home.html';
        }
    }

    static checkAuth() {
        const user = this.getUserFromStorage();
        if (!user) {
            window.location.href = 'dang-nhap.html';
            return null;
        }
        return user;
    }

    static checkAdminRole() {
        const user = this.checkAuth();
        if (user && user.role !== 'ADMIN') {
            alert('Bạn không có quyền truy cập trang này!');
            window.location.href = 'user-home.html';
            return null;
        }
        return user;
    }

    static logout() {
        this.removeUserFromStorage();
        window.location.href = 'dang-nhap.html';
    }
}
