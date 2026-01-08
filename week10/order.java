package week10;


/**
 * Write a description of class order here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class order
{
    private int id;
    private String name;
    private double amount;
    
    public order(int id, String name, double amount){
        this.id=id;
        this.name=name;
        this.amount=amount;
    }
    
    public int getId(){
        return this.id;
    }
    
    public void setId(int id){
        this.id=id;
    }
    
    public String getname(){
        return this.name;
    }
    
    public void setId(String name){
        this.name=name;
    }
    
    public double getamount(){
        return this.amount;
    }
    
    public void setId(double amount){
        this.amount=amount;
    }
    
    public double calculateFinalAmount(){
        return 1000;
    }
    
    @Override
    public String toString(){
        return "person id :" + getId() + ", person Name: " + getname() + "the amount is: " + getamount();
    }
}