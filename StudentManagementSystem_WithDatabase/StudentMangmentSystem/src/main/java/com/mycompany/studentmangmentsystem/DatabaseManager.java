package com.mycompany.studentmangmentsystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DatabaseManager - Manages all SQLite database operations
 * for the Student Management System.
 * 
 * The database file (students.db) will be created automatically
 * in the same folder where the application runs.
 */
public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:students.db";
    private static DatabaseManager instance;

    // Student record as a simple data holder
    public static class Student {
        public int id;
        public String firstName;
        public String lastName;
        public String email;
        public String phone;
        public String address;
        public String major;
        public String gender;
        public String nationality;
        public String status;
        public String studentType;
        public String year;
        public double gpa;

        public Student() {}

        public Student(int id, String firstName, String lastName, String email,
                       String phone, String address, String major, String gender,
                       String nationality, String status, String studentType,
                       String year, double gpa) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.phone = phone;
            this.address = address;
            this.major = major;
            this.gender = gender;
            this.nationality = nationality;
            this.status = status;
            this.studentType = studentType;
            this.year = year;
            this.gpa = gpa;
        }
    }

    private DatabaseManager() {
        createTableIfNotExists();
    }

    /** Singleton: get the one shared instance */
    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /** Open a fresh connection each time (SQLite is lightweight) */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /** Create the students table if it does not already exist */
    private void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "id          INTEGER PRIMARY KEY,"
                + "first_name  TEXT    NOT NULL,"
                + "last_name   TEXT    NOT NULL,"
                + "email       TEXT,"
                + "phone       TEXT,"
                + "address     TEXT,"
                + "major       TEXT,"
                + "gender      TEXT,"
                + "nationality TEXT,"
                + "status      TEXT    DEFAULT 'Active',"
                + "student_type TEXT   DEFAULT 'Regular',"
                + "year        TEXT,"
                + "gpa         REAL    DEFAULT 0.0"
                + ");";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            showError("Database initialisation failed: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ //
    //  INSERT
    // ------------------------------------------------------------------ //

    /**
     * Add a new student.
     * @return true if inserted successfully, false otherwise.
     */
    public boolean addStudent(Student s) {
        // Check for duplicate ID first
        if (studentExists(s.id)) {
            showError("Student with ID " + s.id + " already exists.");
            return false;
        }
        String sql = "INSERT INTO students "
                + "(id, first_name, last_name, email, phone, address, major, gender, nationality, status, student_type, year, gpa) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.id);
            ps.setString(2, s.firstName);
            ps.setString(3, s.lastName);
            ps.setString(4, s.email);
            ps.setString(5, s.phone);
            ps.setString(6, s.address);
            ps.setString(7, s.major);
            ps.setString(8, s.gender);
            ps.setString(9, s.nationality);
            ps.setString(10, s.status);
            ps.setString(11, s.studentType);
            ps.setString(12, s.year);
            ps.setDouble(13, s.gpa);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            showError("Failed to add student: " + e.getMessage());
            return false;
        }
    }

    // ------------------------------------------------------------------ //
    //  SELECT ALL
    // ------------------------------------------------------------------ //

    /** Return all students as a list. */
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            showError("Failed to load students: " + e.getMessage());
        }
        return list;
    }

    // ------------------------------------------------------------------ //
    //  SELECT BY ID
    // ------------------------------------------------------------------ //

    /** Find one student by ID. Returns null if not found. */
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            showError("Search failed: " + e.getMessage());
        }
        return null;
    }

    // ------------------------------------------------------------------ //
    //  UPDATE
    // ------------------------------------------------------------------ //

    /**
     * Update an existing student record.
     * @return true on success.
     */
    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET "
                + "first_name=?, last_name=?, email=?, phone=?, address=?, "
                + "major=?, gender=?, nationality=?, status=?, student_type=?, year=?, gpa=? "
                + "WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.firstName);
            ps.setString(2, s.lastName);
            ps.setString(3, s.email);
            ps.setString(4, s.phone);
            ps.setString(5, s.address);
            ps.setString(6, s.major);
            ps.setString(7, s.gender);
            ps.setString(8, s.nationality);
            ps.setString(9, s.status);
            ps.setString(10, s.studentType);
            ps.setString(11, s.year);
            ps.setDouble(12, s.gpa);
            ps.setInt(13, s.id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            showError("Update failed: " + e.getMessage());
            return false;
        }
    }

    // ------------------------------------------------------------------ //
    //  DELETE
    // ------------------------------------------------------------------ //

    /**
     * Delete a student by ID.
     * @return true if a row was deleted.
     */
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            showError("Delete failed: " + e.getMessage());
            return false;
        }
    }

    // ------------------------------------------------------------------ //
    //  HELPERS
    // ------------------------------------------------------------------ //

    /** Check whether a student with the given ID already exists. */
    public boolean studentExists(int id) {
        String sql = "SELECT 1 FROM students WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            return false;
        }
    }

    /** Map the current ResultSet row to a Student object. */
    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.id          = rs.getInt("id");
        s.firstName   = rs.getString("first_name");
        s.lastName    = rs.getString("last_name");
        s.email       = rs.getString("email");
        s.phone       = rs.getString("phone");
        s.address     = rs.getString("address");
        s.major       = rs.getString("major");
        s.gender      = rs.getString("gender");
        s.nationality = rs.getString("nationality");
        s.status      = rs.getString("status");
        s.studentType = rs.getString("student_type");
        s.year        = rs.getString("year");
        s.gpa         = rs.getDouble("gpa");
        return s;
    }

    /** Show a simple error dialog. */
    private void showError(String msg) {
        javax.swing.JOptionPane.showMessageDialog(null, msg, "Database Error",
                javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}
