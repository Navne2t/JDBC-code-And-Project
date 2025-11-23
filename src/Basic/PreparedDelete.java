package Basic;

import java.sql.*;

public class PreparedDelete {
    private static final    String url="jdbc:mysql://localhost:3306/mydb";
    private static final    String username="root";
    private static final    String password="N@vne2t058";
    public static void main(String[] args){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            String Query="DELETE FROM students WHERE id=?";
            PreparedStatement pst = con.prepareStatement(Query);
            pst.setInt(1,3);
            int rowsaffected =pst.executeUpdate();
            if(rowsaffected>0) {
                System.out.println("DATA DELETED SUCCESSFULLY ,"+rowsaffected+" affected!");
            }else {
                System.out.println("DATA NOT DELETED");
            }
        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
