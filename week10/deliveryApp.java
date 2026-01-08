package week10;


/**
 * Write a description of class deliveryApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class deliveryApp
{
    public static void main(String[] args){
        bikeDelivery b=new bikeDelivery (1,"hari",200);
        System.out.println(b);
        
        carDelivery c= new carDelivery (2,"manu",5000);
        System.out.println(c);
    }
}