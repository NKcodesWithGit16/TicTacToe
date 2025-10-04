public class gameOverDetector {
    private tictactoe tct;
    public gameOverDetector(tictactoe tct){
        this.tct=tct;
    }
    public  boolean mtIsFull(){
        for(int i=0;i<tct.getMt().length;i++){
            for(int j=0;j<tct.getMt()[0].length;j++){
                if(tct.getMt()[i][j]==' '){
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
    public  boolean isDraw(){
        return (winnerExist(tct.getMt())==' ')&&mtIsFull();
    }
    public  boolean isGameOver(){
        return isDraw()||(winnerExist(tct.getMt())!=' ');
    }
    public  void gameOver(){
        if(isGameOver()&&!isDraw()){
            System.out.println("We have got winner,It is:"+winnerExist(tct.getMt()));
        }
        if(isGameOver()&&isDraw()){
            System.out.println("It is draw!!!");
        }
    }
}
