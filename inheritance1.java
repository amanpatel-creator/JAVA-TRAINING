class Car{
    String color;
    String model;
    String brand;
    int mileage;
    int no_of_gears;

    Car(String color,String model,String brand, int mileage,int no_of_gears){
        this.color=color;
       this.model=model;
        this.brand=brand;
        this.mileage=mileage;
        this.no_of_gears=no_of_gears;
    }

    void applyBrake(){
        System.out.println("Breaking");
    }
    void applySpeed(){
        System.out.println("Speed");
    }
    void shiftGear(){
        System.out.println("speed......");
    }
}
class Verna extends Car{
    
    int seatercapacity;
    Verna(String color,String model,String brand, int mileage,int no_of_gears,int seatercapacity){
        
        super(color,model,brand,mileage,no_of_gears);
        this.seatercapacity=seatercapacity;
    }
    void airbags(){
        System.out.println("Airbags.....");
    }
} 

public class inheritance1 {
    public static void main(String[] args) {
        Verna v=new Verna("Black","Second Top","Hyundai",15,6,5);
        v.applyBrake();
        v.applySpeed();
        v.shiftGear();
        System.out.println(v.model);
        
    }
}
