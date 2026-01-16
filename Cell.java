package TwentyFortyEight;

public class Cell {

    private int x;
    private int y;
    private int value;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void place() {
        if (this.value == 0) {
            this.value = (App.random.nextInt(2)+1)*2; //random.nextInt(2) gives you a random integer from 0 up to (but not including) 2 => + 1 makes it spawn random  1,2; * 2 makes it spawn random 2,4
        }
    }

    public int getValue(){
        return this.value;
    }

    public void setValue(int newValue){
        this.value = newValue;
    }

    /**
     * This draws the cell
     */
    public void draw(App app) {
    app.stroke(156, 138, 122); //color of the border
        if (app.mouseX > x*App.CELLSIZE && app.mouseX < (x+1)*App.CELLSIZE 
            && app.mouseY > y*App.CELLSIZE && app.mouseY < (y+1)*App.CELLSIZE) {
            app.fill(232, 211, 185);
        }else if (this.value == 2) {
            app.fill(238,228,218);
            //app.image(app.eight, x*App.CELLSIZE, y*App.CELLSIZE, App.CELLSIZE, App.CELLSIZE);
        }else if (this.value == 4){
            app.fill(237, 224,200);
        }else if (this.value == 8) {
            app.fill(242,177,121);
        }else if (this.value == 16) {
            app.fill(245,149,99);
        }else if (this.value == 32) {
            app.fill(246,124,96);
        }else if (this.value == 64) {
            app.fill(246,94,59);
        }else if (this.value == 128) {
            app.fill(237,207,115);
        }else if (this.value == 256) {
            app.fill(237,204,98);
        }else if (this.value == 512) {
            app.fill(237,200,80);
        }else if (this.value == 1024) {
            app.fill(237,197,63);
        }else if (this.value == 2048) {
            app.fill(237,194,45);
        }else {
            app.fill(189,172,151);
        }
    app.rect(x*App.CELLSIZE, y*App.CELLSIZE, App.CELLSIZE, App.CELLSIZE, 16);

    if (this.value > 0) {
        if(this.value <= 4){
            app.fill(119, 110, 101);
        }else if (this.value >=8){
            app.fill(249, 246, 242);
        }
        //app.fill(117, 109, 112);
        app.textAlign(app.CENTER, app.CENTER);
        app.textSize(40); // or scale with cell size if needed
        app.textFont(app.boldFont); //boldtext

        float centerX = x * App.CELLSIZE + App.CELLSIZE / 2f;
        float centerY = y * App.CELLSIZE + App.CELLSIZE / 2f - 5;

        app.text(String.valueOf(this.value), centerX, centerY);
    }
}
}
