package bookstore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for managing database operations related to User entities.
 * Handles user authentication, retrieval, creation, and deletion.
 */
public class UserDAO {

    /**
     * Authenticates a user by validating username and password against database records.
     * 
     * @param username User's login username (must not be null/empty)
     * @param password User's login password (must not be null/empty)
     * @return User object containing user details if credentials are valid; null otherwise
     */
    public User getUserByUsernameAndPwd(String username, String password) {
        // Validate input parameters
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return null;
        }

        User user = null;
        final String sql = "SELECT id, username, password, role FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username.trim());
            ps.setString(2, password.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setRole(rs.getString("role"));
                }
            }
        } catch (SQLException e) {
            System.err.println("User authentication failed: " + e.getMessage());
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Retrieves a user from the database using their unique ID.
     * Primarily used for user deletion confirmation and profile operations.
     * 
     * @param userId The unique identifier of the user to retrieve
     * @return User object with matching ID; null if no user exists with the given ID
     */
    public User getUserById(int userId) {
        User user = null;
        final String sql = "SELECT id, username, role FROM users WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setRole(rs.getString("role"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve user with ID " + userId + ": " + e.getMessage());
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Retrieves all registered users from the database.
     * Used for backend operations that require original database IDs.
     * 
     * @return List of User objects with original database IDs
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        final String sql = "SELECT id, username, role FROM users";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
             
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setRole(rs.getString("role"));
                users.add(user);
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve user list: " + e.getMessage());
            e.printStackTrace();
        }
        return users;
    }

    /**
     * Retrieves all users with sequentially reassigned display IDs (ignores database gaps from deletions).
     * Used for admin interface display purposes only.
     * 
     * @return List of User objects with sequential display IDs (1, 2, 3, ...)
     */
    public List<User> getAllUsersWithSequentialDisplayIds() {
        List<User> originalUsers = getAllUsers();
        List<User> displayUsers = new ArrayList<>();
        
        for (int i = 0; i < originalUsers.size(); i++) {
            User original = originalUsers.get(i);
            User displayUser = new User();
            displayUser.setId(i + 1); // Sequential display ID (1-based index)
            displayUser.setUsername(original.getUsername());
            displayUser.setRole(original.getRole());
            displayUsers.add(displayUser);
        }
        return displayUsers;
    }

    /**
     * Deletes a user from the database using their unique ID.
     * 
     * @param id The unique identifier of the user to delete
     * @return true if the user was successfully deleted; false if deletion failed or user not found
     */
    public boolean deleteUser(int id) {
        final String sql = "DELETE FROM users WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Failed to delete user with ID " + id + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Creates a new user record in the database.
     * Defaults to "student" role if no role is specified.
     * 
     * @param user The User object containing new user details (username is required)
     * @return true if the user was successfully created; false if creation failed
     */
    public boolean addUser(User user) {
        // Validate required fields
        if (user == null || user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            System.err.println("Cannot create user: Username is required");
            return false;
        }

        final String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setString(1, user.getUsername().trim());
            ps.setString(2, (user.getPassword() != null) ? user.getPassword().trim() : "");
            ps.setString(3, (user.getRole() != null) ? user.getRole().trim() : "student");
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Failed to create user '" + user.getUsername() + "': " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}