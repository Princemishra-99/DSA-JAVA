import java.util.*;
public class pattern16{
public static void main(String [] args){
    Scanner scn = new Scanner(System.in);
    int n = scn.nextInt();
    
    int space = 2 * n-3;
    int digit = 1;
    for ( int i = 1; i<=n; i++){
    int var = 1;
for (int j = 1; j<=digit; j++){
      System.out.print(var + "\t");
      var++;
}
for (int j = 1; j<=space; j++){
      System.out.print("\t");
    }
    if(i==n){
        digit--;
        var--;
    }
    for (int j = 1; j<=digit; j++){
        var--;
      System.out.print(var + "\t");
    }
    digit++;
    space-=2;
    System.out.println();
    }
}
}