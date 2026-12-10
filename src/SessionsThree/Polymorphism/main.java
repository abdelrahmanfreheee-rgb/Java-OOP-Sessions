package SessionsThree.Polymorphism;

public class main {
    static void main(String[] args) {

        //Overloading >> The same name , diff signature (#params , type )
        add(2,3);
        add(1,2,3);


        //Person person = new Person();
        //Sampleinterface sampleinterface = new Sampleinterface();

        FixedEmployee fixedEmployee = new FixedEmployee();
        fixedEmployee.setSalary(5000);
        fixedEmployee.calculateSalary();


        HourlyEmployee hourlyEmployee = new HourlyEmployee();
        hourlyEmployee.setHours(50);
        hourlyEmployee.setHourlyRate(10);
        hourlyEmployee.calculateSalary();




    }


    public static void add (int number1 , int number2)
    {

    }
    public static void add (int number1 , int number2 ,int number3 )
    {

    }




}
