package LA5Q;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
The main class provides a simple, user-friendly console interface
for boarding and disembarking passengers

This class allows anyone with no programming experience to interact with it
 */

public class Main {

    //header
    public static void myHeader(){
        System.out.println("\n========================================");
        System.out.println("Airplane Boarding & Disembarking System");
        System.out.println("========================================");
    }

    //footer
    public static void myFooter(){
        System.out.println("\n========================================");
        System.out.println("End of Simulation");
        System.out.println("========================================");
    }

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        BoardingSystem bs = new BoardingSystem();

        int choice;

        myHeader();

        //prints main menu
        do {
            System.out.println("\n--------------- MENU ---------------");
            System.out.println("1. Add passenger to check-in queue");
            System.out.println("2. View check-in queue");
            System.out.println("3. Remove passengers from check-in queue");
            System.out.println("4. Board passengers");
            System.out.println("5. View seat map");
            System.out.println("6. Disembark passengers");
            System.out.println("7. Exit");
            System.out.print("\nEnter choice: ");

            //catch Mismatch Exception
            try {
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    //nested menu to allow multiple passengers to be added at once
                    boolean adding = true;
                    while (adding) {
                        System.out.print("\nEnter passenger name (or type 'exit' to exit): ");
                        String name = sc.nextLine();

                        if (name.equalsIgnoreCase("exit")) {
                            adding = false; //exit nested loop
                        } else if (name.trim().isEmpty()) {
                            System.out.println("\nName cannot be empty. Try again");
                        } else {
                            bs.addPassenger(name); //add passenger to queue
                        }
                    }
                    break;

                case 2:
                    //view current queue
                    bs.printQueue();
                    break;

                case 3:
                    //nested menu for batch removal by name
                    boolean removing = true;
                    while (removing) {
                        System.out.println("\nEnter passenger name(s) to remove (comma-separated), or type 'exit' to exit");
                        String input = sc.nextLine();

                        if (input.equalsIgnoreCase("exit")) {
                            removing = false; // exit nested removal menu
                        } else {
                            String[] names = input.split(",");
                            for (String name : names) {
                                bs.removePassengerByName(name.trim());
                            }
                        }
                    }
                    break;

                case 4:
                    //board passengers in check-in queue back-to-front
                    bs.boardPassengers();
                    break;

                case 5:
                    //view seat map
                    bs.printSeatmap();
                    break;

                case 6:
                    //disembark passengers front-to-back
                    bs.disembark();
                    break;

                case 7:
                    //exit application
                    System.out.println("\nExiting application...");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please enter 1-7.");
            }
            //catch Mismatch Exception
        } catch (InputMismatchException e) {
                System.out.println("\nInvalid input! Please enter 1-7.");
                sc.nextLine();
                choice=-1;
            }
        } while (choice != 7);

        myFooter();
    }
}
