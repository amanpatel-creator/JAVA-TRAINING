import java.util.Scanner;

class Travel {
    private int regno;
    private String agencyname;
    private String packagetype;
    private int price;
    private boolean flightfacility;

    public int getregno(){
        return regno;
    }
    public void setregno(int regno){
        this.regno=regno;
    }
    public String getagencyname(){
        return agencyname;
    }
    public void setagencyname(String agencyname){
        this.agencyname=agencyname;
    }
      public String packagetype(){
        return packagetype;
    }
    public void packagetype(String packagetype){
        this.packagetype=packagetype;
    }
      public int price(){
        return price;
    }
    public void price(int price){
        this.price=price;
    }
      public boolean flightfacility(){
        return flightfacility;
    }
    public void flightfacility(boolean flightfacility){
        this.flightfacility=flightfacility;
    }


    Travel(int regno,String agencyname,String packagetype,int price,boolean flightfacility){
        this.regno=regno;
        this.agencyname=agencyname;
        this.packagetype=packagetype;
        this.price=price;
        this.flightfacility=flightfacility;
    }  
}

public class travelagencies {
    static int findAgencyWithHighestPackagePrice(Travel[] arr){
        int max=0;
        for(Travel agency:arr){
            if(agency.getprice()>max){
                max=agency.getprice();
            }
        }
        return max;
    }

    static Travel agencyDetailsForGivenAndType(Travel[]arr,int regno,String packagetype){
        for(Travel agency:arr){
            if(agency.isflightfacility()&& agency.getregno()=regno&&agency.getpackagetype().equalsIgnoreCase(packagetype)){
                return agency;
            }
        }
        return null;
    }




    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Travel[] arr=new Travel[n];
        for(int i=0;i<n;i++){
            int regno= sc.nextInt();
            sc.nextLine();
            String agencyname=sc.nextLine();
            String packagetype= sc.nextLine();
            int price=sc.nextInt();
            boolean flightfacility=sc.nextBoolean();

           Travel t=new Travel(regno,agencyname,packagetype,price,flightfacility);
            arr[i]=t;
        }
        int regno=sc.nextInt();
        sc.nextLine();
        String packagetype=sc.nextLine();
        System.out.println(" ------------\nOutput\n------------");

        int highestprice=findAgencyWithHighestPackagePrice(arr);
        travelagencies agency= agencyDetailsForGivenAndType(arr, regno, packagetype);
        System.out.println(highestprice);
        if(agency!=null){
            System.out.println(agency.getagencyname()+":"+agency.getprice());
        }

    }

}
