package train;

import java.util.Objects;

public class Wagon implements Cloneable {
    private final String destination;
    private final double weight;

    public Wagon(String destination, double weight) {
        this.destination = destination;
        this.weight = weight;
    }

    public String getDestination() {
        return destination;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return destination + " (" + weight + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wagon other)) {
            return false;
        }
        return Objects.equals(destination, other.destination)
                && Double.compare(weight, other.weight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(destination, weight);
    }

    @Override
    public Wagon clone() {
        return new Wagon(destination, weight);
    }
}

