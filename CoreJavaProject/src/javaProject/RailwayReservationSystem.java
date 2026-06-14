package javaProject;

import java.util.*;

public class RailwayReservationSystem
        implements RecordOperations {

    private Scanner sc = new Scanner(System.in);

    private HashMap<String, User> users =
            new HashMap<>();

    private ArrayList<Record> records =
            FileManager.loadRecords();

    public static void main(String[] args) {

        RailwayReservationSystem rs =
                new RailwayReservationSystem();

        rs.menu();
    }

    public void menu() {

        while (true) {

            System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");

            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Add Records");
            System.out.println("4. Update Records");
            System.out.println("5. Delete Records");
            System.out.println("6. Search Records");
            System.out.println("7. View Reports");
            System.out.println("8. Admin Operations");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");

            try {

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        register();
                        break;

                    case 2:
                        login();
                        break;

                    case 3:
                        addRecord();
                        break;

                    case 4:
                        updateRecord();
                        break;

                    case 5:
                        deleteRecord();
                        break;

                    case 6:
                        searchRecord();
                        break;

                    case 7:
                        viewReports();
                        break;

                    case 8:
                        adminOperations();
                        break;

                    case 9:
                        System.out.println("Thank You");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (InputMismatchException e) {

                System.out.println("Enter Valid Number");
                sc.nextLine();
            }
        }
    }

    private void register() {

        System.out.print("Username : ");
        String username = sc.next();

        if (users.containsKey(username)) {

            System.out.println("User Already Exists");
            return;
        }

        System.out.print("Password : ");
        String password = sc.next();

        users.put(username,
                new User(username, password));

        System.out.println("Registration Successful");
    }

    private void login() {

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        if (users.containsKey(username)
                && users.get(username)
                .getPassword()
                .equals(password)) {

            System.out.println("Login Successful");

        } else {

            System.out.println("Invalid Login");
        }
    }

    @Override
    public void addRecord() {

        try {

            System.out.print("ID : ");
            int id = sc.nextInt();

            for (Record r : records) {

                if (r.getId() == id) {

                    System.out.println("Duplicate ID");
                    return;
                }
            }

            sc.nextLine();

            System.out.print("Name : ");
            String name = sc.nextLine();

            System.out.print("Contact : ");
            String contact = sc.nextLine();

            System.out.print("Category : ");
            String category = sc.nextLine();

            System.out.print("Status : ");
            String status = sc.nextLine();

            records.add(
                    new Record(id,
                            name,
                            contact,
                            category,
                            status));

            FileManager.saveRecords(records);

            System.out.println("Record Added Successfully");

        } catch (Exception e) {

            System.out.println("Invalid Input");
        }
    }

    @Override
    public void updateRecord() {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        for (Record r : records) {

            if (r.getId() == id) {

                System.out.print("New Name : ");
                r.setName(sc.nextLine());

                System.out.print("New Contact : ");
                r.setContactNumber(sc.nextLine());

                System.out.print("New Category : ");
                r.setCategory(sc.nextLine());

                System.out.print("New Status : ");
                r.setStatus(sc.nextLine());

                FileManager.saveRecords(records);

                System.out.println("Updated Successfully");
                return;
            }
        }

        System.out.println("Record Not Found");
    }

    @Override
    public void deleteRecord() {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();

        Iterator<Record> iterator =
                records.iterator();

        while (iterator.hasNext()) {

            Record r = iterator.next();

            if (r.getId() == id) {

                iterator.remove();

                FileManager.saveRecords(records);

                System.out.println("Deleted Successfully");
                return;
            }
        }

        System.out.println("Record Not Found");
    }

    @Override
    public void searchRecord() {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();

        for (Record r : records) {

            if (r.getId() == id) {

                System.out.println(r);
                return;
            }
        }

        System.out.println("Record Not Found");
    }

    @Override
    public void viewReports() {

        if (records.isEmpty()) {

            System.out.println("No Records Available");
            return;
        }

        for (Record r : records) {

            System.out.println("---------------------");
            System.out.println(r);
        }
    }

    private void adminOperations() {

        System.out.print("Enter Admin Password : ");

        String password = sc.next();

        if (password.equals("admin123")) {

            System.out.println("\n===== ADMIN REPORT =====");

            System.out.println("Total Users : "
                    + users.size());

            System.out.println("Total Records : "
                    + records.size());

        } else {

            System.out.println("Invalid Admin Password");
        }
    }
}
