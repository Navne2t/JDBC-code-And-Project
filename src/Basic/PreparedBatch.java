package Basic;

import java.sql.*;
import java.util.Scanner;

public class PreparedBatch {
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
            String Query ="INSERT INTO students (name,age,marks) VALUES (?,?,?)";
            PreparedStatement pst = con.prepareStatement(Query);
            Scanner sc =new Scanner(System.in);
            while(true) {
                System.out.println("Enter name:");
                String name = sc.next();
                System.out.println("Enter age:");
                int age = sc.nextInt();
                System.out.println("Enter marks:");
                double marks = sc.nextDouble();
                System.out.println("Enter more details (Y/N)");
                String choice = sc.next();
                pst.setString(1,name);
                pst.setInt(2,age);
                pst.setDouble(3,marks);
                pst.addBatch();
                if (choice.toUpperCase().equals("N")) {
                    break;
                }
            }
            int[] rowaffected =pst.executeBatch();
            for(int i=0;i<rowaffected.length;i++){
                if(rowaffected[i]==0){
                    System.out.println("Query "+i+" not executed!");
                }
            }

        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
