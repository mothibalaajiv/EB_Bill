package com.wipro.eb.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.wipro.eb.bean.EBConsumerBean;

public class EBDao {

    private static final String URL = "jdbc:mysql://localhost:3306/ebdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Balaaji*41";

    public String saveBill(EBConsumerBean bean) {
        String result = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO bills (consumerNumber, name, unitsConsumed, totalAmount) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bean.getConsumerNumber());
            ps.setString(2, bean.getName());
            ps.setInt(3, bean.getUnitsConsumed());
            ps.setDouble(4, bean.getTotalAmount());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                result = "Bill stored successfully in DB!";
            } else {
                result = "Failed to store bill.";
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            result = "Error storing bill: " + e.getMessage();
        }
        return result;
    }
    

    // 🔹 New Method: Fetch all bills
    public List<EBConsumerBean> getAllBills() {
        List<EBConsumerBean> bills = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "SELECT * FROM bills ORDER BY id DESC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                EBConsumerBean bean = new EBConsumerBean();
                bean.setConsumerNumber(rs.getString("consumerNumber"));
                bean.setName(rs.getString("name"));
                bean.setUnitsConsumed(rs.getInt("unitsConsumed"));
                bean.setTotalAmount(rs.getDouble("totalAmount"));
                bills.add(bean);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bills;
    }
}
