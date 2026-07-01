import java.util.*;
class GuessGame{
  int userChoice(int n){
    if(n==1){
        return 10;
      }else if (n==2){
        return 7;
      } else if (n==3){
        return 5;
      } 
      System.out.println("Invalid input");
      return 0;
  }
  boolean guess(int i,int ch,int scNum,Scanner sc){
    
while(i<ch){
        System.out.println("Guess the Number: ");
        int num=sc.nextInt();
        if(num==scNum){
          System.out.println("YOU WIN " );
          return true;
        }else if(num<scNum){
          i++;
          System.out.println("The number is too Low"+"\nChances Remaining "+(ch-i));
        } else if(num>scNum){
          i++;
          System.out.println("The number is too High"+"\nChances Remaining "+(ch-i));
        }
        
      }
      return false;
  }
}
public class Main {
    public static void main(String[] args) {
      int secretNum=(int)(Math.random()*100)+1;
      Scanner sc=new Scanner(System.in);
      GuessGame gg=new GuessGame();
      int i=0;
     
      System.out.println("Enter level \n1)Easy(10 chances)\n2)Medium(7 chances)\n3)Hard(5 chances)");
      int n=sc.nextInt();
     int ch= gg.userChoice(n);
       boolean win=gg.guess(i,ch,secretNum,sc);
      if(!win){
        System.out.println("shutt chances over better luck next time!!!");
        System.out.println("The number is "+secretNum);
      }
    }
}