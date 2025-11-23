package Basic;

import java.sql.*;

public class PreparedInsert{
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
            String Query="INSERT INTO students(name,age,marks) VALUES(?,?,?)";
            PreparedStatement pst = con.prepareStatement(Query);
            pst.setString(1,"Ankita");
            pst.setInt(2,25);
            pst.setDouble(3,84.7);
            int rowsaffected =pst.executeUpdate();
            if(rowsaffected>0) {
                System.out.println("DATA INSERTED SUCCESSFULLY ,"+rowsaffected+" affected!");
            }else {
                System.out.println("DATA NOT INSERTED");
            }
        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
