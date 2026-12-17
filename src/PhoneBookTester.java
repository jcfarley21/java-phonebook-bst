public class PhoneBookTester {
    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();
        book.add(new Person("Johnny", "2164548888"));
        book.add(new Person("Dillan", "31345567890"));
        book.add(new Person("Jeff", "3456789012"));
        book.add(new Person("Zack", "1234555678"));
        //book.add(new Person("Jeffz", "3456789012"));

        //book.print();
        //System.out.println(book.find("Dillan"));
        //System.out.println();
        //System.out.println(book.delete("Dillan"));
        //System.out.println(book.find("Dillan"));
        //book.delete("Zackx");
        //book.delete("Johnny");
        //System.out.println(book.delete("Johnny"));

        book.printInorder();
        //System.out.println(book.find("Johnny"));

    }
}
