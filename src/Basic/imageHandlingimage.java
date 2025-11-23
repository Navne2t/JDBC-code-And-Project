package Basic;

import java.io.*;
import java.sql.*;
public class imageHandlingimage {
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/mydb";
        String username="root";
        String password="N@vne2t058";
        String image_folder_path="/Users/navneetprasad/Desktop/jdbc/";
        String query="select image_data from image_table where image_id=(?)";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded Successfully");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection connection= DriverManager.getConnection(url,username,password);
            System.out.println("Connection Established Successfully!");
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setInt(1,1);
            ResultSet resultSet =preparedStatement.executeQuery();
            if(resultSet.next()){
                byte[] imagedata=resultSet.getBytes("image_data");
                String image_name=image_folder_path+"Extracted.jpg";
                OutputStream outputStream =new FileOutputStream(image_name);
                outputStream.write(imagedata);
                System.out.println("Image Extracted Successfully!");
            }
            else{
                System.out.println("Image failed to Extract");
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
