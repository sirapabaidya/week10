package week10;


/**
 * Write a description of class carDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class carDelivery extends deliveryPartner
{
    public carDelivery(int Id,String name, double pay){
    super(Id, name, pay);
    }
    @Override
    public double calcPayment()
    {
        double payment=super.calcPayment() + 2000;
        return payment;
    }
    
    public double  calcPayment(double extraOrders){
    return this.calcPayment () + extraOrders* 100;
    }
}