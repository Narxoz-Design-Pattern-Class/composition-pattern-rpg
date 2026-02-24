// Leaf: atomic object with no children.
public class SingleItem implements InventoryComponent {
    private final String name;
    private final double weight;

    public SingleItem(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public void printStructure(String indent) {
        System.out.printf("%s- %s (%.2f kg)%n", indent, name, weight);
    }
}
