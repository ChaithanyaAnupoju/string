import java.util.Scanner;
public class palim {
public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.print("Enter a string: ");
String input = sc.nextLine();
input = input.toLowerCase();
boolean isPalindrome = true;
int len = input.length();
for (int i = 0; i < len / 2; i++) {
if (input.charAt(i) != input.charAt(len - 1 - i)) {
isPalindrome = false;
break;}
}
if (isPalindrome) {
System.out.println("The string is a palindrome.");
} else {
System.out.println("The string is NOT a palindrome.");
}
}
}
