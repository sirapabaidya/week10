package week10;


/**
 * Write a description of class bankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bankApp
{
    public static void main(String[] args){
        saving sa = new saving(1,1000,"sujina");
        current cr = new current(2,2000, "suraj");
        
        
        System.out.println(sa);
        System.out.println(cr);
    }
}