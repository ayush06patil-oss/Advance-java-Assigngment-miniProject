
import java.sql.*;

class CallableDemo {
    public static void main(String args[]) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ayush",
                "root", "NewPass@123");

            CallableStatement cs =
                con.prepareCall("{CALL getStudent()}");

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " + rs.getString(2)
                );
            }

            rs.close();
            cs.close();
            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
