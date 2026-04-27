package com.bloodbank.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class BloodBankJdbcDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private DataSource dataSource;

    // JDBC PreparedStatement — Search donors by blood group
    public List<Map<String, Object>> getDonorsByBloodGroupJdbc(String bloodGroup) {
        List<Map<String, Object>> result = new ArrayList<>();
        String sql = "SELECT * FROM donors WHERE blood_group = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodGroup);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> row = new java.util.HashMap<>();
                row.put("id", rs.getLong("id"));
                row.put("name", rs.getString("name"));
                row.put("bloodGroup", rs.getString("blood_group"));
                row.put("phone", rs.getString("phone"));
                row.put("email", rs.getString("email"));
                row.put("status", rs.getString("status"));
                result.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    // JDBC PreparedStatement — Insert urgent blood request
    public void insertUrgentRequest(String hospitalName, String bloodGroup,
                                     int units, String patientName, String contact) {
        String sql = "INSERT INTO blood_requests (hospital_name, blood_group, " +
                     "units_required, patient_name, contact_number, request_date, status) " +
                     "VALUES (?, ?, ?, ?, ?, CURDATE(), 'URGENT')";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hospitalName);
            ps.setString(2, bloodGroup);
            ps.setInt(3, units);
            ps.setString(4, patientName);
            ps.setString(5, contact);
            ps.executeUpdate();
            System.out.println("[JDBC] Urgent request inserted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // JdbcTemplate — Dashboard stats
    public int getTotalDonors() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM donors", Integer.class);
    }

    public int getTotalBloodUnits() {
        Integer result = jdbcTemplate.queryForObject(
            "SELECT SUM(units) FROM blood_stock", Integer.class);
        return result != null ? result : 0;
    }

    public int getPendingRequestsCount() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM blood_requests WHERE status='PENDING'",
            Integer.class);
    }

    public int getPendingAppointmentsCount() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM appointments WHERE status='PENDING'",
            Integer.class);
    }
}