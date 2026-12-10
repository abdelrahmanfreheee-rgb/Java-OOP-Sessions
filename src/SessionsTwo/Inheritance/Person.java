package SessionsTwo.Inheritance;

public class Person {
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

    public void printEmployeeInfo()

    {

        System.out.println(id + "  " + name );

    }



}
