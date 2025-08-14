package ra.edu.repo;

import org.springframework.stereotype.Repository;
import ra.edu.db.ConnectionDB;
import ra.edu.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoryRepo {

    public List<Category> getCategories(int page, int pageSize) {
        List<Category> categories = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from categogy LIMIT ? OFFSET ?";
        try {
            conn = ConnectionDB.openConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, (page - 1) * pageSize);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Category category = new Category();
                category.setCategoryId(rs.getInt("category_id"));
                category.setCategoryName(rs.getString("category_name"));
                category.setDescription(rs.getString("description"));
                category.setStatus(rs.getBoolean("status"));
                categories.add(category);
            }
            return categories;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return null;
    }

    public int totalCategoryPage(int pageSize) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int totalPage = 0;
        String sql = "select count(*) as total from categogy";
        try {
            conn = ConnectionDB.openConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                totalPage = (int) Math.ceil((double) count / pageSize);

            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return totalPage;
    }

    public List<Category> getCategoriesByName(String categoryName) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Category> categories = new ArrayList<>();
        String sql = "select * from categogy where category_name like ?";
        try {
            conn = ConnectionDB.openConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + categoryName + "%");
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Category category = new Category();
                category.setCategoryId(rs.getInt("category_id"));
                category.setCategoryName(rs.getString("category_name"));
                category.setDescription(rs.getString("description"));
                category.setStatus(rs.getBoolean("status"));
                categories.add(category);
            }
            return categories;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return null;
    }

    public Category getCategoryById(int categoryId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Category category = null;
        String sql = "select * from categogy where category_id=?";
        try {
            conn = ConnectionDB.openConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, categoryId);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                category = new Category();
                category.setCategoryId(rs.getInt("category_id"));
                category.setCategoryName(rs.getString("category_name"));
                category.setDescription(rs.getString("description"));
                category.setStatus(rs.getBoolean("status"));
                return category;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return category;
    }

    public boolean updateCategory(Category category) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean result = false;
        String sql = "update categogy set category_name=?, description=?, status=? where category_id=?";
        try {
            conn = ConnectionDB.openConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, category.getCategoryName());
            pstmt.setString(2, category.getDescription());
            pstmt.setBoolean(3, category.isStatus());
            pstmt.setInt(4, category.getCategoryId());
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                result = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return result;
    }

    public boolean addCategory(Category category) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into categogy (category_name, description) VALUES (?,?)";
        try {
            conn = ConnectionDB.openConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, category.getCategoryName());
            pstmt.setString(2, category.getDescription());
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return false;
    }

    public boolean deleteCategory(int categoryId) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call hackathon_db_01.delete_category(?,?)}");
            callSt.setInt(1, categoryId);
            callSt.registerOutParameter(2, Types.INTEGER);
            callSt.execute();
            int deleteCategory = callSt.getInt(2);
            if (deleteCategory == 1) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return false;
    }

}
