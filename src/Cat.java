public class Cat extends Animal {
    public Cat(Creation creation1,Creation creation2){
        super(creation1,creation2);
    }

    @Override
    public void manufacture(){
        System.out.print("Cat ");
        creation1.does();
        creation2.does();
    }
}
