package SessionsThree.Polymorphism;

public class FixedEmployee extends Person implements Sampleinterface,TestInterface{

   private double salary;

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public FixedEmployee ()
    {

    }

    public FixedEmployee(String name, int id) {
        super(name, id);
    }


    @Override
    public void calculateSalary ()
    {
        System.out.println("net Salary: "+ salary);
    }

    @Override
    public void print() {

    }
}
