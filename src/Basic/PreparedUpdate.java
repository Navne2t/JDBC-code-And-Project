package Basic;

import java.sql.*;

public class PreparedUpdate {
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
            String Query="UPDATE students SET marks=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(Query);
            pst.setDouble(1,87.5);
            pst.setInt(2,3);
            int rowsaffected =pst.executeUpdate();
            if(rowsaffected>0) {
                System.out.println("DATA UPDATED SUCCESSFULLY ,"+rowsaffected+" affected!");
            }else {
                System.out.println("DATA NOT UPDATED");
            }
        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
