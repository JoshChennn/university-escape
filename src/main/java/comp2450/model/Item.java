/**
 * Item. All power-ups implement this interface.
 */

package comp2450.model;

public interface Item {
    void applyItem(Player player);
    int getX();
    int getY();
}