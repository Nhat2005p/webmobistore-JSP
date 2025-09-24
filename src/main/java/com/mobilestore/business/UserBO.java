package com.mobilestore.business;

import com.mobilestore.dao.UserDAO;
import com.mobilestore.model.User;
import com.mobilestore.model.bean.UserBean;

import java.util.ArrayList;
import java.util.List;

/**
 * Business Object cho User - Tầng Business Logic (BO)
 * Cầu nối giữa Controller và DAO
 */
public class UserBO {
    
    private UserDAO userDAO;
    
    public UserBO() {
        this.userDAO = new UserDAO();
    }
    
    /**
     * Lấy tất cả users
     */
    public List<UserBean> getAllUsers() {
        List<User> users = userDAO.getAllUsers();
        return convertToBeanList(users);
    }
    
    /**
     * Lấy user theo ID
     */
    public UserBean getUserById(int id) {
        User user = userDAO.getUserById(id);
        return convertToBean(user);
    }
    
    /**
     * Lấy user theo username
     */
    public UserBean getUserByUsername(String username) {
        User user = userDAO.getUserByUsername(username);
        return convertToBean(user);
    }
    
    /**
     * Lấy user theo email
     */
    public UserBean getUserByEmail(String email) {
        User user = userDAO.getUserByEmail(email);
        return convertToBean(user);
    }
    
    /**
     * Thêm user mới
     */
    public boolean addUser(UserBean userBean) {
        // Validation
        if (!validateUser(userBean)) {
            return false;
        }
        
        User user = convertToEntity(userBean);
        return userDAO.addUser(user);
    }
    
    /**
     * Cập nhật user
     */
    public boolean updateUser(UserBean userBean) {
        // Validation
        if (!validateUser(userBean)) {
            return false;
        }
        
        User user = convertToEntity(userBean);
        return userDAO.updateUser(user);
    }
    
    /**
     * Cập nhật mật khẩu user
     */
    public boolean updatePassword(int userId, String newPassword) {
        // Validation
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return false;
        }
        
        return userDAO.updatePassword(userId, newPassword);
    }
    
    /**
     * Xóa user
     */
    public boolean deleteUser(int id) {
        return userDAO.deleteUser(id);
    }
    
    /**
     * Xác thực đăng nhập
     */
    public UserBean authenticateUser(String username, String password) {
        // Validation
        if (username == null || password == null || 
            username.trim().isEmpty() || password.trim().isEmpty()) {
            return null;
        }
        
        User user = userDAO.authenticateUser(username, password);
        return convertToBean(user);
    }
    
    /**
     * Lấy danh sách users theo role
     */
    public List<UserBean> getUsersByRole(String role) {
        List<User> users = userDAO.getUsersByRole(role);
        return convertToBeanList(users);
    }
    
    /**
     * Kiểm tra username đã tồn tại chưa
     */
    public boolean isUsernameExists(String username) {
        UserBean user = getUserByUsername(username);
        return user != null;
    }
    
    /**
     * Kiểm tra email đã tồn tại chưa
     */
    public boolean isEmailExists(String email) {
        UserBean user = getUserByEmail(email);
        return user != null;
    }
    
    /**
     * Đăng ký user mới
     */
    public boolean registerUser(UserBean userBean) {
        // Kiểm tra username và email đã tồn tại
        if (isUsernameExists(userBean.getUsername())) {
            return false;
        }
        
        if (isEmailExists(userBean.getEmail())) {
            return false;
        }
        
        // Set role mặc định là customer
        if (userBean.getRole() == null || userBean.getRole().trim().isEmpty()) {
            userBean.setRole("customer");
        }
        
        return addUser(userBean);
    }
    
    /**
     * Validation cho User
     */
    private boolean validateUser(UserBean userBean) {
        if (userBean == null) {
            return false;
        }
        
        // Kiểm tra username
        if (userBean.getUsername() == null || userBean.getUsername().trim().isEmpty()) {
            return false;
        }
        
        // Kiểm tra email
        if (userBean.getEmail() == null || userBean.getEmail().trim().isEmpty()) {
            return false;
        }
        
        // Kiểm tra full name
        if (userBean.getFullName() == null || userBean.getFullName().trim().isEmpty()) {
            return false;
        }
        
        // Kiểm tra role
        if (userBean.getRole() == null || userBean.getRole().trim().isEmpty()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Convert User entity sang UserBean
     */
    private UserBean convertToBean(User user) {
        if (user == null) {
            return null;
        }
        
        UserBean userBean = new UserBean();
        userBean.setId(user.getId());
        userBean.setUsername(user.getUsername());
        userBean.setPassword(user.getPassword());
        userBean.setEmail(user.getEmail());
        userBean.setFullName(user.getFullName());
        userBean.setPhone(user.getPhone());
        userBean.setAddress(user.getAddress());
        userBean.setRole(user.getRole());
        userBean.setCreatedAt(user.getCreatedAt());
        userBean.setUpdatedAt(user.getUpdatedAt());
        userBean.setStatus(user.getStatus());
        
        return userBean;
    }
    
    /**
     * Convert UserBean sang User entity
     */
    private User convertToEntity(UserBean userBean) {
        if (userBean == null) {
            return null;
        }
        
        User user = new User();
        user.setId(userBean.getId());
        user.setUsername(userBean.getUsername());
        user.setPassword(userBean.getPassword());
        user.setEmail(userBean.getEmail());
        user.setFullName(userBean.getFullName());
        user.setPhone(userBean.getPhone());
        user.setAddress(userBean.getAddress());
        user.setRole(userBean.getRole());
        user.setCreatedAt(userBean.getCreatedAt());
        user.setUpdatedAt(userBean.getUpdatedAt());
        user.setStatus(userBean.getStatus());
        
        return user;
    }
    
    /**
     * Convert List<User> sang List<UserBean>
     */
    private List<UserBean> convertToBeanList(List<User> users) {
        List<UserBean> userBeans = new ArrayList<>();
        
        if (users != null) {
            for (User user : users) {
                UserBean userBean = convertToBean(user);
                if (userBean != null) {
                    userBeans.add(userBean);
                }
            }
        }
        
        return userBeans;
    }
} 