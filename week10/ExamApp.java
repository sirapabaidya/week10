package week10;


/**
 * Write a description of class ExamApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ExamApp
{
    public static void main(String[] args){
       ScienceStudent s = new ScienceStudent(1,"ram",22);
        ManagementStudent m = new ManagementStudent(2,"hari",65);
        
        System.out.println(s);
        System.out.println(m); 
    }
}