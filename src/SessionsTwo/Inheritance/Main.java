package SessionsTwo.Inheritance;

public class Main {
    static void main(String[] args) {

        FixedEmployee Abdelrahman = new FixedEmployee("Abdo",77);
        Abdelrahman.id = 77 ;
        Abdelrahman.name = "Abdo" ;
        Abdelrahman.printEmployeeInfo();

        HourlyEmployee Frehee = new HourlyEmployee();
        Frehee.id = 88 ;
        Frehee.name = "Fre7y" ;
        Frehee.printEmployeeInfo();

    }



}
