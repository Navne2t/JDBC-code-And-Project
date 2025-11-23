package Basic;


import java.sql.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class RetrieveData {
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
            Statement st= con.createStatement();
            //retrieve data
            String query ="select * from students";
            ResultSet rs =st.executeQuery(query);
            while(rs.next()){
                int id=rs.getInt("id");
                String name =rs.getString("name");
                int age=rs.getInt("age");
                double marks=rs.getDouble("marks");

                System.out.println("ID:"+id);
                System.out.println("NAME:"+name);
                System.out.println("AGE:"+age);
                System.out.println("MARKS:"+marks);

            }


        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }




    }
}