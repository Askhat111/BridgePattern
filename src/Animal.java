public abstract class Animal {
    public Creation creation1;
    public Creation creation2;

    public Animal(Creation creation1, Creation creation2){
        this.creation1 = creation1;
        this.creation2 = creation2;
    }
    abstract void manufacture();
}
