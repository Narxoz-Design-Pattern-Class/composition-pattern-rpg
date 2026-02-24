public class Main {
    public static void main(String[] args) {
        // Client code uses one interface for both simple and composite objects.
        // Single items (Leaf)
        InventoryComponent sword = new SingleItem("Sword", 3.2);
        InventoryComponent potion = new SingleItem("Potion", 0.5);
        InventoryComponent coinBag = new SingleItem("Coin Bag", 1.3);
        InventoryComponent torch = new SingleItem("Torch", 0.9);

        // Containers (Composite)
        Container backpack = new Container("Backpack");
        Container smallPouch = new Container("Small Pouch");
        Container woodenChest = new Container("Wooden Chest");

        // Nested structure: containers can include more containers
        smallPouch.add(potion);
        smallPouch.add(coinBag);

        woodenChest.add(torch);

        backpack.add(sword);
        backpack.add(smallPouch);
        backpack.add(woodenChest);

        System.out.println("Inventory Structure:");
        backpack.printStructure("");

        System.out.printf("%nFinal total weight in %s: %.2f kg%n",
                backpack.getName(), backpack.getWeight());
    }
}
