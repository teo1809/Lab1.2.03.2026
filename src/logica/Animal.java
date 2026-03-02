package logica;

public class Animal implements Alergator {
    public void mananca (){
        System.out.println("Logica.Animal");
    }

    @Override
    public void alearga() {
        System.out.println("Alearga");
    }
}
