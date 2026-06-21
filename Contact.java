import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// ---------------- CONTACT CLASS ----------------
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

// ---------------- MAIN CLASS ----------------
public class IFriendContactsOrganizer {

    private static Contact[] contactsArray = new Contact[0];
    private static int contactCounter = 1;
    private static Scanner scanner = new Scanner(System.in);

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {
        while (true) {
            clearConsole();

            System.out.println("======================================");
            System.out.println("   iFriend Contacts Organizer");
            System.out.println("======================================");
            System.out.println("[1] Add Contact");
            System.out.println("[2] Update Contact");
            System.out.println("[3] Delete Contact");
            System.out.println("[4] Search Contact");
            System.out.println("[5] List Contacts");
            System.out.println("[6] Exit");
            System.out.print("Choose option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1": addContacts(); break;
                case "2": updateContacts(); break;
                case "3": deleteContacts(); break;
                case "4": searchContacts(); break;
                case "5": listContacts(); break;
                case "6":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    // ---------------- ADD ----------------
    public static void addContacts() {

        String id = String.format("C%04d", contactCounter++);

        System.out.print("Name: ");
        String name = scanner.nextLine();

        String phone;
        while (true) {
            System.out.print("Phone (10 digits start 0): ");
            phone = scanner.nextLine();
            if (phone.length() == 10 && phone.startsWith("0")) break;
            System.out.println("Invalid phone!");
        }

        System.out.print("Company: ");
        String company = scanner.nextLine();

        double salary;
        while (true) {
            try {
                System.out.print("Salary: ");
                salary = Double.parseDouble(scanner.nextLine());
                if (salary > 0) break;
            } catch (Exception e) {}
            System.out.println("Invalid salary!");
        }

        String birthday;
        while (true) {
            System.out.print("Birthday (YYYY-MM-DD): ");
            birthday = scanner.nextLine();
            if (isValidBirthday(birthday)) break;
            System.out.println("Invalid birthday!");
        }

        Contact[] temp = new Contact[contactsArray.length + 1];

        for (int i = 0; i < contactsArray.length; i++) {
            temp[i] = contactsArray[i];
        }

        temp[temp.length - 1] = new Contact(id, name, phone, company, salary, birthday);
        contactsArray = temp;

        System.out.println("Contact added!");
    }

    // ---------------- UPDATE ----------------
    public static void updateContacts() {
        System.out.print("Search name/phone: ");
        String key = scanner.nextLine();

        int index = findContactIndex(key);

        if (index == -1) {
            System.out.println("Not found!");
            return;
        }

        Contact c = contactsArray[index];

        System.out.print("New name: ");
        c.setName(scanner.nextLine());

        System.out.print("New phone: ");
        c.setPhoneNumber(scanner.nextLine());

        System.out.print("New company: ");
        c.setCompany(scanner.nextLine());

        System.out.print("New salary: ");
        c.setSalary(Double.parseDouble(scanner.nextLine()));

        System.out.println("Updated successfully!");
    }

    // ---------------- DELETE ----------------
    public static void deleteContacts() {

        System.out.print("Search name/phone: ");
        String key = scanner.nextLine();

        int index = findContactIndex(key);

        if (index == -1) {
            System.out.println("Not found!");
            return;
        }

        Contact[] temp = new Contact[contactsArray.length - 1];

        int j = 0;
        for (int i = 0; i < contactsArray.length; i++) {
            if (i != index) {
                temp[j++] = contactsArray[i];
            }
        }

        contactsArray = temp;
        System.out.println("Deleted successfully!");
    }

    // ---------------- SEARCH ----------------
    public static void searchContacts() {
        System.out.print("Search name/phone: ");
        String key = scanner.nextLine();

        int index = findContactIndex(key);

        if (index == -1) {
            System.out.println("Not found!");
            return;
        }

        printContact(contactsArray[index]);
    }

    // ---------------- LIST ----------------
    public static void listContacts() {

        Contact[] sorted = new Contact[contactsArray.length];

        for (int i = 0; i < contactsArray.length; i++) {
            sorted[i] = contactsArray[i];
        }

        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - i - 1; j++) {

                if (sorted[j].getName().compareToIgnoreCase(sorted[j + 1].getName()) > 0) {
                    Contact t = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = t;
                }
            }
        }

        for (Contact c : sorted) {
            printContact(c);
        }
    }

    // ---------------- HELPERS ----------------
    private static int findContactIndex(String key) {
        for (int i = 0; i < contactsArray.length; i++) {
            if (contactsArray[i].getName().equalsIgnoreCase(key)
                    || contactsArray[i].getPhoneNumber().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    private static void printContact(Contact c) {
        System.out.println("-------------------");
        System.out.println("ID: " + c.getId());
        System.out.println("Name: " + c.getName());
        System.out.println("Phone: " + c.getPhoneNumber());
        System.out.println("Company: " + c.getCompany());
        System.out.println("Salary: " + c.getSalary());
        System.out.println("Birthday: " + c.getBirthday());
    }

    private static boolean isValidBirthday(String date) {
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate d = LocalDate.parse(date, f);
            return d.isBefore(LocalDate.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {}
    }
}