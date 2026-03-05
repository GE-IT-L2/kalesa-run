package game;

public class road {
    private int panelWidth; //largeur fenetre
    private int panelHeight;
    private int groundX; //position hori (defilement)
    private int groundY;
    private int speed;
    
    //constructeur : initialise la route 
    public road(int panelWidth, int panelHeight){

        //recuperation
        this.panelWidth = panelWidth;
        this.panelHeight = panelHeight;
        this.groundX = 0;
        this.groundY = panelHeight - 100;
        this.speed = 5;
    }

    public void update(){
        groundX -= speed;

        if(groundX <= -panelWidth){
            groundX = 0;
        }
    }

    public int getGroundX(){
        return groundX;
    }
    public int getGroundY(){
        return groundY;
    }

}
