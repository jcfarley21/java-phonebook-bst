public class BSTNode<T> {
    public T data;
    public BSTNode<T> left;
    public BSTNode<T> right;

    public BSTNode(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "BSTNode{" + "data=" + data + ", left=" + left + ", right=" + right + '}';
    }

}
