import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Composite: stores children that can be leaves or other composites.
public class Container implements InventoryComponent {
    private final String name;
    private final List<InventoryComponent> children = new ArrayList<>();

    public Container(String name) {
        this.name = name;
    }

    public void add(InventoryComponent component) {
        children.add(component);
    }

    public void remove(InventoryComponent component) {
        children.remove(component);
    }

    public List<InventoryComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getWeight() {
        double total = 0.0;
        for (InventoryComponent child : children) {
            total += child.getWeight();
        }
        return total;
    }

    @Override
    public void printStructure(String indent) {
        System.out.printf("%s+ %s (total: %.2f kg)%n", indent, name, getWeight());
        // Recursive call lets nested containers print the whole tree.
        for (InventoryComponent child : children) {
            child.printStructure(indent + "  ");
        }
    }
}
