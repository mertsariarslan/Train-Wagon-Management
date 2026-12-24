package train;

public class TrainMain {
    public static void main(String[] args) {
        Train train = new Train();
        train.addWagon(new Wagon("Ankara", 20.0));
        train.addWagon(new Wagon("Konya", 18.0));
        train.addWagon(new Wagon("Izmir", 25.0));
        train.addWagon(new Wagon("Bursa", 22.0));

        System.out.println("Train wagons:");
        train.print();
        System.out.println("Find Izmir: " + train.findWagon(new Wagon("Izmir", 25.0)));
        System.out.println("Find Samsun: " + train.findWagon(new Wagon("Samsun", 30.0)));

        train.removeWagon(new Wagon("Ankara", 20.0));
        train.removeWagon(new Wagon("Bursa", 22.0));
        System.out.println("Wagon count after removals: " + train.getWagonCount());

        train.addWagon(new Wagon("Adana", 15.0));
        train.addWagon(new Wagon("Antalya", 35.0));
        train.reverseTrain();
        System.out.println("Reversed train:");
        train.print();
        System.out.println("Remove missing wagon: " + train.removeWagon(new Wagon("Samsun", 30.0)));

        Train copy = train.clone();
        System.out.println("Train and copy have different references: " + (train != copy));
        System.out.println("Train and copy are equal: " + train.equals(copy));
        copy.removeWagon(new Wagon("Izmir", 25.0));
        copy.reverseTrain();
        System.out.println("Original train:");
        train.print();
        System.out.println("Copied train:");
        copy.print();
        System.out.println("Train and copy are equal: " + train.equals(copy));

        Wagon wagon = new Wagon("Izmir", 25.0);
        Wagon sameWagon = new Wagon("Izmir", 25.0);
        System.out.println("Equal wagons: " + wagon.equals(sameWagon));
        System.out.println("Different destination: " + wagon.equals(new Wagon("Ankara", 25.0)));
        System.out.println("Different weight: " + wagon.equals(new Wagon("Izmir", 20.0)));
        System.out.println("Wagon equals null: " + wagon.equals(null));
        System.out.println("Wagon equals text: " + wagon.equals("Izmir"));
        Wagon wagonCopy = wagon.clone();
        System.out.println("Wagon clone has different reference: " + (wagon != wagonCopy));
        System.out.println("Wagon clone has same data: " + wagon.equals(wagonCopy));

        Train emptyTrain = new Train();
        Train emptyCopy = emptyTrain.clone();
        System.out.println("Empty train clone is equal: " + emptyTrain.equals(emptyCopy));
        System.out.println("Empty train clone has different reference: " + (emptyTrain != emptyCopy));
        System.out.println("Remove from empty train: "
                + emptyTrain.removeWagon(new Wagon("Ankara", 20.0)));

        Train singleTrain = new Train();
        singleTrain.addWagon(new Wagon("Ankara", 20.0));
        Train singleCopy = singleTrain.clone();
        System.out.println("Single-wagon train clone is equal: " + singleTrain.equals(singleCopy));
        System.out.println("Remove from single-wagon train: "
                + singleTrain.removeWagon(new Wagon("Ankara", 20.0)));

        Train duplicateTrain = new Train();
        duplicateTrain.addWagon(new Wagon("Bursa", 22.0));
        duplicateTrain.addWagon(new Wagon("Bursa", 22.0));
        duplicateTrain.removeWagon(new Wagon("Bursa", 22.0));
        System.out.println("Duplicate wagon count after one removal: "
                + duplicateTrain.getWagonCount());
        System.out.println("Matching wagon remains: "
                + duplicateTrain.findWagon(new Wagon("Bursa", 22.0)));

        Train differentOrder = new Train();
        differentOrder.addWagon(new Wagon("Konya", 18.0));
        differentOrder.addWagon(new Wagon("Izmir", 25.0));
        differentOrder.addWagon(new Wagon("Adana", 15.0));
        differentOrder.addWagon(new Wagon("Antalya", 35.0));
        System.out.println("Trains with different order are equal: "
                + train.equals(differentOrder));
        System.out.println("Train equals null: " + train.equals(null));
        System.out.println("Train equals text: " + train.equals("train"));
    }
}

