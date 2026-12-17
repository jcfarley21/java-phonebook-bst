public class PhoneBook implements PhoneBookInterface {
    private BinarySearchTree<Person> person;
    private int count;

    public PhoneBook() {
        person = new BinarySearchTree<>();
    }

    public void add(Person info) throws PhoneBookException {
        if (person.search(info) != null) {
            throw new PhoneBookException("Name already exists. Enter a unique name");
        }

        person.insert(info);
        count++;
    }

    public void delete(String name) throws PhoneBookException {
        Person temp = new Person(name);
        BSTNode<Person> tempPerson = person.search(temp);

        if (tempPerson == null ) {
            throw new PhoneBookException("Name doesn't exist");
        }
        person.delete(tempPerson.data);
        count--;
    }

    public String find(String name) throws PhoneBookException {
        Person temp = new Person(name);
        BSTNode<Person> searchPerson = person.search(temp);

        if (person.isEmpty()) {
            throw new PhoneBookException("Empty phone book");
        }
        if (searchPerson == null) {
            throw new PhoneBookException("Person doesn't exist");
        }

        return searchPerson.data.getPhoneNumber();
    }

    public int count() {return count;}

    public void printInorder() {person.inorder();}

}
