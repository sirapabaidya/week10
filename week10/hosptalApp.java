package week10;


/**
 * Write a description of class hosptalApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class hosptalApp
{
    public static void main(String[] args){
        doctor d=new doctor(1,"sita","skin",1000);
        nurse n= new nurse (3,"sarita","morning",1000);
        System.out.println(d);
        System.out.println(n);
        
    }
}