package Basic;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
public class imageHandlingbyte {
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/mydb";
        String username="root";
        String password="N@vne2t058";
        String image_path="/Users/navneetprasad/Desktop/jdbc/navneet.jpg";
        String query="Insert into image_table(image_data) values(?)";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded Successfully");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection connection=DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully!");
            FileInputStream fileInputStream=new FileInputStream(image_path);
            byte[] imageData =new byte[fileInputStream.available()];
            fileInputStream.read(imageData);
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setBytes(1,imageData);
            int affectedrows=preparedStatement.executeUpdate();
            if(affectedrows>0){
                System.out.println("Image Inserted Successfully!");
            }
            else{
                System.out.println("Image failed to Upload");
            }

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }





    }
}
