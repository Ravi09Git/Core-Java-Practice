package RecursionPractice;

import java.util.Scanner;

public class ReverseStringRecursive {
    static void rev(String str ,int index){
    if(index < 0){ // base case
      
      return ;
    }
    
    System.out.print(str.charAt(index));
    rev(str,index-1); // recursive call
  }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
      System.out.println("Enter String: ");
      String str = scn.nextLine();
      int len = str.length();
      rev(str,len-1);
    }
}
