package TwentyFortyEight;

import org.checkerframework.checker.units.qual.A;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PFont;
import processing.core.PImage;
import processing.data.JSONArray;
import processing.data.JSONObject;
import processing.event.KeyEvent;
import processing.event.MouseEvent;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

import java.io.*;
import java.util.*;
import java.util.List;

public class App extends PApplet {

    public static int GRID_SIZE = 4; // 4x4 grid, remove "final" so the height can be updated dynamically
    public static final int CELLSIZE = 100; // Cell size in pixels
    public static final int CELL_BUFFER = 8; // Space between cells
    public static int WIDTH = GRID_SIZE * CELLSIZE; //delete "final" so the height can be updated dynamically
    public static int HEIGHT = GRID_SIZE * CELLSIZE; //delete "final" so the height can be updated dynamically
    public static final int FPS = 30;
    private int startTime;
    private int countSeconds;
    private boolean gameOver = false;
    //these fields are static, meaning these are shared across all instances (objects), so changing one object's field will change it for all.
    //Static variables belong to the class (not to any object). So just call Classname.variable

    private Cell[][] board;

    public static Random random = new Random();

    private PFont font;
    public PImage eight;
    public PFont boldFont;
    //movements
    boolean moving = false;
    int moveRow, moveCol;
    int moveDirX, moveDirY;
    int moveDelayFrames = 5;
    int lastMoveFrame = 0;


    // Feel free to add any additional methods or attributes you want. Please put
    // classes in different files.

    public App() {
        //this.board = new Cell[4][4];
    }

    /**
     * Initialise the setting of the window size.
     */
    @Override //overriding built-in functions that are from the extension PApplet
    public void settings() {

        int gridsize = GRID_SIZE; //initalise gridsize as default (which is 4)
        if(args != null && args.length > 0){
            try{
                gridsize = Integer.parseInt(args[0]); //pass the user-input from the command line argument as gridsize
            }catch (NumberFormatException nfe){ //throw exception to catch when user puts invalid input (i.e: string, etc)
                System.out.println("Invalid grid size, using default 4x4 grid!");
            }
        }
         
        App.GRID_SIZE = gridsize;
        App.WIDTH = gridsize * CELLSIZE;
        App.HEIGHT = gridsize * CELLSIZE;
        size(WIDTH, HEIGHT);
    }



    /**
     * Load all resources such as images. Initialise the elements such as the player
     * and map elements.
     *
     */


    @Override
    public void setup() {
        frameRate(FPS);
        // See PApplet javadoc:
        // loadJSONObject(configPath)
        boldFont = createFont("ClearSans-Bold", 40); //boldtext using ClearSans-Bold font downloaded from GitHub, in the data folder with App.java
        this.eight = loadImage(this.getClass().getResource("8.png").getPath().toLowerCase(Locale.ROOT).replace("%20", ""));
        // " "));
        startTime = millis(); //Returns the number of milliseconds since the game started running

        // create attributes for data storage, eg board
        board = new Cell[GRID_SIZE][GRID_SIZE]; //so that new board dimensions can be updated along with the user input (GRID_SIZE)
        for (int i = 0; i < board.length; i++) {
            for (int i2 = 0; i2 < board[i].length; i2++) {
                board[i][i2] = new Cell(i2, i); //[i] represents y-coordinate (row); [i2] represents x-coordinate (column)
            }
        }
    }

    /**
     * Receive key pressed signal from the keyboard.
     */
    @Override
    public void keyPressed(KeyEvent event) {
    
        if (!moving && keyCode == LEFT){
            moveLeft();
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int i2 = 1; i2 < GRID_SIZE; i2++) { //last tile that can move LEFT is at 1
                    if(board[i][i2].getValue() != 0 && board[i][i2 - 1].getValue() == 0){ //if the current tile is non-zero while the tile to the left is zero
                        moveRow = i;
                        moveCol = i2;
                        moveDirX = -1; //move left so negative
                        moveDirY = 0;
                        moving = true;
                        lastMoveFrame = frameCount;
                        return; //only move 1 tile at a time so return
                        }
                    }
                }
        }else if (!moving && keyCode == RIGHT){
            moveRight();
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int i2 = GRID_SIZE - 2; i2 >= 0 ; i2--) { //last tile that can move RIGHT is at GRID_SIZE - 2
                    if(board[i][i2].getValue() != 0 && board[i][i2 + 1].getValue() == 0){ //if the current tile is non-zero while the tile to the right is zero
                        moveRow = i;
                        moveCol = i2;
                        moveDirX = 1; //move right so positive
                        moveDirY = 0;
                        moving = true;
                        lastMoveFrame = frameCount;
                        return; //only move 1 tile at a time so return
                        }
                    }
                }
        }else if (!moving && keyCode == UP){
            moveUp();
            for (int i2 = 0; i2 < GRID_SIZE; i2++) {
                for (int i = 1; i < GRID_SIZE; i++) { //last tile that can move up is at 1
                    if(board[i][i2].getValue() != 0 && board[i - 1][i2].getValue() == 0){ //if the current tile is non-zero while the upper tile is zero
                        moveRow = i;
                        moveCol = i2;
                        moveDirX = 0; 
                        moveDirY = -1;//move up so negative because y axis is positive going down from the (0,0) position of the board
                        moving = true;
                        lastMoveFrame = frameCount;
                        return; //only move 1 tile at a time so return
                        }
                    }
                }
        }else if (!moving && keyCode ==  DOWN){
            moveDown();
            for (int i2 = 0; i2 < GRID_SIZE; i2++) {
                for (int i = GRID_SIZE - 2; i >= 0 ; i--) { //last tile that can move DOWN is at GRID_SIZE - 2
                    if(board[i][i2].getValue() != 0 && board[i + 1][i2].getValue() == 0){ //if the current tile is non-zero while the lower tile is zero
                        moveRow = i;
                        moveCol = i2;
                        moveDirX = 0; 
                        moveDirY = 1;//move up so negative because y axis is positive going down from the (0,0) position of the board
                        moving = true;
                        lastMoveFrame = frameCount;
                        return; //only move 1 tile at a time so return
                        }
                    }
                }
        }else if (event.getKey() == 'r' || event.getKey() == 'R'){
            restartGame();
        }
        
    }

    public void moveLeft(){
        for (int i = 0; i < GRID_SIZE; i++) {
            ArrayList<Integer> values = new ArrayList<>(); //creates an arraylist to store all the values from the game
        
            for (int i2 = 0; i2 < GRID_SIZE; i2++) {
                int val = board[i][i2].getValue(); //assign val as the value at the ([i], [i2]) coordinates
                if(val != 0){
                    values.add(val); //collect the non zero values and store them in the arraylist 
                }
            }

            ArrayList<Integer> mergedValues = new ArrayList<>();
            for (int a = 0; a < values.size();){ //arraylist has "size" instead of "length" unlike a normal array
                if(a < (values.size() - 1) && values.get(a).equals(values.get(a+1))){ //to make sure a is never out of bound bcz we have to compare the value at "a" and value at "a+1" in the arraylist "values"
                    mergedValues.add(values.get(a) * 2); //add the merged value which is literally double of value at "a" into the arraylist "mergedValues"
                    a += 2; //after merging the 2 equal tiles, i gotta skill the second tile to go to the next next one 
                }else {
                    mergedValues.add(values.get(a)); //even if no tiles equals, still gotta store all the values into this arraylise
                    a++; //move to the next tile
                }
            }
            
            while(mergedValues.size() < GRID_SIZE){
                    mergedValues.add(0); //gotta add 0 values at the end if there are empty spaces in the arraylist to always ensure it has exactly "gridsize" tiles even after merging
                    }
            for (int i2 = 0; i2 < GRID_SIZE; i2++) { //write merged values back to board from left to right
                    board[i][i2].setValue(mergedValues.get(i2));
                }
  
        }
        generateRandomTile();
    }

    public void moveRight(){
        for (int i = 0; i < GRID_SIZE; i++) {
            ArrayList<Integer> values = new ArrayList<>(); //creates an arraylist to store all the values from the game
        
            for (int i2 = GRID_SIZE - 1; i2 >= 0; i2--) { //consider the columns from right to left
                int val = board[i][i2].getValue(); //assign val as the value at the ([i], [i2]) coordinates (from right to left)
                if(val != 0){
                    values.add(val); //collect the non zero values and store them in the arraylist 
                }
            }

            ArrayList<Integer> mergedValues = new ArrayList<>();
            for (int a = 0; a < values.size();){ //arraylist has "size" instead of "length" unlike a normal array
                if(a < (values.size() - 1) && values.get(a).equals(values.get(a+1))){ //to make sure a is never out of bound bcz we have to compare the value at "a" and value at "a+1" in the arraylist "values"
                    mergedValues.add(values.get(a) * 2); //add the merged value which is literally double of value at "a" into the arraylist "mergedValues"
                    a += 2; //after merging the 2 equal tiles, i gotta skill the second tile to go to the next next one 
                }else {
                    mergedValues.add(values.get(a)); //even if no tiles equals, still gotta store all the values into this arraylise
                    a++; //move to the next tile
                }
            }
            
            while(mergedValues.size() < GRID_SIZE){
                    mergedValues.add(0); //gotta add 0 values at the end if there are empty spaces in the arraylist to always ensure it has exactly "gridsize" tiles even after merging
                    }
            for (int i2 = GRID_SIZE - 1, b = 0; i2 >= 0; i2--, b++) { //write merged values back to board from right to left
                    board[i][i2].setValue(mergedValues.get(b));
                }
  
        }
        generateRandomTile();
    }
    public void moveUp(){
        for (int i2 = 0; i2 < GRID_SIZE; i2++) {
            ArrayList<Integer> values = new ArrayList<>(); //creates an arraylist to store all the values from the game
        
            for (int i = 0; i < GRID_SIZE; i++) {
                int val = board[i][i2].getValue(); //assign val as the value at the ([i], [i2]) coordinates
                if(val != 0){
                    values.add(val); //collect the non zero values and store them in the arraylist 
                }
            }

            ArrayList<Integer> mergedValues = new ArrayList<>();
            for (int a = 0; a < values.size();){ //arraylist has "size" instead of "length" unlike a normal array
                if(a < (values.size() - 1) && values.get(a).equals(values.get(a+1))){ //to make sure a is never out of bound bcz we have to compare the value at "a" and value at "a+1" in the arraylist "values"
                    mergedValues.add(values.get(a) * 2); //add the merged value which is literally double of value at "a" into the arraylist "mergedValues"
                    a += 2; //after merging the 2 equal tiles, i gotta skill the second tile to go to the next next one 
                }else {
                    mergedValues.add(values.get(a)); //even if no tiles equals, still gotta store all the values into this arraylise
                    a++; //move to the next tile
                }
            }
            
            while(mergedValues.size() < GRID_SIZE){
                    mergedValues.add(0); //gotta add 0 values at the end if there are empty spaces in the arraylist to always ensure it has exactly "gridsize" tiles even after merging
                    }
            for (int i = 0; i < GRID_SIZE; i++) { //write merged values back to board from left to right
                    board[i][i2].setValue(mergedValues.get(i));
                }
  
        }
        generateRandomTile();
    }
    public void moveDown(){
        for (int i2 = 0; i2 < GRID_SIZE; i2++) {
            ArrayList<Integer> values = new ArrayList<>(); //creates an arraylist to store all the values from the game
        
            for (int i = GRID_SIZE - 1; i >= 0; i--) { //consider the row from down to up
                int val = board[i][i2].getValue(); //assign val as the value at the ([i], [i2]) coordinates (from down to up)
                if(val != 0){
                    values.add(val); //collect the non-zero values and store them in the arraylist 
                }
            }

            ArrayList<Integer> mergedValues = new ArrayList<>();
            for (int a = 0; a < values.size();){ //arraylist has "size" instead of "length" unlike a normal array
                if(a < (values.size() - 1) && values.get(a).equals(values.get(a+1))){ //to make sure a is never out of bound bcz we have to compare the value at "a" and value at "a+1" in the arraylist "values"
                    mergedValues.add(values.get(a) * 2); //add the merged value which is literally double of value at "a" into the arraylist "mergedValues"
                    a += 2; //after merging the 2 equal tiles, i gotta skill the second tile to go to the next next one 
                }else {
                    mergedValues.add(values.get(a)); //even if no tiles equals, still gotta store all the values into this arraylise
                    a++; //move to the next tile
                }
            }
            
            while(mergedValues.size() < GRID_SIZE){
                    mergedValues.add(0); //gotta add 0 values at the end if there are empty spaces in the arraylist to always ensure it has exactly "gridsize" tiles even after merging
                    }
            for (int i = GRID_SIZE - 1, b = 0; i >= 0; i--, b++) { //write merged values back to board from down to up
                    board[i][i2].setValue(mergedValues.get(b));
                }
  
        }
        generateRandomTile();
    }

    public void generateRandomTile(){
        ArrayList<Integer[]> empty = emptyTiles(); //call the method emptyTiles that contain the arraylist that store empty tile positions
        
        if(empty.isEmpty()){ //if no empty tiles => player cant move
            System.out.println("Game Over");
            System.exit(0);
        }else {
        Integer[] indices = empty.get(App.random.nextInt(empty.size())); //get a random coordination based on the size of the arraylist "empty" (which contain all the empty tiles' coordinations)
        board[indices[0]][indices[1]].setValue((App.random.nextInt(2)+1)*2); //randomly spawn a number 2 or 4 onto the board
    }
}


    public ArrayList<Integer[]> emptyTiles(){
        ArrayList<Integer[]> empty = new ArrayList<>();

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int i2 = 0; i2 < GRID_SIZE; i2++) {
                int val = board[i][i2].getValue();
                if(val==0){
                    empty.add(new Integer[] {i,i2}); //use this to store all empty tile positions (x,y coordination)
                }
            }
        }
        return empty; //pass the "empty" arraylist into emptyTiles()
    }

    public void restartGame(){
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int i2 = 0; i2 < GRID_SIZE; i2++) {
                board[i][i2].setValue(0); //iterate thru each tile and reset each to zero
            }
        }
        startTime = millis(); //reset timer
        gameOver = false; //game is not over anymore!
    }
    



    /**
     * Receive key released signal from the keyboard.
     */
    @Override
    public void keyReleased() {
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getButton() == PConstants.LEFT) { //checks which button was released. Pconstants.LEFT refers to the left-mouse button =>ensures this action only happens on left click
            Cell current = board[e.getY()/App.CELLSIZE][e.getX()/App.CELLSIZE]; //get x-y coordinates from the left click's position => what cell we are clicking on. Round down to the closest whole number => e.g: board[1][2] means row 1 col 2
            current.place(); //calls in the place method (in Cell.java) and place a random number 2 or 4 only if tile is empty.
            
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    /**
     * Draw all elements in the game by current frame.
     */
    @Override
    public void draw() {
        // draw game board
        background(255);
        this.textSize(40);
        this.strokeWeight(15);
        //draw the tiles
        for (int i = 0; i < board.length; i++) {
            for (int i2 = 0; i2 < board[i].length; i2++) {
                board[i][i2].draw(this); //[i] represents y-coordinate (row); [i2] represents x-coordinate (column)
            }
        }
        //movements
        if (moving && frameCount - lastMoveFrame >= moveDelayFrames) {
            int newRow = moveRow + moveDirY;
            int newCol = moveCol + moveDirX;

            if (newRow >= 0 && newRow < GRID_SIZE && newCol >= 0 && newCol < GRID_SIZE &&
                board[newRow][newCol].getValue() == 0) {
                board[newRow][newCol].setValue(board[moveRow][moveCol].getValue());
                board[moveRow][moveCol].setValue(0);

                moveRow = newRow;
                moveCol = newCol;
                lastMoveFrame = frameCount;
            } else {
                moving = false;
                generateRandomTile();
            }
        }

        if(!gameOver){ //if true => proceeds bcz gameOver was false 
            countSeconds = (millis() - startTime)/ 1000; //return whole seconds ever since the game starts
        }
        //draw the timer
        fill(0); // dark grey text
        textFont(boldFont); 
        textSize(20);
        textAlign(RIGHT, TOP);
        text("Time: " + countSeconds + "s", App.WIDTH - 10, 10); //(x-position): 10 pixels away from the right edge of the window. (y-position): 10 pixels from the top
    }

    public static void main(String[] args) {
        //PApplet.main("TwentyFortyEight.App");
        PApplet.main(concat(new String[] { "TwentyFortyEight.App" }, args)); //concat joins the two arrays 2048 and command-line arguments tgt
    }

}
