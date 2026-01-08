package week10;


/**
 * Write a description of class deliveryPartner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class deliveryPartner
{
    private int Id;
    private String name;
    private double pay;
    
    public deliveryPartner(int Id,String name, double pay){
        this.Id=Id;
        this.name=name;
        this.pay=pay;
    }
    public int getId()
    {
        return this.Id;
    }
    public void setId(int Id){
        this.Id=Id;
    }
    public String getName()
    {
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }
    public double getPay()
    {
        return this.pay;
    }
    public void setPay(double pay){
        this.pay=pay;
    }
    
    public double calcPayment(){
    return 10000;
    }
    @Override
    public String toString ()
    {
        return "person id :" + getId() + ", person Name: " + getName() + "the payment is :" + getPay();
    }
}