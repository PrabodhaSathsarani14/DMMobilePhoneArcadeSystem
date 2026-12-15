
package lk.ijse.dmmobilephonearcadesystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;

public class CreateAdmin {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getInstance().getConnection();
            int roleId;

            PreparedStatement role = con.prepareStatement(
                    "SELECT role_id FROM Role WHERE role_name=?");

            role.setString(1, "Admin");
            ResultSet rs = role.executeQuery();

            if (rs.next()) {
                roleId = rs.getInt("role_id");
            } else {
                PreparedStatement addRole = con.prepareStatement(
                        "INSERT INTO Role (role_name, description) VALUES (?, ?)");

                addRole.setString(1, "Admin");
                addRole.setString(2, "System Administrator");
                addRole.executeUpdate();

                ResultSet newRole = role.executeQuery();
                newRole.next();
                roleId = newRole.getInt("role_id");
            }

            PreparedStatement check = con.prepareStatement(
                    "SELECT user_id FROM User WHERE username=?");

            check.setString(1, "admin");

            if (check.executeQuery().next()) {
                System.out.println("Admin already exists!");
                return;
            }

            String sql = "INSERT INTO User "
                    + "(full_name, username, password, email, role_id) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "System Administrator");
            pst.setString(2, "admin");
            pst.setString(3, "Admin@123");
            pst.setString(4, "admin@dmmobilearcade.com");
            pst.setInt(5, roleId);
            pst.executeUpdate();

            System.out.println("Admin account created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
