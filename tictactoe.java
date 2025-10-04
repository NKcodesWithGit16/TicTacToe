import java.util.Scanner;
public class tictactoe {
    private char[][] mt;
    private  boolean isXTurn;
    public tictactoe(boolean isXTurn){
        mt=new char[][] {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};
        this.isXTurn=isXTurn;
    }
    public  char[][] getMt() {
        return mt;
    }
    public  void setIsXTurn(boolean isXTurn) {
        this.isXTurn = isXTurn;
    }
    public  boolean getIsXTurn(){
        return isXTurn;
    }
    public  void makeImage(char[][] mt){
        for(int i=0;i<mt.length;i++){
            for(int j=0;j<mt.length;j++){
                if(j==2){
                System.out.println(mt[i][j]);
                }
                else{
                    System.out.print(mt[i][j]+"|");
                }

            }
        }
    }
    public  void updateImage(char[][] mt,boolean isXturn) {
        System.out.println(isXturn?"now it is"+" X turn":"now it is"+" O turn");
        System.out.println(isXturn?"Enter X with numbers 1,2....8,9:":"Enter O with numbers 1,2....8,9:");
        Scanner scn=new Scanner(System.in);
        int n = scn.nextInt();
        if(mt[(n-1)/3][(n-1)%3]!=' '){
            System.out.println("try another number,that num is occupied already!!!");
            return;
        }
        mt[((n-1)/3)][((n-1)%3)]=isXturn?'X':'O';
        makeImage(getMt());
        setIsXTurn(!isXturn);
    }
    public  boolean mtIsFull(char[][] mt){
        for(int i=0;i<mt.length;i++){
            for(int j=0;j<mt[0].length;j++){
                if(mt[i][j]==' '){
                    return false;
                }
            }
        }
        return true;
    }
    public  char winnerExist(char[][] mt){
       for(int i=0;i<mt.length;i++){
           if(mt[i][0]==mt[i][1]&&mt[i][1]==mt[i][2]){
               return mt[i][0];
           }
           else if(mt[0][i]==mt[1][i]&&mt[1][i]==mt[2][i]){
               return mt[0][i];
           }
       }
       if(mt[0][0]==mt[1][1]&&mt[1][1]==mt[2][2]){
           return mt[0][0];
       }
        if(mt[0][2]==mt[1][1]&&mt[1][1]==mt[2][0]){
            return mt[0][2];
        }
        return ' ';
    }
    public  boolean isDraw(char[][] mt){
       return (winnerExist(mt)==' ')&&mtIsFull(mt);
    }
    public  boolean isGameOver(char[][] mt){
        return isDraw(mt)||(winnerExist(mt)!=' ');
    }
    public  void gameOver(){
        if(isGameOver(mt)){
            System.out.println("We have got winner,It is:"+winnerExist(mt));
        }
    }
    public  void run() {
        System.out.println("Hello, this is the game called tic-tac-toe!!!\n");
        makeImage(getMt());
        while(!isGameOver(getMt())){
            updateImage(getMt(),getIsXTurn());
        }
        gameOver();
    }
    public static void main(String[] args)  {
        tictactoe game=new tictactoe(true);
        game.run();

    }
}
