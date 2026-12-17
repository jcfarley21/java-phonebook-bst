public interface PhoneBookInterface {
    public void add(Person info) throws PhoneBookException;
    public void delete(String name) throws PhoneBookException;
    public String find(String name) throws PhoneBookException;
    public int count();
}
