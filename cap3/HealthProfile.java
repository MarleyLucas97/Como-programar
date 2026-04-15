package cap3;

public class HealthProfile {
    
    private String name;
    private String lastName;
    private String sex;
    private int month;
    private int day;
    private int year;
    private double height;
    private double weight;

    public HealthProfile(String name, String lastName, String sex, int month, int day, int year, double height, double weight){
        this.name = name;
        this.lastName = lastName;
        this.sex = sex;
        this.month = month;
        this.day = day;
        this.year = year;
        this.height = height;
        this.weight = weight;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getSex(){
        return sex;
    }

    public void setSex(String sex){
        this.sex = sex;
    }

    public int getMonth(){
        return month;
    }

    public void setMonth(int month){
        this.month = month;
    }

    public int getDay(){
        return day;
    }

    public void setDay(int day){
        this.day = day;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        this.year = year;
    }

    public double getHeight(){
        return height;
    }

    public void setHeight(double height){
        this.height = height;
    }

    public double getWeight(){
        return weight;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }

    public int ageMethod(){
        //curdate 04/14/2026
        int calculus = (year-2026)*(-1);

        if(month>4){
            return calculus-1;
        }else{
            return calculus;
        }
    }

    public int maxHeartRatesMethod(){
        return 220-ageMethod();
    }

    public double idealHeartRates1(){
        return maxHeartRatesMethod()*0.5;
    }

    public double idealHeartRates2(){
        return maxHeartRatesMethod()*0.85;
    }

    public double methodIMC(){
        return weight/(height*height);
    }
}
