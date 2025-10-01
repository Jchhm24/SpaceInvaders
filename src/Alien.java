import java.io.File;
import java.net.URL;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import javax.imageio.ImageIO;

public class Alien extends SpaceCharacter
{
    // This comment its only to practice git :)
    
    // Well... this a new comment for the practice git
     boolean isVis;
     
    public Alien()
    {
        super();
    }

    public Alien(int x, int y, int w, int h, int s, String u)
    {
        super(x, y, w, h, s, u);
        isVis=true;
        moveRight=true;
    }

    public void mover(){

    }
    public  void move(int direction){
        if(moveLeft==true)
            setX(getX()-getSpeed());
            
        if(moveRight==true)
            setX(getX()+getSpeed());
            
    }
    public void draw(Graphics window){
        window.drawImage(getImage(),getX(),getY(),getWidth(),getHeight(),null);
    }

}
