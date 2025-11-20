package doctors;

import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public void addDoctor(Doctor d) {
        String sql = "INSERT INTO doctors (name, age, qualification, experience, available_from, available_to, mobile, address, salary) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setInt(2, d.getAge());
            ps.setString(3, d.getQualification());
            ps.setInt(4, d.getExperience());
            ps.setInt(5, d.getAvailableFrom());
            ps.setInt(6, d.getAvailableTo());
            ps.setString(7, d.getMobile());
            ps.setString(8, d.getAddress());
            ps.setDouble(9, d.getSalary());
            ps.executeUpdate();
            System.out.println("✅ Doctor added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("qualification"),
                        rs.getInt("experience"),
                        rs.getInt("available_from"),
                        rs.getInt("available_to"),
                        rs.getString("mobile"),
                        rs.getString("address"),
                        rs.getDouble("salary")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteDoctor(int id) {
        String sql = "DELETE FROM doctors WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✅ Doctor deleted." : "❌ Doctor not found.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateDoctorSalary(int id, double salary) {
        String sql = "UPDATE doctors SET salary=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✅ Salary updated." : "❌ Doctor not found.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int countDoctors() {
        String sql = "SELECT COUNT(*) FROM doctors";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // search by name (partial match)
    public List<Doctor> searchByName(String namePart) {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE LOWER(name) LIKE ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + namePart.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Doctor(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("qualification"),
                            rs.getInt("experience"),
                            rs.getInt("available_from"),
                            rs.getInt("available_to"),
                            rs.getString("mobile"),
                            rs.getString("address"),
                            rs.getDouble("salary")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // search by minimum experience (years)
    public List<Doctor> searchByExperienceAtLeast(int minYears) {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE experience >= ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, minYears);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Doctor(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("qualification"),
                            rs.getInt("experience"),
                            rs.getInt("available_from"),
                            rs.getInt("available_to"),
                            rs.getString("mobile"),
                            rs.getString("address"),
                            rs.getDouble("salary")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // search by age (exact)
    public List<Doctor> searchByAge(int age) {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE age = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, age);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Doctor(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("qualification"),
                            rs.getInt("experience"),
                            rs.getInt("available_from"),
                            rs.getInt("available_to"),
                            rs.getString("mobile"),
                            rs.getString("address"),
                            rs.getDouble("salary")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // doctors available on a specific day number (1..7)
    public List<Doctor> getDoctorsAvailableOnDay(int day) {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE ? BETWEEN available_from AND available_to";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, day);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Doctor(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("qualification"),
                            rs.getInt("experience"),
                            rs.getInt("available_from"),
                            rs.getInt("available_to"),
                            rs.getString("mobile"),
                            rs.getString("address"),
                            rs.getDouble("salary")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
