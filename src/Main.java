import logica.Animal;
import logica.Pisica;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        System.out.println();
  //  Animal animal=new Pisica();
   // animal.mananca();

  //  animal.alearga();

    System.out.println();
    for(ZileleSaptamanii zi: ZileleSaptamanii.values()){
        System.out.println(zi);
        //SAU zi.name();
    }

        List<Animal> lista = new ArrayList<Animal>();
                                    //sau linkedList
    Animal animal=new Animal("Lliliac");
        lista.add(animal);

        for(Animal animale: lista) {
            System.out.println(animale);
        }

        //set = nu permite elemente duplicate
        Set<Animal> listaAnimale = new HashSet<>();


        listaAnimale.add(new Animal("Elefant"));
        listaAnimale.add(new Animal("Tigru"));
        listaAnimale.add(new Animal("Maimuta"));


        System.out.println(listaAnimale);
    }
}