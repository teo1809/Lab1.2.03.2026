import logica.Animal;
import logica.Pisica;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        System.out.println();
    Animal animal=new Pisica();
    animal.mananca();

    animal.alearga();

    System.out.println();
    for(ZileleSaptamanii zi: ZileleSaptamanii.values()){
        System.out.println(zi);
        //SAU zi.name();
    }
    }
}