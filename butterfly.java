import java.util.Scanner;
  public class butterfly{
  public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
    for(int i=1;i<=n;i++){
       
        for(int j=1;j<=i;j++){
           System.out.print("*"); }
           for(int space=1;space<=2*(n-i);space++){
           System.out.print(" ");}
           
           for(int j=1;j<=i;j++){
           System.out.print("*"); }
           
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
       
        for(int j=1;j<=i;j++){
           System.out.print("*"); }
           for(int space=1;space<=2*(n-i);space++){
           System.out.print(" ");}
           
           for(int j=1;j<=i;j++){
           System.out.print("*"); }
           
            System.out.println();
        }
        }
    }
  