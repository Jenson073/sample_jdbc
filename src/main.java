import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class main {
    public static void main(String[] args) throws Exception {
        String query="select * from student where id<8";
        String username="postgres";
        String password="7788";
        String url="jdbc:postgresql://localhost:5432/students";
        Connection con= DriverManager.getConnection(url,username,password);
        Statement s= con.createStatement();
        ResultSet res= s.executeQuery(query);
        int i=1;
        System.out.println("Query Result:");
        while(res.next()){
            String name=res.getString(1);
            int id=res.getInt(2);
            String cls=res.getString(3);
            String grp=res.getString(4);
            System.out.println("Returned Row "+i+" :\n"+"Name: "+name+"\tID: "+id+"\tClass: "+cls+"\tGroup: "+grp);
            i++;
        }
        con.close();
    }
}
