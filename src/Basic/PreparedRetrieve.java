package Basic;
import java.sql.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class PreparedRetrieve {
    private static final    String url="jdbc:mysql://localhost:3306/mydb";
    private static final    String username="root";
    private static final    String password="N@vne2t058";
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection con = DriverManager.getConnection(url, username , password );
            String query ="select marks from students where id=?";
            PreparedStatement pst= con.prepareStatement(query);
            pst.setDouble(1,1);
            ResultSet rs =pst.executeQuery();
            if(rs.next()){
                double marks=rs.getDouble("marks");
                System.out.println("MARKS:"+marks);

            }else{
                System.out.println("marks not found");
            }


        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }




    }
}