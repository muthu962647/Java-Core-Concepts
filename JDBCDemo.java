package com.example.muthu.quiz_app.Excercices;

import java.sql.*;

public class JDBCDemo {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        // SQL query to select all records
        String selectSql = "SELECT * FROM public.founder";

        // Old insert approach using raw SQL with Statement (❌ not recommended, but kept for reference)
        /*
        String insertSql = "INSERT INTO public.founder VALUES (" +
                "15, 30, 'Enthusiastic about AI and automation.', 'TechBridge Inc.', " +
                "'janedoe@techbridge.com', 'Jane', 'Doe', 'jane.doe@gmail.com', " +
                "'https://portfolio.tech/janedoe', 'https://linkedin.com/in/janedoe', " +
                "'Python, Node.js, AI/ML', 'Co-Founder & CEO'" +
                ")";
        */

        // ✅ New insert approach using PreparedStatement
        String insertSql = "INSERT INTO public.founder " +
                "(id, age, bio, company_name, email, first_name, last_name, name, " +
                "linked_in_url, portfolio_link, technical_skills, title) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        // Setup JDBC connection
        Class.forName("org.postgresql.Driver");
        String url = "jdbc:postgresql://localhost:5432/founders_connect";
        String uname = "postgres";
        String password = "8s6w1zt0q0@M";

        Connection con = DriverManager.getConnection(url, uname, password);
        System.out.println("Connection Successful");

        // ✅ Use PreparedStatement for secure and parameterized insert
        PreparedStatement ps = con.prepareStatement(insertSql);
        ps.setInt(1, 16);
        ps.setInt(2, 30);
        ps.setString(3, "Enthusiastic about AI and automation.");
        ps.setString(4, "TechBridge Inc.");
        ps.setString(5, "janedoe@techbridge.com");
        ps.setString(6, "Jane");
        ps.setString(7, "Doe");
        ps.setString(8, "jane.doe@gmail.com");
        ps.setString(9, "https://portfolio.tech/janedoe");
        ps.setString(10, "https://linkedin.com/in/janedoe");
        ps.setString(11, "Python, Node.js, AI/ML");
        ps.setString(12, "Co-Founder & CEO");

        int rowsInserted = ps.executeUpdate();
        System.out.println("Rows inserted: " + rowsInserted);

        // 🔍 Select and display all founders
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(selectSql);

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") + ", Bio: " + rs.getString("bio"));
        }

        // Cleanup
        rs.close();
        st.close();
        ps.close();
        con.close();
        System.out.println("Connection Closed");
    }
}
