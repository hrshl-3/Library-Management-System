import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Books {
    static Scanner sc=new Scanner(System.in);
    static Connection conn=DBConnection.gConnection();

    //VIEW ALL BOOKS(2.3)/(4)
    public static void viewAllBooks(String role){
        System.out.println();
        String query="SELECT * FROM books";
        try {
            PreparedStatement Pstmt=conn.prepareStatement(query);
            ResultSet rs=Pstmt.executeQuery();

            System.out.println(ConsoleColors.cyan+"FETCHING BOOKS "+ConsoleColors.reset);
            ConsoleColors.loading();

            System.out.println(ConsoleColors.yellow+"--- Books in the Library ---");
            System.out.println("-------------------------------------------------------");
            System.out.println("Book ID  |  Title  |  Author  |  Genre  |  Availability");
            System.out.println("-------------------------------------------------------"+ConsoleColors.reset);

            while (rs.next()) {
                int id=rs.getInt("book_id");
                String title=rs.getString("title");
                String author=rs.getString("author");
                String genre=rs.getString("genre");
                String avaialble=rs.getString("availability");
                System.out.println(id+"  |  "+title+"  |  "+author+"  |  "+genre+"  |  "+avaialble);
            }
            System.out.println();
            System.out.println(ConsoleColors.yellow+"(1: Available Currently, 0: Not Available Currently)"+ConsoleColors.reset);

        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to fetch data!)"+ConsoleColors.reset);
            e.printStackTrace();
            return;
        } finally {
            System.out.print("Go back to menu? (Y/N):");
            String menuAgain=sc.next();
            if(menuAgain.equalsIgnoreCase("y") && role=="Student"){
                Student tempStudent=new Student();
                tempStudent.showStudentOptions();
            } else if(menuAgain.equalsIgnoreCase("y") && role=="Admin"){
                Admin tempAdmin=new Admin();
                tempAdmin.showAdminOptions();
            } else {
                System.out.println("Thankyou for using Library Management System!");
                System.out.println("(Logged out successfully!)");
                System.out.println("......................................");
                System.out.println();
                Main.startApplication();
            }
        }
    }
}
