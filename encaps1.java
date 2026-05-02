class Student{
    private int rollno ;
    private String name;
    private int age;
    private String section;

    Student (int r,String name,int age ,String sec){
        this.rollno=r;
        this.name=name;
        this.age=age;
        this.section=sec;
    }
   private void study(){
        System.out.println("Dont disturb me .... I am learning loops");
    }
    private void sleep(){
        System.out.println(" sleeping....");
    }

    public int getrollno(){
        return this.rollno;
    }
    public void setrollno(int r){
        this.rollno=r;
    }

     public String getname(){
        return this.name;
    }
    public void setname(String name){
        this.name=name;
    }
     public int getage(){
        return this.age;
    }
    public void setage( int age){
        this.age=age;
    }
    
    public String getsec(){
        return this.section;
    }
    public void setsec(String sec){
        this.section=sec;
    }
    public void callstudy(){
        this.study();
    }
    public void callsleep(){
        this.sleep();
    }
}


public class encaps1 {
    public static void main(String[] args) {
        Student s=new Student(101,"Aman Patel",21,"G");
        
        
        s.callsleep();
        s.callstudy();
    }
}
