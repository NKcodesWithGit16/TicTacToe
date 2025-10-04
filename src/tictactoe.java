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


    public  void run(gameOverDetector det,imageMaker im) {
        System.out.println("Hello, this is the game called tic-tac-toe!!!\n");
        im.makeImage();
        while(!det.isGameOver()){
            im.updateImage();
        }
        det.gameOver();
    }
    public static void main(String[] args)  {
        tictactoe tct=new tictactoe(true);
        gameOverDetector det=new gameOverDetector(tct);
        imageMaker im=new imageMaker(tct);
        tct.run(det,im);

    }
}
