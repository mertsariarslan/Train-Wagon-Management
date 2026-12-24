package train;

public class Train implements Cloneable {
    private DoublyLinkedList<Wagon> wagons;

    public Train() {
        wagons = new DoublyLinkedList<>();
    }

    public void addWagon(Wagon wagon) {
        wagons.addLast(wagon);
    }

    public boolean findWagon(Wagon wagon) {
        return wagons.search(wagon);
    }

    public boolean removeWagon(Wagon wagon) {
        return wagons.recursiveRemove(wagon);
    }

    public void reverseTrain() {
        wagons.recursiveReverse();
    }

    public void print() {
        wagons.print();
    }

    public int getWagonCount() {
        return wagons.size();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Train other)) {
            return false;
        }
        return wagons.equals(other.wagons);
    }

    @Override
    public int hashCode() {
        return wagons.hashCode();
    }

    @Override
    public Train clone() {
        Train copy = new Train();
        copy.wagons = wagons.clone();
        return copy;
    }
}

