package week10;


/**
 * Write a description of class normalOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class normalOrder extends order
{
    public normalOrder(int id, String name, double amount){
        super(id,name,amount);
    }
    
    @Override
    public double calculateFinalAmount()
    {
        return super.calculateFinalAmount() + 100;
    }
    
    public double amount(double dis)
    {
        return calculateFinalAmount() + dis;
    }
}