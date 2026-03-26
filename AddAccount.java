package jdbcproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddAccount {

    public void add() {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter website: ");
            String site = sc.nextLine();

            System.out.print("Enter username: ");
            String user = sc.nextLine();

            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            Connection con = DBConnection.getConnection();

            String sql = "insert into accounts(website,username,password) values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, site);
            ps.setString(2, user);
            ps.setString(3, pass);

            ps.executeUpdate();

            System.out.println("Account saved");

        } catch (Exception e) {

            System.out.println("Error saving account");

        }

    }
}