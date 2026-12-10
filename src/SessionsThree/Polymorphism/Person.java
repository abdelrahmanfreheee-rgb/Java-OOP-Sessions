package SessionsThree.Polymorphism;

public abstract class Person {

   protected int id ;

   protected String name ;

    public Person ()
    {

        System.out.println(" Default Parent Class ");

    }

    public Person(String name, int id) {
        this.id = id;
        this.name = name;

    }


    // Overriding >> The same name , The same signature

    public abstract void calculateSalary (); // Abstract


    public void printEmployeeInfo()

    {

        System.out.println(id + "  " + name );

    }



}
