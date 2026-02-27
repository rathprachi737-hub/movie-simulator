import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class delete {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mov_demo";
        String user = "root";
        String pass = "neha989";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the movie id: ");
        int mid = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM moviet WHERE mid = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,mid);
            ps.executeUpdate();


            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted");

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}