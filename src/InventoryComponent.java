// Component: common contract for both leaves and composites.
public interface InventoryComponent {
    String getName();
    double getWeight();
    void printStructure(String indent);
}
