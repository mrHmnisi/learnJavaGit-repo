import java.util.Scanner;
public class PractisingGit {

    public static void main(String[]args){

        LearnJava learnJava = new LearnJava();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
         learnJava.name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.println();
        System.out.println("===== USER DETAILS =====");
        System.out.println("Name: " + learnJava.name);
        System.out.println("Age: " + age);

        scanner.close();
        System.out.println(learnJava.name + ", practise is what makes perfect");
    }
}
