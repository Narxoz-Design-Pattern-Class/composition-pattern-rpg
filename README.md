# Composite Design Pattern - RPG Inventory Example

This example implements a classic **Composite** structure for an RPG inventory:

- `SingleItem` is a leaf (sword, potion, etc.).
- `Container` is a composite (backpack, chest, etc.).
- A `Container` can hold both single items and other containers.

## Compile

```bash
cd /home/baubek/Desktop/SDP-Narxoz-OOP/Demo
javac src/*.java
```

## Run

```bash
cd /home/baubek/Desktop/SDP-Narxoz-OOP/Demo
java -cp src Main
```
