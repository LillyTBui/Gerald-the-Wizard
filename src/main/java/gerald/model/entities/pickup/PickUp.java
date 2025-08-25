package gerald.model.entities.pickup;

import com.badlogic.gdx.ApplicationListener;

import gerald.GameModel;

public class PickUp {

    private float upper;
    private float down;

    private float xPos;
    private float yPos;

    public PickUp(float xPos, float yPos) {
        this.xPos = xPos;
        this.yPos = yPos;

    }

    public float getX(){
        return xPos;
    }

    public float getY(){
        return yPos;
    }

    public void floating() {

    }

    public void ability() {

    }

}//fjernes fra skjermen når den plukkes opp
