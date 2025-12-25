import java.sql.*;
import java.util.Scanner;

public class preparedst {
    public static void main(String[] args) throws Exception {
        String query="select * from stud9ent where id<?";
        String username="postgres";
        String password="7788";
        String url="jdbc:postgresql://localhost:5432/students";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc=new Scanner(System.in);
            System.out.println("Till what id do you need the information: ");
            int rid=sc.nextInt();
            PreparedStatement s = con.prepareStatement(query);
            s.setInt(1,rid);
            ResultSet res = s.executeQuery();
            int i = 1;
            System.out.println("Query Result:");
            while (res.next()) {
                String name = res.getString("name");
                int id = res.getInt("id");
                String cls = res.getString("class");
                String grp = res.getString("stu_group");
                System.out.println("Returned Row " + i + " :\n" + "Name: " + name + "\tID: " + id + "\tClass: " + cls + "\tGroup: " + grp);
                i++;
            }
            con.close();
        }
        catch (SQLException e) {
            System.out.println(e);
        }
    }
}
