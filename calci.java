import java.util.Scanner;
class calci{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first element:");
        double a=sc.nextDouble();
        System.out.println("Enter the first element:");
        double b=sc.nextDouble();
        System.out.println("Enter operation");
        System.out.println("Enter for addition");
        System.out.println("Enter for subtraction");
        System.out.println("Enter for multiplication");
        System.out.println("Enter for division");
        String opt=sc.nextLine();
        opt=sc.nextLine();
        switch (opt) {
            case "addition":
                System.out.println(a+b);
                break;
            case "subtraction":
                System.out.println(a-b);
                break;
            case "multiplication":
                System.out.println(a*b);
                break;
            case "division":
                if(b==0){
                System.out.println("cant devide by zero");
                }else{
                    System.out.println(a/b);
                }
                break;
        }sc.close();
    }
}