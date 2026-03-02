package logica;

public class Pisica extends Animal {
    public Pisica(String nume) {
        super(nume);
    }

    @Override
   public void mananca(){
            //super.mananca();
            System.out.println("Caine");
    }

}
