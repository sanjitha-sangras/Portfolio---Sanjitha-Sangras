import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*; 
//import java.awt.event.*;

public class Board{
  Scanner scanner = new Scanner(System.in);
  String[][] squares;
  char [][] shownSquares;
  JLayeredPane[][] shownBoard;
  JLabel[][] bgSquares;
  JLabel[][] fgSquares;
  int mines;
  boolean firstMove;
  ArrayList<String> wrongFlags = new ArrayList<String>();
  int gameState = 0;
  char[] rowCoordToInt = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

  public Board(int length, int height, int mineNum){
    squares = new String[length][height];
    shownSquares = new char[length][height];
    shownBoard = new JLayeredPane[length][height];
    bgSquares = new JLabel[length][height];
    fgSquares = new JLabel[length][height];
    mines = mineNum;
    firstMove = true;
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        squares[i][j] = "";
        shownSquares[i][j] = ' ';
        shownBoard[i][j] = new JLayeredPane();
        shownBoard[i][j].setPreferredSize(new Dimension(30,30));
        if((i+j)%2 == 0){
          bgSquares[i][j] = new JLabel(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/dark_default.png"));
        }
        else{
          bgSquares[i][j] = new JLabel(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/light_default.png"));
        }
        fgSquares[i][j] = new JLabel(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/blank.png"));
        bgSquares[i][j].setBounds(0, 0, 30, 30);
        fgSquares[i][j].setBounds(0, 0, 30, 30);
        shownBoard[i][j].add(bgSquares[i][j], Integer.valueOf(0));
        shownBoard[i][j].add(fgSquares[i][j], Integer.valueOf(1));
      }
    }
  }

  public void setHover(int i, int j){
    bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/hover.png"));
  }

  public void setUnhover(int i, int j){
    if((i + j) % 2 == 0)
    bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/dark_default.png"));
    else
      bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/light_default.png"));
  }

  public void printFullBoard(){
    System.out.print("   ");
    for(int i = 0; i < squares[0].length; i++){
      System.out.print(" " + rowCoordToInt[i] + " ");
    }
    System.out.println("");
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(j == 0){
          if(i < 9)
          System.out.print((i + 1) + "  ");
          else
            System.out.print((i + 1) + " ");
        }
        if(squares[i][j].isBlank()){
          System.out.print("[ ]");;
        }
        else{
          System.out.print("[" + squares[i][j] + "]");
        }
      }
      System.out.println("");
    }
  } //Prints the entire board after uncovering. No flags included.

  public void printShownSquares(){
    System.out.print("   ");
    for(int i = 0; i < squares[0].length; i++){
      System.out.print(" " + rowCoordToInt[i] + " ");
    }
    System.out.println("");
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(j == 0){
          if(i < 9)
          System.out.print((i + 1) + "  ");
          else
            System.out.print((i + 1) + " ");
        }
        if(shownSquares[i][j] == ' '){
          System.out.print("███");;
        }
        else{
          System.out.print("[" + shownSquares[i][j] + "]");
        }
      }
      System.out.println("");
    }
  } //Prints which squares are revealed, flagged, and covered. No info about mines or blank squares.

  public void printShownBoard(){
    System.out.print("   ");
    for(int i = 0; i < squares[0].length; i++){
      System.out.print(" " + rowCoordToInt[i] + " ");
    }
    System.out.println("");
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(j == 0){
          if(i < 9)
          System.out.print((i + 1) + "  ");
          else
            System.out.print((i + 1) + " ");
        }
        if(shownSquares[i][j] == 'R'){
        if(squares[i][j].isBlank()){
          System.out.print("[ ]");
        }
        else{
          System.out.print("[" + squares[i][j] + "]");
        }
        }
        else if(shownSquares[i][j] == 'F')
            System.out.print("[F]");
        else{
          System.out.print("███");
        }
      }
      System.out.println("");
    }
  } //Prints all covered, revealed, and flagged squares.

  public void createBoard(int excludeX, int excludeY){    
    for(int i = 0; i < mines; i++){
      int mineX = (int)(Math.random() * squares.length);
      int mineY = (int)(Math.random() * squares[0].length);
      while((Math.abs(mineX - excludeX) <= 1 && Math.abs(mineY - excludeY) <= 1) || !(squares[mineX][mineY].isBlank())){
        mineX = (int)(Math.random() * squares.length);
        mineY = (int)(Math.random() * squares[0].length);
      }
      squares[mineX][mineY] = "M";
    }
     for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        int minesAround = 0;
        if(squares[i][j].isBlank()){
          for(int k = i - 1; k <= i + 1; k++){
            for(int n = j - 1; n <= j + 1; n++){
              if(k >= 0 && k < squares.length
                  && n >= 0 && n < squares[k].length
                  && squares[k][n].equals("M")){
                minesAround++;
              }
            }
          }
        }
        if(minesAround != 0){
        squares[i][j] = Integer.toString(minesAround);
        }
      }
    }
  } //Creates a board. Does not update it; the other methods do so automatically. Board is to be made upon first move, but this is already done in the makeMove method.

  public int[] coords(String location){
    char row = Character.toLowerCase(location.charAt(0));
    int column;
    try{
      column = Integer.parseInt(location.substring(1));
    }
    catch(NumberFormatException e){
      return null;
    }
    int rowCoord = -1;
    for(int i = 0; i < squares[0].length; i++){
      if(row == rowCoordToInt[i]){
        rowCoord = i;
      }
    }
    if(rowCoord == -1 || column < 1 || column > squares.length){
      return null;
    }
    else{
      int[] coordinates = {column - 1, rowCoord};
      return coordinates;
    }
  } //Turns player instruction into a row and column number. Returns null if not possible.

  public void makeMove(String coordinates){
    int[] loc = coords(coordinates);
    ArrayList<int[]> blanks = new ArrayList<int[]>();
    if(firstMove == true){
      createBoard(loc[0], loc[1]);
      firstMove = false;
    }
    if(squares[loc[0]][loc[1]].equals("M") && shownSquares[loc[0]][loc[1]] != 'F'){
      gameState = 2;
      for(int i = 0; i < squares.length; i++){
        for(int j = 0; j < squares[i].length; j++){
          if(squares[i][j].equals("M") && shownSquares[i][j] != 'F')
            shownSquares[i][j] = 'R';
        }
      }
    }
    else if(shownSquares[loc[0]][loc[1]] != 'F'){
      if(!squares[loc[0]][loc[1]].isBlank()){
          shownSquares[loc[0]][loc[1]] = 'R';
      }
      else{
    makeMarks(loc[0], loc[1], blanks);
    if(squares[loc[0]][loc[1]].isBlank()){
    squares[loc[0]][loc[1]] = "T";
    }
    while(blanks.size() > 0){
      if(squares[blanks.get(0)[0]][blanks.get(0)[1]].isBlank()){
        squares[blanks.get(0)[0]][blanks.get(0)[1]] = "T";
      }
      makeMarks(blanks.get(0)[0], blanks.get(0)[1], blanks);
      blanks.remove(0);
    }
      }
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(squares[i][j].equals("T")){
          squares[i][j] = "";
        }
      }
    }
  }
} //Equivalent to a left-click; reveals safe spots and mines. Should be flag-protected.

  public void makeMove(int k, int l){
    ArrayList<int[]> blanks = new ArrayList<int[]>();
    if(firstMove == true){
      createBoard(k, l);
      firstMove = false;
    }
    if(squares[k][l].equals("M") && shownSquares[k][l] != 'F'){
      gameState = 2;
      for(int i = 0; i < squares.length; i++){
        for(int j = 0; j < squares[i].length; j++){
          if(squares[i][j].equals("M") && shownSquares[i][j] != 'F')
            shownSquares[i][j] = 'R';
        }
      }
    }
    else if(shownSquares[k][l] != 'F'){
      if(!squares[k][l].isBlank()){
          shownSquares[k][l] = 'R';
      }
      else{
    makeMarks(k, l, blanks);
    if(squares[k][l].isBlank()){
    squares[k][l] = "T";
    }
    while(blanks.size() > 0){
      if(squares[blanks.get(0)[0]][blanks.get(0)[1]].isBlank()){
        squares[blanks.get(0)[0]][blanks.get(0)[1]] = "T";
      }
      makeMarks(blanks.get(0)[0], blanks.get(0)[1], blanks);
      blanks.remove(0);
    }
      }
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(squares[i][j].equals("T")){
          squares[i][j] = "";
        }
      }
    }
  }
}

  public void makeFlag(String coordinates){
    int[] loc = coords(coordinates);
    if(shownSquares[loc[0]][loc[1]] != 'R'){
       shownSquares[loc[0]][loc[1]] = 'F';
    }
  } //Makes flags. Cannot make flag on a revealed space.

  public void makeFlag(int i, int j){
    if(shownSquares[i][j] != 'R'){
       shownSquares[i][j] = 'F';
    }
  }

  public void makeMarks(int locX, int locY, ArrayList<int[]> blankSet){
    for(int i = locX - 1; i <= locX + 1; i++){
      for(int j = locY - 1; j <= locY + 1; j++){
        if(i >= 0 && j >= 0 && i < squares.length && j < squares[0].length && squares[i][j].isBlank()){
          int[] blankSpace = {i, j};
          blankSet.add(blankSpace);
        }
        if(i >= 0 && j >= 0 && i < squares.length && j < squares[0].length && !(squares[i][j].equals("M"))){
          shownSquares[i][j] = 'R';
            }
  }
}
  } //Reveals all touching safe spots.

  public String[] input(){
    String[] broken = new String[2];
    System.out.println("Your move:");
    String move = scanner.nextLine();
    if(move.isBlank()){
      System.out.println("Please provide a move.");
      return null;
    }
    else if(Character.toLowerCase(move.charAt(0)) == 'r'){
      broken[0] = "R";
    }
    else if(Character.toLowerCase(move.charAt(0)) == 'f'){
        broken[0] = "F";
    }
    else if(Character.toLowerCase(move.charAt(0)) == 'u'){
          broken[0] = "U";
    }
    else if(Character.toLowerCase(move.charAt(0)) == 's'){
          broken[0] = "S";
    }
    else{
      System.out.println("Invalid move.");
      return null;
    }
    if(coords(move.substring(1)) == null){
      return null;
    }
    else
      broken[1] = move.substring(1);
    return broken;
  } //Takes a player instruction, processes it, then returns a reveal or flag instruction ("R" or "F") and a coordinate that can be put into the coords method to yield an array cell. Returns null if impossible.

  public int getState(){
    return gameState;
  } //Returns gameState int. If 0, game ongoing; if 1, game won; if 2, game lost.

  public void checkWin(){
    boolean notWon = false;
    if(gameState == 2)
      notWon = true;
    for(int i = 0; i < squares.length; i++){
      if(notWon == true)
        break;
      for(int j = 0; j < squares[i].length; j++){
        if(shownSquares[i][j] != ' ' && !squares[i][j].equals("M")){
          gameState = 0;
          notWon = true;
          break;
        }
        else{
          gameState = 1;
        }
      }
    }
  }

  public void undoFlag(String coordinates){
    int[] loc = coords(coordinates);
    if(shownSquares[loc[0]][loc[1]] == 'F'){
      shownSquares[loc[0]][loc[1]] = ' ';
    }
  }

  public void undoFlag(int i, int j){
    if(shownSquares[i][j] == 'F'){
      shownSquares[i][j] = ' ';
    }
  }

  public char getSquareState(int i, int j){
    return shownSquares[i][j];
  }

  public void collectWrongFlags(){
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
          if(shownSquares[i][j] == 'F'){
            if(!squares[i][j].equals("M")){
              String wrongCoord = Character.toString(rowCoordToInt[j]) + (i + 1);
              wrongFlags.add(wrongCoord);
            }
        }
      }
    }
  }

  public void printLostBoard(){
    System.out.print("   ");
    for(int i = 0; i < squares[0].length; i++){
      System.out.print(" " + rowCoordToInt[i] + " ");
    }
    System.out.println("");
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(j == 0){
          if(i < 9)
          System.out.print((i + 1) + "  ");
          else
            System.out.print((i + 1) + " ");
        }
        if(shownSquares[i][j] == 'R'){
        if(squares[i][j].isBlank()){
          System.out.print("[ ]");
        }
        else{
          System.out.print("[" + squares[i][j] + "]");
        }
        }
        else if(shownSquares[i][j] == 'F'){
          if(squares[i][j].equals("M")){
            System.out.print("[F]");
          }
          else{
            System.out.print("[X]");
          }
        }
        else{
          System.out.print("███");
        }
      }
      System.out.println("");
    }
  }

  public void getWrongFlags(){
    collectWrongFlags();
    if(wrongFlags.size() == 0)
      System.out.println("");
    else if(wrongFlags.size() == 1){
      printLostBoard();
      System.out.println(wrongFlags.get(0) + " wasn't a mine");
    }
    else if(wrongFlags.size() == 2){
      printLostBoard();
      System.out.println(wrongFlags.get(0) + " and " + wrongFlags.get(1) + " weren't mines");
    }
    else{
      printLostBoard();
      for(int i = 0; i < wrongFlags.size() - 1; i++){
        System.out.print(wrongFlags.get(i) + ", ");
      }
      System.out.print("and " + wrongFlags.get(wrongFlags.size() - 1));
      System.out.println(" weren't mines");
    }
  }

  public JLayeredPane[][] getSquare(){
    return shownBoard;
  }

  public boolean unrevealed(int i, int j){
    if(shownSquares[i][j] == 'R'){
      return false;
    }
    return true;
  }

  public JLabel getBgSquare(int i, int j){
    return bgSquares[i][j];
  }

  public void notGoing(){
    if(gameState == 0){
      checkWin();
    }
      for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
          if(gameState == 1){
            if((i+j)%2 == 0)
              bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_dark.png"));
            else
              bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_light.png"));
            if(!squares[i][j].isBlank() && Character.isDigit(squares[i][j].charAt(0)))
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/blank.png"));
          }
          if(gameState == 2){
            if((i+j)%2 == 0){
              if(shownSquares[i][j] == 'R') 
              bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_dark_rev.png"));
              else
              bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_dark_unrev.png"));
            }
              else{
              if(shownSquares[i][j] == 'R')
              bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_light_rev.png"));
              else
              bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_light_unrev.png"));
              }
            if(!squares[i][j].isBlank() && Character.isDigit(squares[i][j].charAt(0)))
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/blank.png"));
            if(shownSquares[i][j] == 'F' && !squares[i][j].equals("M")){
              fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/not_flag.png"));
            }
          }
        }
      }
    }
  

  public void updateBoard(){
    for(int i = 0; i < squares.length; i++){
      for(int j = 0; j < squares[i].length; j++){
        if(shownSquares[i][j] == 'R'){
          if((i+j)%2 == 0){
            bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/revealed_dark.png"));
          }
          else{
            bgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/revealed_light.png"));
          }
          if(!squares[i][j].isBlank() && Character.isDigit(squares[i][j].charAt(0))){
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/" + squares[i][j] + ".png"));
          }
          else if(squares[i][j].equals("M")){
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/mine.png"));
          }
          }
          else if(shownSquares[i][j] == 'F')
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/flag.png"));
          else if(shownSquares[i][j] == 'X')
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/not_flag.png"));
          else if(shownSquares[i][j] == ' '){
            fgSquares[i][j].setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/blank.png"));
          }
      }
    }
  }
 }