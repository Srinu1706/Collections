package Assignments;

public class Palindrome {
    public static void main(String[] args) {
        String name="madam";
        String reverse=" ";
        for(int i=name.length();i>=0;i--){
            reverse+=name.charAt(i);
        }
    }
}
