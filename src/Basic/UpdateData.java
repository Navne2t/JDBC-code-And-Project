package Basic;

import java.sql.*;

public class UpdateData {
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
            Statement st = con.createStatement();
            String Query=String.format("UPDATE students SET marks=%f WHERE id=%d",85.0,2);
            int rowsaffected =st.executeUpdate(Query);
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
