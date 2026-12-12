package comp2450.model;

public interface Stack {
    public void push(Node node);
    public Node pop();
    public Node peek();
    public int size();
    public boolean isEmpty();
}
