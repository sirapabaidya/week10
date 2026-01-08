package week10;


/**
 * Write a description of class Course here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Course
{
    private int courseId; //1st attribute 2nd private 3rd getset
    private String courseName;
    protected double baseFee;
    
    public Course(int courseId, String courseName, double baseFee){
    this.courseId=courseId;
    this.courseName=courseName;
    this.baseFee=baseFee;
    }
    //getters setters
    
    public void setCourseId(int newId){
        this.courseId=newId;
    }
    
    public int getCourseId(){
        return this.courseId;
    }
    
    public void setCourseName(String courseName){
        this.courseName=courseName;
    }
    
    public String getCourseName(){
        return this.courseName;
    }
    
    public double calculateFee(){
    return this.baseFee;
    }
    
    public void displayCourse(){
    System.out.println("courseId " + this.courseId);
    System.out.println("course name " + this.courseName);
    }
    
    //discounted fee
    public double calculateFee(double discountAmount){
        return this.baseFee- discountAmount;
    }
}