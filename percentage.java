import java.util.Scanner;
public class percentage{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter physics Mark: ");
        int physics = scan.nextInt();

        System.out.println("Enter english Mark: ");
        int english = scan.nextInt();

        System.out.println("Enter math Mark: ");
        int math = scan.nextInt();

        System.out.println("Enter chemistry Mark: ");
        int chemistry = scan.nextInt();

        System.out.println("Enter biology Mark: ");
        int biology = scan.nextInt();

        System.out.println("Enter computer science");
        int computer_science = scan.nextInt();

    float per = ((physics + chemistry + math + biology +computer_science + english)/ 500)*100;
//    float percentage = (per * 100);
    
System.out.println("percentage is : ");
System.out.println(per);
    }
}