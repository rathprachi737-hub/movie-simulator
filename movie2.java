import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class movie2 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mov_demo";
        String user = "root";
        String pass = "neha989";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the movie id: ");
        int mid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the movie name: ");
        String name = sc.nextLine();

        System.out.print("Enter the Genre: ");
        String Genre = sc.nextLine();

        System.out.print("Enter Language: ");
        String Language = sc.nextLine();

        System.out.print("Enter Ratings: ");
        int Ratings= sc.nextInt();
 
        String sql = "INSERT INTO moviet (mid,name,Genre,Language,Ratings) VALUES (?,?, ?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, mid);
            ps.setString(2, name);
            ps.setString(3, Genre);
            ps.setString(4, Language);
             ps.setInt(5, Ratings);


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