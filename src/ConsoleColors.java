public class ConsoleColors {
    //Colors
    public static final String reset="\u001B[0m";
    public static final String red="\u001B[31m";
    public static final String green= "\u001B[32m";
    public static final String yellow="\u001B[33m";
    public static final String blue="\u001B[34m";
    public static final String purple="\u001B[35m";
    public static final String cyan="\u001B[36m";

    //Animations
    public static void loading() {
        for (int index = 0; index < 4; index++) {
            try {
                Thread.sleep(300);
                System.out.println(ConsoleColors.cyan+".");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println(ConsoleColors.reset);
        return;
    }

    public static void typeText(String msg){
        for (char c : msg.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(18);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println();
    }
}
