package logica;

import java.util.Objects;

public class Animal implements Alergator {
    String nume="Coco";

    public Animal(String nume) {
        this.nume=nume;
    }

    public void mananca (){
        System.out.println("Logica.Animal");
    }

    @Override
    public void alearga() {
        System.out.println("Alearga");
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nume='" + nume + '\'' +
                '}';
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return Objects.equals(nume, animal.nume);
    }


    @Override
    public int hashCode() {
        return Objects.hash(nume);
    }
}
