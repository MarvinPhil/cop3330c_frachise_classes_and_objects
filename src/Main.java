/*Marvin Philippe
*
*cop3330c
*
* 1/18/2025
*
* This program will create classes for two restaurants and create objects for each class
* to demonstrate the use of classes and objects
*
* User input is not required. Output will be the toString methods of the objects and their special methods.
* */

public class Main {
    public static void main(String[] args) {
        McD franchise1 = new McD(true, 10, 15.00);
        System.out.println(franchise1.toString()); //toString method to print attributes
        franchise1.setNumEmployees(11);

        Outback restaurant1 = new Outback(false, 20, 100);
        System.out.println(restaurant1.toString()); //toString method to print attributes
        restaurant1.setNumServers(21);

        franchise1.fries();
        System.out.println(franchise1.toString()); //toString method to print attributes


        restaurant1.order();
        System.out.println(restaurant1.toString()); //toString method to print attributes



    }
}