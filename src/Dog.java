public class Dog extends Animal {
    public Dog(Creation creation1,Creation creation2){
        super(creation1,creation2);
    }

    @Override
    public void manufacture(){
        System.out.print("Dog ");
        creation1.does();
        creation2.does();
    }
}
