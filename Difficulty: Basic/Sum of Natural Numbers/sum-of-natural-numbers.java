import java.util.Scanner;

class GFG {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    //using recursion 
    System.out.println(sump(n));
    
    
  }
  public static int sump(int n){
      if (n == 0) {
      return 0;
    }
    
    return n + sump(n-1);
    
  }
}