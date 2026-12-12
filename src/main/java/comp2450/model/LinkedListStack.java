/**
 * LinkedListStack. For ensuring each object has a path to the player.
 */

package comp2450.model;
import com.google.common.base.Preconditions;

public class LinkedListStack implements Stack {
    Node root;
    public void push(Node node) {
        checkLinkedListStack();
    }
    public Node pop() {
        checkLinkedListStack();
        return null;
    }
    public Node peek() {
        return null;
    }
    public int size() {
        return 0;
    }
    public boolean isEmpty() {
        return false;
    }
    private void checkLinkedListStack() {
        Preconditions.checkNotNull(root, "Root node can't be null.");
    }
}
