import java.util.Scanner;

public class MenuNavigation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        int mainMenuChoice;
        int subMenuChoice;

        while (running) {
            System.out.println("Main Menu:");
            System.out.println("1. Option 1");
            System.out.println("2. Option 2");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            mainMenuChoice = scanner.nextInt();

            switch (mainMenuChoice) {
                case 1:
                    boolean subMenuRunning = true;
                    while (subMenuRunning) {
                        System.out.println("Option 1 Submenu:");
                        System.out.println("1. Suboption 1");
                        System.out.println("2. Suboption 2");
                        System.out.println("3. Previous");
                        System.out.println("4. Main Menu");
                        System.out.print("Enter your choice: ");
                        subMenuChoice = scanner.nextInt();

                        switch (subMenuChoice) {
                            case 1:
                                System.out.println("Suboption 1 selected");
                                break;
                            case 2:
                                System.out.println("Suboption 2 selected");
                                break;
                            case 3:
                                System.out.println("Going back to previous menu...");
                                subMenuRunning = false;
                                break;
                            case 4:
                                System.out.println("Going back to main menu...");
                                subMenuRunning = false;
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    }
                    break;
                case 2:
                    subMenuRunning = true;
                    while (subMenuRunning) {
                        System.out.println("Option 2 Submenu:");
                        System.out.println("1. Suboption 1");
                        System.out.println("2. Suboption 2");
                        System.out.println("3. Previous");
                        System.out.println("4. Main Menu");
                        System.out.print("Enter your choice: ");
                        subMenuChoice = scanner.nextInt();

                        switch (subMenuChoice) {
                            case 1:
                                System.out.println("Suboption 1 selected");
                                break;
                            case 2:
                                System.out.println("Suboption 2 selected");
                                break;
                            case 3:
                                System.out.println("Going back to previous menu...");
                                subMenuRunning = false;
                                break;
                            case 4:
                                System.out.println("Going back to main menu...");
                                subMenuRunning = false;
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
}


/**How it works:

1. The program uses a boolean variable running to control the main loop.
2. Inside the main loop, the program displays the main menu and gets the user's choice.
3. Based on the user's choice, the program enters a submenu loop, where it displays the submenu options and gets the user's choice.
4. The submenu loop uses another boolean variable subMenuRunning to control the loop.
5. The user can navigate back to the previous menu or the main menu by selecting the corresponding options.
6. If the user chooses to exit, the running variable is set to false, and the program exits the main loop.

This is a basic example, and you can modify it to fit your specific needs.*/