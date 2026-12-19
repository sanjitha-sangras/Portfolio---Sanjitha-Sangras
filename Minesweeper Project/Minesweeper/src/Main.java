import javax.swing.*;
import java.awt.*; 
import java.awt.event.*;

public class Main {
        public static void main(String args[]){
        int r = 14;
        int c = 18;
        Board ms = new Board(r,c,40);
        JFrame frame = new JFrame("Minesweeper");
        frame.setSize(r * 30, c * 30);
        JPanel msPanel = new JPanel(new GridLayout(r,c));
        JLayeredPane[][] shownBoard = ms.getSquare();
        for(int row = 0; row < r; row++){
            for(int col = 0; col < c; col++){
                final int i = row;
                final int j = col;
                msPanel.add(shownBoard[i][j]);
                JLabel hover = new JLabel(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/hover.png"));
                hover.setBounds(0, 0, 30, 30);
                shownBoard[i][j].addMouseListener(new MouseAdapter() {
                    @Override 
                    public void mouseEntered(MouseEvent e){
                        if(ms.getState() != 0){
                        return;
                     }
                        if(ms.unrevealed(i,j)){
                            ms.setHover(i, j);
                            for(int k = 0; k < shownBoard.length; k++){
                                for(int l = 0; l < shownBoard[0].length; l++){
                                    shownBoard[k][l].revalidate();
                                    shownBoard[k][l].repaint();
                                }
                            }
                        }
                    }
                    public void mouseExited(MouseEvent e){
                        if(ms.getState() != 0){
                        return;
                     }
                        if(ms.unrevealed(i,j)){
                            ms.setUnhover(i, j);
                            for(int k = 0; k < shownBoard.length; k++){
                                for(int l = 0; l < shownBoard[0].length; l++){
                                    shownBoard[k][l].revalidate();
                                    shownBoard[k][l].repaint();
                                }
                            }
                        }
                    }
                    public void mousePressed(MouseEvent e){
                        if(ms.getState() != 0){
                        return;
                     }
                        if(e.getButton() == MouseEvent.BUTTON1){
                            ms.makeMove(i,j);
                                }
                            
                        
                        else if(e.getButton() == MouseEvent.BUTTON3){
                            System.out.println(ms.getSquareState(i,j));
                            if(ms.getSquareState(i,j) == 'F'){
                                ms.undoFlag(i,j);
                            }
                            else{
                               ms.makeFlag(i,j); 
                            }
                        }
                        System.out.println(ms.getState());
                        ms.updateBoard();
                        ms.notGoing();
                            for(int k = 0; k < shownBoard.length; k++){
                                for(int l = 0; l < shownBoard[0].length; l++){
                                    shownBoard[k][l].revalidate();
                                    shownBoard[k][l].repaint(); 
                                }
                            }
                    }
                    
                });
            if(ms.getState() == 1){
                if((i+j)%2 == 0){
            ms.getBgSquare(i, j).setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_dark.png"));
          }
          else{
            ms.getBgSquare(i, j).setIcon(new ImageIcon("C:/Users/student/Desktop/Minesweeper Project/Minesweeper/Icons/win_light.png"));
          }
            }
        }
        
    }
        frame.add(msPanel);
        frame.pack();
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    }
} 
 