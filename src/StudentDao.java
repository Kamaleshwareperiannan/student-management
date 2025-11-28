import java.sql.*;
import java.util.*;

public class StudentDao {

    public void add(Student s) {
        try (Connection con = DatabaseUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO student(name, age, course) VALUES(?,?,?)")) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        try (Connection con = DatabaseUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Student(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("course")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Student getById(int id) {
        try (Connection con = DatabaseUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("course"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void update(Student s) {
        try (Connection con = DatabaseUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE student SET name=?, age=?, course=? WHERE id=?")) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getId());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection con = DatabaseUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
