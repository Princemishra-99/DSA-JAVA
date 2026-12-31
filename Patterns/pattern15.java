import java.util.*;
public class pattern15{
public static void main(String [] args){
    Scanner scn = new Scanner(System.in);
    int n = scn.nextInt();
    
    int space = n/2;
    int digit = 1;
    int var = 1;
    for ( int i = 1; i<=n; i++){
        for(int j = 1; j<=space; j++){
            System.out.print("\t");
        }
        int cvar = var;
        for ( int j = 1; j<=digit; j++){
            System.out.print( cvar +"\t");
            if( j <=digit/2){
                cvar++;
            }else{
                cvar--;
            }
        }
       if(i <=n/2){
        space --;
        digit+=2;
        var++;
       }
       else{
        space++;
        digit-=2;
        var--;
       }
       System.out.println();
    }


  }
}