/*Ce qui concerne le car, acceleration , faux depart, */
public class Car {

    private double speed, acceleration, maxSpeed, position;
    private int currentGear , maxGear;
    private boolean falseStart,raceStarted;

    public Car() {
        this.speed = 0;
        this.acceleration = 0.5;
        this.maxSpeed = 70;
        this.position = 0;
        this.currentGear = 1;
        this.maxGear = 5;
        this.falseStart = false;
        this.raceStarted = false;
    }


    public void start() {
        raceStarted = true;
    }

    public void accelerat() {
        if (!raceStarted) {
            falseStart = true;
            return;
        }

        if (speed < maxSpeed) {
            speed += acceleration * currentGear;
        }
    }

    public void brake(){
        if (speed > 0){
            speed -= 0.5;
        }
    }

    public void upGear() {
        if (currentGear < maxGear) {
            currentGear++;
        }
    }

    public void update() {
        position += speed * 0.1;
    }

    public boolean isRaceFinished() {
        return position >= 400;
    }

    public double getSpeed() {
        return speed;
    }

    public double getPosition() {
        return position;
    }

    public int getCurrentGear() {
        return currentGear;
    }

    public boolean isFalseStart() {
        return falseStart;
    }
}

