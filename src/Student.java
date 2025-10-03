import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Student {

    Connection conn;

    // constructor
    public Student() {
        System.out.println();
        this.conn = DBConnection.gConnection();
    }

    static Scanner sc = new Scanner(System.in);

    // SHOW STUDENT OPTIONS(1)
    public void showStudentOptions() {
        ConsoleColors.typeText(ConsoleColors.purple+"==== Welcome to the Student Dashboard ===="+ConsoleColors.reset);
        System.out.println("[1] View All Books");
        System.out.println("[2] Issue Book");
        System.out.println("[3] Return Book");
        System.out.println("[4] View your Issued Books");
        System.out.println("[5] Logout");
        System.out.print(ConsoleColors.purple+"Enter your choice [1/2/3/4/5]: "+ConsoleColors.reset);
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                Books.viewAllBooks("Student");
                break;
            case 2:
                issueBook();
                break;
            case 3:
                returnBook();
                break;
            case 4:
                viewYourIssuedBooks();
                break;
            case 5:
                System.out.println();
                System.out.println(ConsoleColors.green+"(Logged out successfully!)"+ConsoleColors.reset);
                Main.startApplication();
            default:
                System.out.println();
                System.out.println(ConsoleColors.red+"(Invalid choice, try again!)"+ConsoleColors.reset);
                showStudentOptions();
                break;
        }
    }

    // ISSUE BOOK
    public void issueBook() {
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Let's issue a book ---"+ConsoleColors.reset);
        System.out.print("Enter Book ID: ");
        int book_id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your Username: ");
        String username = sc.nextLine();

        String checkBook = "SELECT * FROM books WHERE book_id = ?";
        String checkUsername = "SELECT * FROM users WHERE username = ?";
        try {

            PreparedStatement pStmt1 = conn.prepareStatement(checkBook);
            pStmt1.setInt(1, book_id);
            ResultSet rs1 = pStmt1.executeQuery();

            PreparedStatement pStmt2 = conn.prepareStatement(checkUsername);
            pStmt2.setString(1, username);
            ResultSet rs2 = pStmt2.executeQuery();

            if (rs1.next() && rs2.next()) {
                String bookName = rs1.getString("title");
                int available = rs1.getInt("availability");

                if (available == 1) {

                    String insertQuery = "INSERT INTO issued_books(book_id, title, username) VALUES(?,?,?)";
                    PreparedStatement pStmt3 = conn.prepareStatement(insertQuery);
                    String updateQuery = "UPDATE books SET availability = 0 WHERE book_id = ?";
                    PreparedStatement pStmt4 = conn.prepareStatement(updateQuery);

                    pStmt4.setInt(1, book_id);
                    pStmt3.setInt(1, book_id);
                    pStmt3.setString(2, bookName);
                    pStmt3.setString(3, username);

                    pStmt4.executeUpdate();
                    int rows = pStmt3.executeUpdate();
                    if (rows > 0) {
                        System.out.println();
                        System.out.println(ConsoleColors.green+"(Book '" + bookName + "' issued successfully!)"+ConsoleColors.reset);
                        showStudentOptions();
                    }
                } else {
                    System.out.println();
                    System.out.println(ConsoleColors.red+"(We're sorry, book not available at this time!)"+ConsoleColors.reset);
                    showStudentOptions();
                }
            } else {
                System.out.println();
                System.out.println(ConsoleColors.red+"(Please enter valid Username and Book ID!)"+ConsoleColors.reset);
                issueBook();
            }
        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to issue book!)"+ConsoleColors.reset);
            e.printStackTrace();
        } 
    }

    // RETURN BOOK
    public void returnBook() {
        System.out.println();
        System.out.println(ConsoleColors.cyan+"--- Let's return a book ---"+ConsoleColors.reset);
        System.out.print("Enter Book ID: ");
        int book_id = sc.nextInt();

        String checkBook = "SELECT * FROM books WHERE book_id = ?";

        try {
            PreparedStatement pStmt1 = conn.prepareStatement(checkBook);
            pStmt1.setInt(1, book_id);
            ResultSet rs = pStmt1.executeQuery();

            if (rs.next()) {
                String deleteQuery = "DELETE FROM issued_books WHERE book_id = ?";
                PreparedStatement pStmt2 = conn.prepareStatement(deleteQuery);
                pStmt2.setInt(1, book_id);
                int rows = pStmt2.executeUpdate();

                if (rows>0) {
                    String updateQuery = "UPDATE books SET availability = 1 WHERE book_id = ?";
                    PreparedStatement pStmt4 = conn.prepareStatement(updateQuery);
                    
                    pStmt4.setInt(1, book_id);
                    pStmt4.executeUpdate();

                    System.out.println();
                    System.out.println(ConsoleColors.green+"(Book has been returned successfully!)"+ConsoleColors.reset);
                    showStudentOptions();
                }
            } else {
                System.out.println();
                System.out.println(ConsoleColors.red+"(Please enter valid Book ID!)"+ConsoleColors.reset);
                returnBook();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // VIEW YOUR ISSUED BOOKS
    public void viewYourIssuedBooks() {
        sc.nextLine();
        System.out.print("Enter your username: ");
        String username = sc.nextLine();
        String query="SELECT * FROM issued_books WHERE username = ?";
        try {
            PreparedStatement Pstmt=conn.prepareStatement(query);
            Pstmt.setString(1, username);
            ResultSet rs=Pstmt.executeQuery();

            System.out.println(ConsoleColors.cyan+"FETCHING YOUR ISSUED BOOKS "+ConsoleColors.reset);
            ConsoleColors.loading();

            System.out.println(ConsoleColors.cyan+"--- Your Issued Books ---");
            System.out.println("------------------------------------------------");
            System.out.println("Book ID  |  Title  |  Issue Date  |  Return Date");
            System.out.println("------------------------------------------------"+ConsoleColors.reset);

            while (rs.next()) {
                int bookId=rs.getInt("book_id");
                String title=rs.getString("title");
                String issueDate=rs.getString("issued_date");
                String returnDate=rs.getString("return_date");
                System.out.println(bookId+"  |  "+title+"  |  "+issueDate+"  |  "+returnDate);
            }
        } catch (SQLException e) {
            System.out.println();
            System.out.println(ConsoleColors.red+"(Failed to fetch data!)"+ConsoleColors.reset);
            e.printStackTrace();
        } finally {
            System.out.print("Go back to menu? (Y/N):");
            String menuAgain=sc.next();
            if(menuAgain.equalsIgnoreCase("y")){
                showStudentOptions();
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
