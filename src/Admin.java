
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Admin {
    private Connection conn;
    //constructor
    public Admin(){
        System.out.println();
        this.conn=DBConnection.gConnection();
    }
    static Scanner sc=new Scanner(System.in);

    //SHOW ADMIN OPTIONS
    public void showAdminOptions(){
        ConsoleColors.typeText(ConsoleColors.purple+"==== Welcome to the Admin Dashboard ===="+ConsoleColors.reset);
        System.out.println("[1] Manage Users");
        System.out.println("[2] Manage Books");
        System.out.println("[3] Logout");

        System.out.print(ConsoleColors.purple+"Enter your choice [1/2/3]: "+ConsoleColors.reset);
        int choice1=sc.nextInt();

        switch (choice1) {
            case 1:
                manageUsers(); //Add, Remove, View all users
                break;
            case 2:
                manageBooks(); //Add, Remove, View all, View all issued books
                break;
            case 3:
                System.out.println();
                System.out.println(ConsoleColors.cyan+"LOGGING OUT ");
                ConsoleColors.loading();
                Main.startApplication(); //Logout
            default:
                System.out.println();
                System.out.println(ConsoleColors.red+"(Invalid choice, try again)"+ConsoleColors.reset);
                showAdminOptions();
        }
    }

    //MANAGE USERS(1)
    public void manageUsers(){
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Manage Users ---"+ConsoleColors.reset);
        System.out.println("[1] Add New User");
        System.out.println("[2] Remove User");
        System.out.println("[3] View All Users");
        System.out.println("[4] Back");

        System.out.print(ConsoleColors.cyan+"Enter your choice [1/2/3/4]: "+ConsoleColors.reset);
        int choice1_1=sc.nextInt();

        switch (choice1_1) {
            case 1:
                adduser();
                break;
            case 2:
                removeUser();
                break;
            case 3:
                viewAllUsers();
                break;
            case 4:
                showAdminOptions();
            default:
                System.out.println();
                System.out.println(ConsoleColors.red+"(Invalid choice, try again)"+ConsoleColors.reset);
                manageUsers();
                break;
        }
    }

    //ADD USER(1.1)
    public void adduser(){
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Let's add a new user! ---"+ConsoleColors.reset);
        sc.nextLine();
        System.out.print("Enter username: ");
        String newUsername=sc.nextLine();
        System.out.print("Enter password: ");
        String newPassword=sc.nextLine();
        System.out.print("Enter role (Admin/Student): ");
        String newRole=sc.nextLine();
        
        String query="INSERT INTO users (username,password,role) VALUES (?,?,?)";
        try {
            PreparedStatement pStmt=conn.prepareStatement(query);
            pStmt.setString(1,newUsername);
            pStmt.setString(2,newPassword);
            pStmt.setString(3,newRole);

            int rows=pStmt.executeUpdate();

            if (rows>0) {
                System.out.println();
                System.out.println(ConsoleColors.green+"(User "+newUsername+" added successfully!)"+ConsoleColors.reset);
                manageUsers();
            } else {
                System.out.println();
                System.out.println(ConsoleColors.red+"(Failed to add user)"+ConsoleColors.reset);
                adduser();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            manageUsers();
        }
    }

    //REMOVE USER(1.2)
    public void removeUser(){
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Let's remove a user ---"+ConsoleColors.reset);
        System.out.print("Enter User ID: ");
        int inpId=sc.nextInt();
        String query="DELETE FROM users WHERE id = ?";
        try {
            PreparedStatement pStmt=conn.prepareStatement(query);
            pStmt.setInt(1, inpId);

            int rows=pStmt.executeUpdate();
            if (rows>0) {
                System.out.println();
                System.out.println(ConsoleColors.green+"(User with ID "+inpId+" has been removed successfully!)"+ConsoleColors.reset);
                manageUsers();
            } else{
                System.out.println();
                System.out.println(ConsoleColors.red+"(Failed to remove user)"+ConsoleColors.reset);
                removeUser();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //VIEW ALL USERS(1.3)
    public void viewAllUsers(){
        System.out.println();
        String query="SELECT * FROM users";
        try {
            PreparedStatement Pstmt=conn.prepareStatement(query);
            ResultSet rs=Pstmt.executeQuery();

            System.out.println(ConsoleColors.cyan+"FETCHING USERS "+ConsoleColors.reset);
            ConsoleColors.loading();

            System.out.println(ConsoleColors.cyan+"--- Registered Users List ---");
            System.out.println("-------------------------------------------------------");
            System.out.println("ID  |  Username  |  Password  |  Role  |  Creation Time");
            System.out.println("-------------------------------------------------------"+ConsoleColors.reset);

            while (rs.next()) {
                int id=rs.getInt("id");
                String username=rs.getString("username");
                String password=rs.getString("password");
                String role=rs.getString("role");
                String creationnTime=rs.getString("created_at");
                System.out.println(id+"  |  "+username+"  |  "+password+"  |  "+role+"  |  "+creationnTime);
            }

        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to fetch data!)"+ConsoleColors.reset);
            e.printStackTrace();
        } finally {
            System.out.print("Go back to menu? (Y/N):");
            String menuAgain=sc.next();
            if(menuAgain.equalsIgnoreCase("y")){
                manageUsers();
            } else {
                System.out.println("Thankyou for using Library Management System!");
                System.out.println("(Logged out successfully!)");
                System.out.println("......................................");
                System.out.println();
                Main.startApplication();
            }
        }
    }

    //MANAGE BOOKS(2)
    public void manageBooks(){
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Manage Books ---"+ConsoleColors.reset);
        System.out.println("[1] Add New Book");
        System.out.println("[2] Remove Book");
        System.out.println("[3] View All Books");
        System.out.println("[4] View All Issued Books");
        System.out.println("[5] Back");

        System.out.print(ConsoleColors.cyan+"Enter your choice [1/2/3/4/5]: "+ConsoleColors.reset);
        int choice1_1=sc.nextInt();

        switch (choice1_1) {
            case 1:
                addBook();
                break;
            case 2:
                removeBook();
                break;
            case 3:
                Books.viewAllBooks("Admin");
                break;
            case 4:
                viewAllIssuedBooks();
                break;
            case 5:
                showAdminOptions();
            default:
                System.out.println();
                System.out.println(ConsoleColors.red+"(Invalid choice, try again!)"+ConsoleColors.reset);
                manageUsers();
                break;
        }
    }

       //ADD BOOK(2.1)
       public void addBook(){
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Let's add a new book! ---"+ConsoleColors.reset);
        sc.nextLine();
        System.out.print("Enter title: ");
        String newTitle=sc.nextLine();
        System.out.print("Enter author's name: ");
        String newAuthor=sc.nextLine();
        System.out.print("Enter genre: ");
        String newGenre=sc.nextLine();
        
        Connection conn=DBConnection.gConnection();
        
        String query="INSERT INTO books (title,author,genre) VALUES (?,?,?)";
        try {
            PreparedStatement pStmt=conn.prepareStatement(query);
            pStmt.setString(1,newTitle);
            pStmt.setString(2,newAuthor);
            pStmt.setString(3,newGenre);

            int rows=pStmt.executeUpdate();

            if (rows>0) {
                System.out.println();
                System.out.println(ConsoleColors.green+"(Book '"+newTitle+"' added successfully!)"+ConsoleColors.reset);
                manageBooks();
            }
        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to add book!)"+ConsoleColors.reset);
            e.printStackTrace();
            addBook();
        }
    }

    //REMOVE BOOK(2.2)
    public void removeBook(){
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Let's remove a book ---"+ConsoleColors.reset);
        System.out.print("Enter Book ID: ");
        int inpId=sc.nextInt();
        String query="DELETE FROM books WHERE book_id = ?";
        try {
            PreparedStatement pStmt=conn.prepareStatement(query);
            pStmt.setInt(1, inpId);

            int rows=pStmt.executeUpdate();
            if (rows>0) {
                System.out.println();
                System.out.println(ConsoleColors.green+"(Book with ID "+inpId+" has been removed successfully!)"+ConsoleColors.reset);
                manageBooks();
            }
        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to remove book!)"+ConsoleColors.reset);
            e.printStackTrace();
            removeBook();
        }
    }

    //VIEW ALL ISSUED BOOKS(2.4)
    public void viewAllIssuedBooks(){
        System.out.println();
        String query="SELECT * FROM issued_books";
        try {
            PreparedStatement Pstmt=conn.prepareStatement(query);
            ResultSet rs=Pstmt.executeQuery();

            System.out.println(ConsoleColors.cyan+"FETCHING ISSUED BOOKS "+ConsoleColors.reset);
            ConsoleColors.loading();

            System.out.println(ConsoleColors.cyan+"--- Issued Books ---");
            System.out.println("-------------------------------------------------------------");
            System.out.println("Book ID  |  Title  |  Username  |  Issue Date  |  Return Date");
            System.out.println("-------------------------------------------------------------"+ConsoleColors.reset);

            while (rs.next()) {
                int bookId=rs.getInt("book_id");
                String title=rs.getString("title");
                String username=rs.getString("username");
                String issueDate=rs.getString("issued_date");
                String returnDate=rs.getString("return_date");
                System.out.println(bookId+"  |  "+title+"  |  "+username+"  |  "+issueDate+"  |  "+returnDate);
            }
        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to fetch data!)"+ConsoleColors.reset);
            e.printStackTrace();
        } finally {
            System.out.print("Go back to menu? (Y/N):");
            String menuAgain=sc.next();
            if(menuAgain.equalsIgnoreCase("y")){
                manageUsers();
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
