public class BinarySearchTree<T extends Comparable <? super T>> {
    // Search by String name and use comparable to put names in alphabetical order
    private BSTNode<T> root;

    public BinarySearchTree() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public BSTNode<T> search(T item) {
        return search(item, root);
    }

    private BSTNode<T> search(T item, BSTNode<T> curr) {
        if (isEmpty() || curr == null) {
            return null;
        } else if(curr.data.compareTo(item) == 0) {
            return curr;
        } else if (item.compareTo(curr.data) < 0) {
            return search(item, curr.left);
        } else {
            return search(item, curr.right);
        }
    }

    public void insert(T item){
        root = insert(item,root);
    }

    private BSTNode<T> insert(T item, BSTNode<T> curr){
        if(curr == null)
            return new BSTNode(item);
        if(item.compareTo(curr.data) < 0)
            curr.left = insert(item, curr.left);
        else
            curr.right = insert(item, curr.right);
        return curr;
    }

    public void delete(T item){
        root = delete(item , root);
    }

    private BSTNode<T> delete(T item, BSTNode<T> curr){
        //not found
        if(curr == null)
            return null;
        if(item.compareTo(curr.data) < 0)
            curr.left = delete(item, curr.left);
        else if(item.compareTo(curr.data) > 0)
            curr.right = delete(item, curr.right);
        else{
            //found it, now delete
            //check if a node is a leaf node
            if(curr.left == null && curr.right == null)
                return null;
            else if(curr.left != null && curr.right == null)
                return curr.left;
            else if(curr.left == null && curr.right != null)
                return curr.right;
            else{
                T successor = findMin(curr.right);
                curr.data = successor;

                curr.right = delete(successor,curr.right);
            }
        }
        return curr;
    }

    public T findMin(BSTNode<T> n){
        T min = n.data;
        while(n.left != null){
            min = n.left.data;
            n = n.left;
        }
        return min;
    }

    public void inorder(){
        inorder(root);
    }

    private void inorder(BSTNode<T> curr){
        if(curr != null){
            inorder(curr.left);
            System.out.print(curr.data + "\n");
            inorder(curr.right);
        }
    }

}
