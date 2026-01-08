package week10;


/**
 * Write a description of class doctor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class doctor extends person
{
    private String specialization;
    private double fee;
    
    public doctor(int id, String name, String specialization, double fee){
        super(id,name);
        this.specialization=specialization;
        this.fee=fee;
    }
    
    @Override
    public double calcSalary()
    {
        double baseFee=super.calcSalary();
        double normalPayment=baseFee+(this.fee*30);
        return normalPayment;
    }
    
    //method overleading
    
    public double calcSalary(int emergencyCase){
        double normalPay=this.calcSalary();
        double perEmergencyCharge=1000;
        double emergencyBonus=emergencyCase*perEmergencyCharge;
        return normalPay+emergencyBonus;
    }
}