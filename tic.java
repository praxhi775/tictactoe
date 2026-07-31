import java.util.Scanner;
public class tic {
    static Scanner sc=new Scanner(System.in);
    static char[][] board=new char[3][3];
    static String Player1,Player2;
    static int Score1=0,Score2=0;
    static Boolean end=false;
    public static void main(String args[]){
     while(!end){
        System.out.println("    TIC-TAC-TOE     ");
        System.out.println("1. Start Game");
        System.out.println("2. Reset Game");
        System.out.println("3. Exit Game");
        System.out.println("** Press 0 to exit in the middle of the game.\n** Press -1 to restart in the middle of the game.");
        System.out.println("Enter your choice:");
        int choice=sc.nextInt();
        sc.nextLine();
        switch(choice){
            case 1:
                startGame();
                break;
            case 2:
                Score1=0;
                Score2=0;
                System.out.println("Scores have been reset");
                break;
            case 3:
                System.out.println("Thanks for playing");
                end=true;
                break;
            default:
                System.out.println("Invalid Input");    
        }
     }
        

        
    }
    static void startGame(){
        System.out.println("Enter name of Player1:");
        Player1=sc.nextLine();
        System.out.println("Enter name of Player2:");
        Player2=sc.nextLine();
        Boolean playagain=true;
        while(playagain){
            resetboard();
            char current='X';
            while(true){
                displayBoard();
                String currentplayer=(current=='X')?Player1:Player2;
                System.out.println(currentplayer+"'s turn: "+current);
                System.out.println("Enter row:");
               
                
                int row=sc.nextInt();
                 if(row==0){
                    System.out.println("Thanks for playing");
                    break;
                }
                if(row==-1){
                    resetboard();
                    currentplayer=Player1;
                    current='X';
                    
                }
                System.out.println("Enter column:");
                int col=sc.nextInt();
                if(col==0){
                    System.out.println("Thanks for playing");
                     break;
                }
                if(col==-1){
                    resetboard();
                    currentplayer=Player1;
                    current='X';
                    
                }
                
                

                
                if(row<1||row>3||col<1||col>3){
                    System.out.println("Invalid position");
                    continue;
                }
                if(board[row-1][col-1]!=' '){
                    System.out.println("Cell already occupied!");
                    continue;
                }
                board[row-1][col-1]=current;
                if(checkwinner(current)){
                    displayBoard();
                    System.out.println(currentplayer+" Wins!");
                    if(current=='X')
                        Score1++;
                    else
                        Score2++;
                    break;
                }
                if(checkDraw()){
                    displayBoard();
                    System.out.println("Match Draw");
                    break;
                }
                current=(current=='X')?'O':'X';
            }
        System.out.println("ScoreBoard:\n");
        System.out.println(Player1+":"+Score1);
        System.out.println(Player2+":"+Score2);
        System.out.println("\n1.Play Again");
        System.out.println("\n2.Main menu");
        System.out.println("Enter choice:");
        int ch=sc.nextInt();
        if(ch!=1){
            playagain=false;
        }

        }
        
    }
    static void resetboard(){
         for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                board[i][j]=' ';
            }
         }   
        }

    static void displayBoard(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]==' '){
                   System.out.print('_'); 
                }
                else
                System.out.print(board[i][j]);
                System.out.print("\t");
            }
            System.out.println();
         } 
    }
    static boolean checkwinner(char c){
        for(int i=0;i<3;i++){
            if(board[i][0]==c&&board[i][1]==c&&board[i][2]==c){
                return true;
            }
        }
        for(int i=0;i<3;i++){
            if(board[0][i]==c&&board[1][i]==c&&board[2][i]==c){
                return true;
            }
        }
        if(board[0][0]==c&&board[1][1]==c&&board[2][2]==c){
            return true;
        }
        if(board[0][2]==c&&board[1][1]==c&&board[2][0]==c){
            return true;
        }
        return false;

    }
    static Boolean checkDraw(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]==' ')
                    return false;
            }
        }
        return true;
    }
}
