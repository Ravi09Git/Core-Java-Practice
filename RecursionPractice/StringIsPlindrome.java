package RecursionPractice;

import java.util.*;

public class StringIsPlindrome {
  static void isPalindrome(String str ,int left ,int right){
    if(left >= right){
      System.out.println("Palindrome");
      return ; // base case
    }
    if(str.charAt(left) != str.charAt(right)){
      System.out.println("Not Palindrome");
      return ;
    }
    
    isPalindrome(str,left+1,right-1); // recursive call
  }
    public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
      System.out.println("Enter String: ");
      String str = scn.nextLine();
      int len = str.length();
      isPalindrome(str,0,len-1);
    }
}
