package SessionsOne;

// Class  > public - none
// Attributes / Methods >

import javax.management.modelmbean.ModelMBean;

public class Cars {

     // Attributes / Data



    static int counter = 0 ; //non static >> counter++;

     public int speed;

     String color;

     String model;

     boolean isManual;


     // Methods   / Opertations
     // Constructor > public - NO return - The same name

     public Cars()
     {
         System.out.println("Empty opject created  ");
         counter++;
     }

     public Cars(String model, int speed, String color, boolean isManual)
     {
        this.model = model;
        this.speed = speed;
        this.color = color;
        this.isManual= isManual;
        counter++;

     }
    public Cars(String model, String color)
    {
        this.model = model;
        this.color = color;
        counter++;


    }
    public void printInfo()
    {
        System.out.println("Model: " +model +", " + "Speed: " +speed + ", " +
                "Color: " +color + ", " +"Is Manual: " +isManual );

        // System.out.println("Number of objects: "+ counter );


    }

    public static void printNumberOfObjects()

    {
        System.out.println("Number of objects: "+ counter);

    }












}
