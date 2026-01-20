import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = scanner.next();
        System.out.println("Enter your surname");
        String surname = scanner.next();
        System.out.println("Hello " + name + " " + surname + "!");

    }
}




// Zaznacz interesujące linijki wciśnij ctrl i /    -    zmienia w komentarz
// CTRL+ALT+L  porządkuje