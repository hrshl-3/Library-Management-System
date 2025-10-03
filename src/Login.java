import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {

    public static String showLogin(){
        //Input credentials
        Scanner sc=new Scanner(System.in);
        ConsoleColors.typeText("Enter Your Credentials");
        System.out.print("Username: ");
        String inpUsername=sc.nextLine();
        System.out.print("Password: ");
        String inpPassword=sc.nextLine();

        //Call method for validating
        String role=validateLogin(inpUsername, inpPassword);

        if (role!=null) {
            return role;
        } else{
            System.out.println();
            System.out.println(ConsoleColors.red+"(Login failed, please enter correct credentials)"+ConsoleColors.reset);
            showLogin();
            return null;
        }
    }

    private static String validateLogin(String inpUsername, String inpPassword){
        //Establishing connection
        Connection conn=DBConnection.gConnection();

        if (conn!=null) {
            try {
                //Query to fetch data
                String query="SELECT * FROM users WHERE BINARY username=? AND BINARY password=?";

                //Preparing statement and setting values
                PreparedStatement stmt=conn.prepareStatement(query);
                stmt.setString(1,inpUsername);
                stmt.setString(2,inpPassword);

                //Storing data in rs
                ResultSet rs=stmt.executeQuery();
                String role=null;

                //Checking if any values for input exist in table
                if (rs.next()) {
                    role=rs.getString("role");
                    return role; 
                } else {
                    return null;
                }
            } 
            catch (SQLException e) {
                System.out.println(ConsoleColors.red+"(Failed to login!)"+ConsoleColors.reset);
                e.printStackTrace();
                showLogin();
            }
        }
        return null;
    }

}
