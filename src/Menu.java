import java.util.InputMismatchException;
import java.util.Scanner;
public class Menu {
    public static void main(String[] args) {

        mainMenu();

    }

    public static void mainMenu() {
        Scanner scanner = new Scanner(System.in);
        PhoneBook book = new PhoneBook();

        System.out.println("========= PHONE BOOK RECORDS ========");
        //book.add(new Person("Jeff", "12345678"));
        //book.add(new Person("Teff", "12345678"));

        book.printInorder();
        System.out.println();

            while (true) {
                try {
                    System.out.println("============== MENU ================");
                    System.out.println("1. ADD NEW CONTACT");
                    System.out.println("2. SEARCH");
                    System.out.println("3. DELETE CONTACT");
                    System.out.println("4. VIEW PHONEBOOK");
                    System.out.println("5. QUIT");
                    System.out.println("===================================");
                    System.out.print("Selection: ");

                    int userInput = scanner.nextInt();
                    scanner.nextLine();

                    //If the user input isn't a menu number 1-5 Try again
                    while (userInput < 1 || userInput > 5) {
                        System.out.println("Try again.");
                        System.out.print("Selection: ");
                        userInput = scanner.nextInt();
                        scanner.nextLine();
                    }
                    // Exit program
                    if (userInput == 5) {
                        break;
                    }
                    String inputName;
                    String inputNumber;

                    switch (userInput) {
                        case 1:
                            //Make sure that you can't have duplicate phone numbers and make sure hte numbers are 7
                            // characters long
                            System.out.println("Enter name");
                            inputName = scanner.nextLine();
                            System.out.println("Enter a phone number (numbers only, at least 7)");
                            inputNumber = scanner.nextLine();

                            while (!inputNumber.matches("\\d{7,}")) {
                                System.out.println("Invalid. numbers only, no spaces or dashes, at least 7.");
                                System.out.print("Phone number: ");
                                inputNumber = scanner.nextLine();
                            }

                            book.add(new Person(inputName, inputNumber));
                            System.out.println("User added successfully!");
                            System.out.println();
                            System.out.println("========= PHONE BOOK RECORDS ========");
                            book.printInorder();
                            System.out.println();
                            break;
                        case 2:
                            // Make sure there is an ignoreCase so that the user can type uppercase and lowercase
                            System.out.println("Enter name");
                            inputName = scanner.nextLine();
                            System.out.println("result: " + book.find(inputName));
                            break;
                        case 3:
                            System.out.println("Delete by user name");
                            inputName = scanner.nextLine();
                            book.delete(inputName);
                            System.out.println("User has been successfully deleted");
                            System.out.println();
                            System.out.println("========= PHONE BOOK RECORDS ========");
                            book.printInorder();
                            System.out.println();
                            break;
                        case 4:
                            if (book.count() > 0) {
                                System.out.println();
                                System.out.println("========= PHONE BOOK RECORDS ========");
                                book.printInorder();
                                System.out.println();
                            } else {
                                System.out.println("Phone book is empty");
                            }
                            break;
                    }
                } catch (InputMismatchException e1) {
                    scanner.nextLine();
                    System.out.println(e1.getMessage());
                } catch (PhoneBookException e2) {
                    System.out.println(e2.getMessage());
                } catch (StringIndexOutOfBoundsException e3) {
                    scanner.nextLine();
                    System.out.println("Enter a valid phone number without spaces or dashes or() ");
                }
            }

        System.out.println();
        System.out.println("========= PHONE BOOK RECORDS ========");
        book.printInorder();
    }

}
