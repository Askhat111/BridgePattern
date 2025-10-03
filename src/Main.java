public class Main {
    public static void main(String[] args) {
        Animal cat = new Cat(new Movement(), new Sound());
        cat.manufacture();
        System.out.println();
        Animal dog = new Dog(new Movement(), new Sound());
        dog.manufacture();
    }
}