import java.util.ArrayList;
import java.util.List;

public class Client2 {

    static void printName(Animal animal)
    {
        System.out.println(animal.getName());
    }

    public static void printNames(List<? extends Animal> animals) // WildCard Inheritance
    {
        for(Animal animal:animals)
        {
            System.out.println(animal.getName());
        }
    }

    static void addAnimal(List<? super Animal> animals, String name)
    {
        animals.add(new Animal(name));
    }

    public static void main(String[] args) {

//        Animal a = new Animal("Tiger");
//        printName(a);
//
//        Animal b = new Dog("Shih Tzu");
//        printName( b);

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("Dog1"));
        dogs.add(new Dog("Dog2"));

        printNames(dogs);

        List<Creature>  creatures = new ArrayList<>();
        addAnimal(creatures, "Tiger");
        addAnimal(creatures, "Lion");

        for(Creature creature:creatures)
        {
            System.out.println(((Animal) creature).getName());
        }
    }
}
