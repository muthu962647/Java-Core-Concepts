package com.example.muthu.quiz_app.Excercices;


enum Status{
    RUNNING, FAILED, PENDING, SUCCESS
}

enum Laptops{ // enum is a class and all the values inside it is an object
    Macbook(10000), DELL(5000), THINKPAD(35000);

    private int price;

    Laptops(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

public class Enum {

    public static void compareStatus(Status s){
        switch (s){
            case Status.RUNNING:
                System.out.println("Running Sucessfully");
                break;
            case Status.FAILED:
                System.out.println("Failed Process ");
                break;
            case Status.PENDING:
                System.out.println("The process is in Pending Status");
                break;
            default:
                System.out.println("Processing");
        }
    }

    public static void main(String[] args) {
        System.out.println(Status.RUNNING.name());

        compareStatus(Status.SUCCESS);
        for(Status s: Status.values()){// values() return array of Status
            System.out.println(s);
        }

        Laptops lap = Laptops.DELL;
        System.out.println(lap.getPrice());
    }

}
