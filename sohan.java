public class HelloWorld{
    public static void main(String[]args){
        //Hello world
        System.out.print("Hello World!");
        //variable
        int age=20;
        double marks=85.5;
        char grade='A';
        boolean pass=true;
        //private Variable
        System.out.println("Age:"+age);
        System.out.println("Marks:"+marks);
        System.out.println("Grade:"+grade);
        System.out.println("Pass:"+pass);
        
        //type casting
        double num=age;//implicit casting
        int value=(int)marks;//explicit casting
        System.out.print("Implicit Casting:"+num);
        System.out.print("Explicit Casting:"+value);
    }
}