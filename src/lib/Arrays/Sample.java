package lib.Arrays;

public class Sample {

    public static void main(String[] args) {

        Bank bank = new Bank("National Australia Bank");

        bank.addBranch("Adelaide");

        bank.addCustomer("Adelaide", "Tim", 50.05);
        bank.addCustomer("Adelaide", "Mike", 175.34);
        bank.addCustomer("Adelaide", "Percy", 220.12);

        bank.addCustomerTransaction("Adelaide", "Tim", 44.22);
        bank.addCustomerTransaction("Adelaide", "Tim", 12.44);
        bank.addCustomerTransaction("Adelaide", "Mike", 1.65);

        bank.listCustomers("Adelaide", true);

//
//        bank.addCustomerTransaction("Adelaide", "Tim", 44.22);
//        bank.addCustomerTransaction("Adelaide", "Tim", 12.44);
//        bank.addCustomerTransaction("Adelaide", "Mike", 1.65);
//
//        bank.listCustomers("Adelaide", true);

//        Album album = new Album("Love", "DSP");
//        album.addSong("Neeve Neeve.......", 2.35);
//        album.addSong("Pushpa Pushpa......", 3.10);
//        album.addSong("Papa Papa......", 4.50);
//
//        System.out.println(album);
//
//        System.out.println("******************************************");
//        System.out.println("                                ");
//
//        Album album1 = new Album("MASS", "DSP");
//        album1.addSong("Neeve Neeve.......", 2.35);
//        album1.addSong("Pushpa Pushpa......", 3.10);
//        album1.addSong("Papa Papa......", 4.50);
//        System.out.println(album1);
//
//        System.out.println("******************************************");
//        System.out.println("                                ");
//
//        album.addToPlayList(1, new LinkedList<Song>());





















//        Contact c1 = Contact.createContact("Raj", "0000000000");
//        Contact c2 = Contact.createContact("Raji", "00000839287");
//MobilePhone mp = new MobilePhone("9999999999");
//mp.addNewContact(c1);
//mp.addNewContact(c2);
//mp.printContacts();

//        MobilePhone mp = new MobilePhone("9999999999");
//        mp.addNewContact(new Contact("John Doe", "555-555-5555"));
//        mp.addNewContact(new Contact("John", "555-555-5555"));
//        mp.addNewContact(new Contact(" Doe", "555-555-5555"));
//        mp.addNewContact(new Contact("Raj", "555-555-5555"));
//mp.updateContact(new Contact("Raj", "555-555-5555"), new Contact("Raji", "555-555-5555"));
//
//
//        mp.printContacts();


//        MP m1 = new MP("09885445855", new ArrayList<>(10));
//        Contact john = new Contact("John Doe", "555-555-5555");
//        Contact johnny = new Contact("Johnny", "555-555-4444");
//        m1.addNewContact(john);
//        m1.addNewContact(johnny);
//
//        m1.printContacts();
//        System.out.println("_________________________________");
//        m1.updateContact(john,new Contact("Johnnie", "555-555-5555"));
//
//        m1.printContacts();
//        System.out.println("_________________________________");
//        m1.removeContact(johnny);
//        m1.printContacts();
//        System.out.println("_________________________________");
//
//
//        System.out.println(m1.queryContact("555-555-5555"));
//


//        String[] items = {"7","   2","8   ","   4","2","6"};
//        System.out.println(lib.Arrays.toString(items));
//        for (String i: items) {
//            String trimmed = i.trim();
//            System.out.print(trimmed);
//        }
//        lib.Arrays.sort(items);
//        System.out.println(lib.Arrays.toString(items));
//
//        ArrayList<String> list = new ArrayList<>();
//        for (String i: items) {
//            String trimmed = i.trim();
//            list.add(trimmed);
//        }
//        System.out.println(list);
//
//        String[] items2 = list.toArray(new String[list.size()]);
//        System.out.println(lib.Arrays.toString(items2));
//        System.out.println(items2.getClass().getName());
    }
}
