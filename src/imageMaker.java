import java.util.Scanner;

public class imageMaker {
   private tictactoe tct;
   public imageMaker(tictactoe tct){
       this.tct=tct;
   }
    public  void makeImage(){
        for(int i=0;i<this.tct.getMt().length;i++){
            for(int j=0;j<tct.getMt().length;j++){
                if(j==2){
                    System.out.println(tct.getMt()[i][j]);
                }
                else{
                    System.out.print(tct.getMt()[i][j]+"|");
                }

            }
        }
    }
    public  void updateImage() {
        System.out.println(this.tct.getIsXTurn()?"now it is"+" X turn":"now it is"+" O turn");
        System.out.println(tct.getIsXTurn()?"Enter X with numbers 1,2....8,9:":"Enter O with numbers 1,2....8,9:");
        Scanner scn=new Scanner(System.in);
        int n = scn.nextInt();
        if(tct.getMt()[(n-1)/3][(n-1)%3]!=' '){
            System.out.println("try another number,that num is occupied already!!!");
            return;
        }
        tct.getMt()[((n-1)/3)][((n-1)%3)]=tct.getIsXTurn()?'X':'O';
        makeImage();
        tct.setIsXTurn(!tct.getIsXTurn());
    }
}
