package week10;


/**
 * Write a description of class student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class student
{
    private int roll;
    private String name;
    private int marks;
    
    public student(int roll,String name, int marks){
        this.roll=roll;
        this.name=name;
        this.marks=marks;
    }
    public int getroll()
    {
        return this.roll;
    }
    public void setId(int roll){
        this.roll=roll;
    }
    
    public String getname()
    {
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }
    
    public int getmarks()
    {
        return this.marks;
    }
    public void setmarks(int marks){
        this.marks=marks;
    }
    
    @Override 
    public String toString ()
    {
        return "person rollNo is :" + getroll() + ", person Name: " + getname() + "the marks is :" + getmarks();
    }
    
    public String res(){
    return "fail";
    }
}