package cap3;

import java.time.Year;

public class HeartRates {
    
    private String name;
    private String lastName;
    private int month;
    private int day;
    private int year;

    public HeartRates(String name, String lastName, int month, int day, int year){
        this.name = name;
        this.lastName = lastName;
        this.month = month;
        this.day = day;
        this.year = year;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getLasName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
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

    public int ageMethod(){

        //curdate 04/14/2026
        int calculus = (year - 2026) * (-1);
        int calculus2 = (month - 12) * (-1);
        int calculus3 = (day - 31) * (-1);
        
        int cYear = calculus;
        
        if (calculus2>4) {
            cYear = calculus-1;
        }
        if (calculus3>14) {
            cYear = calculus-1;
        }else{
            cYear = calculus;    
        }

        return cYear;
    }

    public int maxHeartRatesMethod(){
        return 220-ageMethod();
    }

    public String idealHeartRatesMethod(){
        Double calculus = maxHeartRatesMethod()*0.5;
        Double calculus2 = maxHeartRatesMethod()*0.85;
        
        String showString = String.valueOf("Ideal frequency of " + calculus + " and " + calculus2);
        
        return showString;
    }
}
