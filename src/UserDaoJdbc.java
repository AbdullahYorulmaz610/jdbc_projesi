import java.sql.*;

public class UserDaoJdbc implements UserDao {

    @Override
    public Long add(User user) {
        // PostgreSQL-də ID-ni sabit şəkildə almaq üçün RETURNING istifadə edirik
        String sql = "INSERT INTO users(name, email) VALUES(?, ?) RETURNING id";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    user.setId(id);
                    return id;
                } else {
                    throw new SQLException("Insert succeeded but no ID returned.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Add user failed", e);
        }
    }

    // ... existing code ...
    @Override
    public User getById(long id) {
        String sql = "SELECT id, name, email FROM users WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                User u = new User();
                u.setId(rs.getLong("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                return u;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Get user by id failed", e);
        }
    }

    // ... existing code ...
    @Override
    public boolean delete(long id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Delete user failed", e);
        }
    }
}