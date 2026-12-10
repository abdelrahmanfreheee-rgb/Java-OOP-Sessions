package SessionsOne;

public class Main {
    static void main(String[] args) {

        Cars car1 = new Cars("Bmw" , 100 ,"red" ,true) ;

        System.out.println(car1);

        car1.printInfo();

        Cars car2 = new Cars("Kia",150,"Silver",false) ; //2



        System.out.println(car2);

        car2.printInfo();


        Cars car3 = new Cars();
        car3.printInfo();

        Cars car4 = new Cars("Honda","Blue");
        car4.printInfo();

        //screenshot () >> static
        //Screenshot S1 = Newscreenshot () ; x
        // Utilities.Screenshot ();


        Cars.printNumberOfObjects();




    }
}
