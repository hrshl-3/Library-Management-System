public class Main {
    public static void main(String[] args) { 
        startApplication();
    }
    public static void startApplication(){
        ConsoleColors.typeText(ConsoleColors.purple+"=== WELCOME TO SMART LIBRARY MANAGEMENT SYSTEM ==="+ConsoleColors.reset);
        String role=Login.showLogin();
        
        if (role==null) {
            System.out.println(ConsoleColors.red+"(Login failed, you're not registered!)"+ConsoleColors.reset);
            Login.showLogin();
        } 
        else if(role.equalsIgnoreCase("Student")){
            System.out.println(ConsoleColors.green+"(Login successful as Student!)"+ConsoleColors.reset);
            Student newStudent=new Student();
            newStudent.showStudentOptions();
        } 
        else if (role.equalsIgnoreCase("Admin")) {
            System.out.println(ConsoleColors.green+"(Login successful as Admin!)"+ConsoleColors.reset);
            Admin newAdmin=new Admin();
            newAdmin.showAdminOptions();
        }
        else {
            System.out.println(ConsoleColors.red+"(Login failed due to unexpected role, please try again!)"+ConsoleColors.reset);
            Login.showLogin();
        }
    }
}
