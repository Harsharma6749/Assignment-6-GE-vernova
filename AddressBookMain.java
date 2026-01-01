import java.util.*;

class Person {
    String firstname;
    String lastname;
    String address;
    String city;
    String state;
    String zip;
    String phone;
    String email;

    Person(String firstname, String lastname, String address, String city,
           String state, String zip, String phone, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
    }
}

class AddressBook {
    ArrayList<Person> persons = new ArrayList<>();

    void addperson(Person person) {
        persons.add(person);
    }

    void editperson(String firstname) {
        for (Person p : persons) {
            if (p.firstname.equals(firstname)) {
                Scanner sc = new Scanner(System.in);
                p.address = sc.nextLine();
                p.city = sc.nextLine();
                p.state = sc.nextLine();
                p.zip = sc.nextLine();
                p.phone = sc.nextLine();
                p.email = sc.nextLine();
            }
        }
    }

    void deleteperson(String firstname) {
        persons.removeIf(p -> p.firstname.equals(firstname));
    }
}

public class AddressBookMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, AddressBook> books = new HashMap<>();

        System.out.println("welcome to address book");

        while (true) {
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                String bookname = sc.nextLine();
                books.put(bookname, new AddressBook());
            }

            if (choice == 2) {
                String bookname = sc.nextLine();
                AddressBook book = books.get(bookname);

                String firstname = sc.nextLine();
                String lastname = sc.nextLine();
                String address = sc.nextLine();
                String city = sc.nextLine();
                String state = sc.nextLine();
                String zip = sc.nextLine();
                String phone = sc.nextLine();
                String email = sc.nextLine();

                Person person = new Person(firstname, lastname, address, city, state, zip, phone, email);
                book.addperson(person);
            }

            if (choice == 3) {
                String bookname = sc.nextLine();
                AddressBook book = books.get(bookname);
                String firstname = sc.nextLine();
                book.editperson(firstname);
            }

            if (choice == 4) {
                String bookname = sc.nextLine();
                AddressBook book = books.get(bookname);
                String firstname = sc.nextLine();
                book.deleteperson(firstname);
            }

            if (choice == 5) {
                String bookname = sc.nextLine();
                AddressBook book = books.get(bookname);

                int count = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < count; i++) {
                    String firstname = sc.nextLine();
                    String lastname = sc.nextLine();
                    String address = sc.nextLine();
                    String city = sc.nextLine();
                    String state = sc.nextLine();
                    String zip = sc.nextLine();
                    String phone = sc.nextLine();
                    String email = sc.nextLine();

                    book.addperson(new Person(firstname, lastname, address, city, state, zip, phone, email));
                }
            }

            if (choice == 0) {
                break;
            }
        }
    }
}
