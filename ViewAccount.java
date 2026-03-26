package jdbcproject;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewAccount {

    public void view() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from accounts");

            System.out.println("ID | Website | Username | Password");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("website") + " | " +
                        rs.getString("username") + " | " +
                        rs.getString("password")
                );

            }

        } catch (Exception e) {

            System.out.println("Error showing accounts");

        }

    }
}