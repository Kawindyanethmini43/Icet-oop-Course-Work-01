import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Contact {
    private String id;
    private String name;
    private String phoneNumber;
    private String company;
    private double salary;
    private String birthday;

    public Contact(String id, String name, String phoneNumber, String company, double salary, String birthday) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.company = company;
        this.salary = salary;
        this.birthday = birthday;
    }

    // Encapsulated Business Logic Accessors & Mutators
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getBirthday() { return birthday; }
}

public class IFriendContactsOrganizer {
    // Dynamic structural expansion model avoiding forbidden collection helper classes
    private static Contact[] contactsArray = new Contact[0];
    private static int contactCounter = 1; 
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            clearConsole();
            System.out.println("=======================================================================");
            System.out.println("    _______   _______   ______   _______   _         _   ______     ");
            System.out.println("   |_   ___| |_   __ \\ |_   _ | |_   __ \\ | |       | | |_   _ .   ");
            System.out.println("     | |_      | |__) |  | |      | |__) || |   _   | |   | | . \\  ");
            System.out.println("     |  _|     |  __ /   | |      |  ___/ | |  / \\  | |   | |  | |  ");
            System.out.println("    _| |_     _| |  \\ \\_ | |_    _| |_    | | /   \\ | |  _| |_.' /  ");
            System.out.println("   |_____|   |____| |___||____|  |_____|  |___/   \\___| |______.'   ");
            System.out.println("\n                       Contacts Organizer                            ");
            System.out.println("=======================================================================");
            System.out.println("\n\t[01] ADD Contacts");
            System.out.println("\t[02] UPDATE Contacts");
            System.out.println("\t[03] DELETE Contacts");
            System.out.println("\t[04] SEARCH Contacts");
            System.out.println("\t[05] LIST Contacts");
            System.out.println("\t[06] Exit");
            System.out.print("\nEnter an option to continue -> ");
            
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1": case "01": addContacts(); break;
                case "2": case "02": updateContacts(); break;
                case "3": case "03": deleteContacts(); break;
                case "4": case "04": searchContacts(); break;
                case "5": case "05": listContacts(); break;
                case "6": case "06": 
                    System.out.println("\nThank you for using iFriend Contacts Organizer. Goodbye!");
                    System.exit(0);
                default: 
                    System.out.println("\nInvalid option! Press Enter to refresh...");
                    scanner.nextLine();
            }
        }
    }

    // ------------------- [01] ADD CONTACTS -------------------
    public static void addContacts() {
        while (true) {
            clearConsole();
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                     Add Contact to the list                   |");
            System.out.println("+---------------------------------------------------------------+");
            
            String id = String.format("C%04d", contactCounter);
            System.out.println("\n" + id);
            System.out.println("=====\n");

            System.out.print("Name             : ");
            String name = scanner.nextLine().trim();

            // Strict Validation Loop for Mobile Numbers
            String phoneNumber = "";
            while (true) {
                System.out.print("Phone Number     : ");
                phoneNumber = scanner.nextLine().trim();
                if (phoneNumber.length() == 10 && phoneNumber.startsWith("0")) {
                    break;
                }
                System.out.println("\n\tInvalid phone number...");
                System.out.print("\tDo you want to add phone number again (Y/N): ");
                String choice = scanner.nextLine().trim();
                if (!choice.equalsIgnoreCase("Y")) return;
                // Native terminal line correction code sequence from course guidelines
                System.out.print("\033[4A\033[0J");
            }

            System.out.print("Company Name     : ");
            String company = scanner.nextLine().trim();

            // Currency Input Validation Loop
            double salary = -1;
            while (salary <= 0) {
                System.out.print("Salary           : ");
                try {
                    salary = Double.parseDouble(scanner.nextLine().trim());
                    if (salary <= 0) System.out.println("Salary must be a positive value.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid entry. Please enter a valid number for salary.");
                }
            }

            // Calendar Birthday Validation Loop
            String birthday = "";
            while (true) {
                System.out.print("B'Day(YYYY-MM-DD): ");
                birthday = scanner.nextLine().trim();
                if (isValidBirthday(birthday)) {
                    break;
                }
                System.out.println("\n\tInvalid Birthday...");
                System.out.print("\tDo you want to input birthday again (Y/N): ");
                String choice = scanner.nextLine().trim();
                if (!choice.equalsIgnoreCase("Y")) return;
                System.out.print("\033[4A\033[0J");
            }

            // Dynamic allocation mechanism to stretch structural array records manually
            Contact[] temp = new Contact[contactsArray.length + 1];
            for (int i = 0; i < contactsArray.length; i++) {
                temp[i] = contactsArray[i];
            }
            temp[contactsArray.length] = new Contact(id, name, phoneNumber, company, salary, birthday);
            contactsArray = temp;
            contactCounter++;

            System.out.println("\n\tContact has been added successfully...");
            System.out.print("\nDo you want to add another Contact (Y/N): ");
            String choice = scanner.nextLine().trim();
            if (!choice.equalsIgnoreCase("Y")) break;
        }
    }

    // ------------------- [02] UPDATE CONTACTS -------------------
    public static void updateContacts() {
        while (true) {
            clearConsole();
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                         UPDATE Contact                        |");
            System.out.println("+---------------------------------------------------------------+");
            
            System.out.print("\nSearch Contact by Name or Phone Number - ");
            String searchKey = scanner.nextLine().trim();
            int index = findContactIndex(searchKey);

            if (index == -1) {
                System.out.println("\n\tNo contact found for " + searchKey + "...");
                System.out.print("\nDo you want to try a new search (Y/N): ");
                if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) break;
                continue;
            }

            Contact c = contactsArray[index];
            printContactDetails(c);

            System.out.println("\nWhat do you want to update...");
            System.out.println("\t[01] Name");
            System.out.println("\t[02] Phone Number");
            System.out.println("\t[03] Company Name");
            System.out.println("\t[04] Salary");
            System.out.print("\nEnter an option to continue -> ");
            String fieldOption = scanner.nextLine().trim();

            switch (fieldOption) {
                case "1": case "01":
                    System.out.println("\nUpdate Name");
                    System.out.println("=============");
                    System.out.print("Input new name - ");
                    c.setName(scanner.nextLine().trim());
                    break;
                case "2": case "02":
                    System.out.println("\nUpdate Phone Number");
                    System.out.println("=====================");
                    while (true) {
                        System.out.print("Input new phone number - ");
                        String newPhone = scanner.nextLine().trim();
                        if (newPhone.length() == 10 && newPhone.startsWith("0")) {
                            c.setPhoneNumber(newPhone);
                            break;
                        }
                        System.out.println("Invalid phone number format. It must be 10 digits starting with 0.");
                    }
                    break;
                case "3": case "03":
                    System.out.println("\nUpdate Company Name");
                    System.out.println("=====================");
                    System.out.print("Input new company name - ");
                    c.setCompany(scanner.nextLine().trim());
                    break;
                case "4": case "04":
                    System.out.println("\nUpdate Salary");
                    System.out.println("=============");
                    while (true) {
                        System.out.print("Input new salary - ");
                        try {
                            double newSalary = Double.parseDouble(scanner.nextLine().trim());
                            if (newSalary > 0) {
                                c.setSalary(newSalary);
                                break;
                            }
                        } catch (NumberFormatException e) {}
                        System.out.println("Invalid value. Salary must be a positive number.");
                    }
                    break;
                default:
                    System.out.println("Selection out of bounds. Cancelling parameter update.");
                    return;
            }

            System.out.println("\n\tContact has been update successfully...");
            System.out.print("\nDo you want to update another Contact (Y/N): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) break;
        }
    }

    // ------------------- [03] DELETE CONTACTS -------------------
    public static void deleteContacts() {
        while (true) {
            clearConsole();
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                         DELETE Contact                        |");
            System.out.println("+---------------------------------------------------------------+");

            System.out.print("\nSearch Contact by Name or Phone Number - ");
            String searchKey = scanner.nextLine().trim();
            int index = findContactIndex(searchKey);

            if (index == -1) {
                System.out.println("\n\tNo contact found for " + searchKey + "...");
                System.out.print("\nDo you want to try a new search (Y/N): ");
                if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) break;
                continue;
            }

            printContactDetails(contactsArray[index]);

            System.out.print("\nDo you want to delete this Contact (Y/N): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
                // Manually shrinking arrays down to purge references safely without collection framework classes
                Contact[] temp = new Contact[contactsArray.length - 1];
                int loc = 0;
                for (int i = 0; i < contactsArray.length; i++) {
                    if (i != index) {
                        temp[loc++] = contactsArray[i];
                    }
                }
                contactsArray = temp;
                System.out.println("\n\tCustomer has been deleted successfully...");
            } else {
                System.out.println("\n\tDeletion cancelled.");
            }

            System.out.print("\nDo you want to delete another Contact (Y/N): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) break;
        }
    }

    // ------------------- [04] SEARCH CONTACTS -------------------
    public static void searchContacts() {
        while (true) {
            clearConsole();
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                         SEARCH Contact                        |");
            System.out.println("+---------------------------------------------------------------+");

            System.out.print("\nSearch Contact by Name or Phone Number - ");
            String searchKey = scanner.nextLine().trim();
            int index = findContactIndex(searchKey);

            if (index == -1) {
                System.out.println("\n\tNo contact found for " + searchKey + "...");
                System.out.print("\nDo you want to try a new search (Y/N): ");
                if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) break;
                continue;
            }

            printContactDetails(contactsArray[index]);

            System.out.print("\nDo you want to search another contact (Y/N): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) break;
        }
    }

    // ------------------- [05] LIST / SORT CONTACTS -------------------
    public static void listContacts() {
        while (true) {
            clearConsole();
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                          SORT Contact                         |");
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("\n\t[01] Sorting by Name");
            System.out.println("\t[02] Sorting by Salary");
            System.out.println("\t[03] Sorting by Birthday");
            System.out.print("\nEnter an option to continue -> ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": case "01": printSortedTable("Name"); return;
                case "2": case "02": printSortedTable("Salary"); return;
                case "3": case "03": printSortedTable("Birthday"); return;
                default:
                    System.out.println("Invalid parameter chosen flag.");
            }
        }
    }

    private static void printSortedTable(String criteria) {
        clearConsole();
        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                             List Contact by " + criteria + "                        |");
        System.out.println("+-----------------------------------------------------------------------------+");

        // Local cloning to avoid updating indices globally during sorting execution
        Contact[] sorted = new Contact[contactsArray.length];
        for (int i = 0; i < contactsArray.length; i++) {
            sorted[i] = contactsArray[i];
        }

        // Compliant procedural Bubble Sort Implementation (Avoiding Arrays.sort)
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                boolean swap = false;
                if (criteria.equals("Name")) {
                    if (sorted[j].getName().compareToIgnoreCase(sorted[j + 1].getName()) > 0) swap = true;
                } else if (criteria.equals("Salary")) {
                    if (sorted[j].getSalary() > sorted[j + 1].getSalary()) swap = true;
                } else if (criteria.equals("Birthday")) {
                    if (sorted[j].getBirthday().compareTo(sorted[j + 1].getBirthday()) > 0) swap = true;
                }

                if (swap) {
                    Contact temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        // Print Grid
        System.out.println("+------------+------------+--------------+--------------+------------+------------+");
        System.out.printf("| %-10s | %-10s | %-12s | %-12s | %-10s | %-10s |\n", "Contact ID", "Name", "Phone Number", "Company", "Salary", "Birthday");
        System.out.println("+------------+------------+--------------+--------------+------------+------------+");
        for (Contact c : sorted) {
            System.out.printf("| %-10s | %-10s | %-12s | %-12s | %-10.1f | %-10s |\n", 
                c.getId(), c.getName(), c.getPhoneNumber(), c.getCompany(), c.getSalary(), c.getBirthday());
        }
        System.out.println("+------------+------------+--------------+--------------+------------+------------+");

        System.out.print("\nDo you want to go Home Page (Y/N): ");
        scanner.nextLine();
    }

    // ------------------- HELPERS & UTILITIES -------------------
    private static int findContactIndex(String key) {
        for (int i = 0; i < contactsArray.length; i++) {
            if (contactsArray[i].getName().equalsIgnoreCase(key) || contactsArray[i].getPhoneNumber().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    private static void printContactDetails(Contact c) {
        System.out.println("\n\tContact ID       : " + c.getId());
        System.out.println("\tName             : " + c.getName());
        System.out.println("\tPhone Number     : " + c.getPhoneNumber());
        System.out.println("\tCompany Name     : " + c.getCompany());
        System.out.println("\tSalary           : " + c.getSalary());
        System.out.println("\tB'Day(YYYY-MM-DD): " + c.getBirthday());
    }

    private static boolean isValidBirthday(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate bday = LocalDate.parse(dateStr, formatter);
            return bday.isBefore(LocalDate.now()); 
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Official native OS clear console sequence matching Page 13 instructions
    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            // Context Safe Catch Block
        }
    }
}
