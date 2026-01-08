package week10;


/**
 * Write a description of class nurse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class nurse extends person
{
    private String shift;
    private double extra;
    
    public nurse(int id, String name, String shift, double extra){
        super(id,name);
        this.shift=shift;
        this.extra=extra;
    }
    
    @Override
    public double calcSalary()
    {
        double baseFee=super.calcSalary();
        double normalPayment=baseFee+(this.extra);
        return normalPayment;
    }  
}