package cap3;

public class Invoice {

    private String number;

    private String description;

    private int amount;

    private double price;

    public Invoice(String number, String description, int amount, double price){
        this.number = number;
        this.description = description;
        this.amount = amount;
        this.price = price;
    }
    
    public String getNumber(){
        return number;
    }

    public void setNumber(String number){
        this.number = number;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public int getAmount(){
        return amount;
    }

    public void setAmount(int amount){
            if(amount<0){
                amount = 0;
            }
        this.amount = amount;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
            if (price<0) {
                price = 0.0;
            }
        this.price = price;
    }

    public double getInvoiceAmount(){
        return amount * price;
    }
}
