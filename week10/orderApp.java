package week10;


/**
 * Write a description of class orderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class orderApp
{
    public static void main(String[] args){
        normalOrder nor = new normalOrder(1,"hari",1000);
        premium pre = new premium(2,"shya",3000);
        
        System.out.println(nor);
        System.out.println(pre);
    }
}