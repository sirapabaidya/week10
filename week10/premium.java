package week10;


/**
 * Write a description of class premiumOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class premium extends order
{
    public premium(int id, String name, double amount)
    {
        super(id,name,amount);
    }
    
    @Override
    public double calculateFinalAmount()
    {
        return super.calculateFinalAmount() + 150;
    }
    
    
}