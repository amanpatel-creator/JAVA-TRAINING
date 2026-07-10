import java.util.Scanner;
class Travel {
    private int regNo;
    private String agencyName;
    private String packageType;
    private int Price;
    private boolean flightFacility;

    public int getregno(){
        return this.regNo;
    }
    public void setregno(int regNo){
        this.regNo=regNo;
    }
    public String getagencyName(){
        return this.agencyName;
    }
    public void setagencyName(String agencyName){
        this.agencyName=agencyName;
    }
      public String getpackageType(){
        return this.packageType;
    }
    public void setpackageType(String packageType){
        this.packageType=packageType;
    }
      public int getPrice(){
        return this.Price;
    }
    public void setPrice(int Price){
        this.Price=Price;
    }
      public boolean getflightFacility(){
        return this.flightFacility;
    }
    public void setflightFacility(boolean flightFacility){
        this.flightFacility=flightFacility;
    }


    Travel(int regNo,String agencyName,String packageType,int Price,boolean flightFacility){
        this.regNo=regNo;
        this.agencyName=agencyName;
        this.packageType=packageType;
        this.Price=Price;
        this.flightFacility=flightFacility;
    }  
}

public class travelagencies {
    static int findAgencyWithHighestPackagePrice(Travel[] arr){
        int max=0;
        for(Travel agency:arr){
            if(agency.getPrice()>max){
                max=agency.getPrice();
            }
        }
        return max;
    }

    static Travel agencyDetailsForGivenAndType(Travel[]arr,int regNo,String packageType){
        for(Travel agency:arr){
            if(agency.getflightFacility() && agency.getregno()==regNo && agency.getpackageType().equalsIgnoreCase(packageType)){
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
            int regNo= sc.nextInt();
            sc.nextLine();
            String agencyName=sc.nextLine();
            String packageType= sc.nextLine();
            int Price=sc.nextInt();
            boolean flightFacility=sc.nextBoolean();

           Travel t=new Travel(regNo,agencyName,packageType,Price,flightFacility);
            arr[i]=t;
        }
        int regNo=sc.nextInt();
        sc.nextLine();
        String packageType=sc.nextLine();
        System.out.println(" ------------\nOutput\n------------");

        int highestprice=findAgencyWithHighestPackagePrice(arr);
       Travel agency= agencyDetailsForGivenAndType(arr, regNo, packageType);
        System.out.println(highestprice);
        if(agency!=null){
            System.out.println(agency.getagencyName()+":"+agency.getPrice());
        }

    }

}
