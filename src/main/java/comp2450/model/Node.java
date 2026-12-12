/**
 * Node for linked list.
 */

package comp2450.model;

import com.google.common.base.Preconditions;

public class Node {
    Coordinate coordinate;
    Node nextNode;

    Node(Coordinate coordinate, Node nextNode) {
        this.coordinate = coordinate;
        this.nextNode = nextNode;
        checkNode();
    }

    private void checkNode() {
        Preconditions.checkNotNull(coordinate, "Coordinate can't be null.");
    }
}
