import kareltherobot.*;

public class Main implements Directions{
  public static void main(String[] args) {
    World.setVisible(true);// allows us to see the run

    // The line below creates a Robot that we will refer to as r.  
    // Find out what the numbers and direction do!
    Robot r = new Robot(1,5,North,30);
		
    // examples of commands you can invoke on a Robot
    // move one step in the direction it is facing
    World.setDelay(5);
    World.setSize(9,9);
    for (int a = 0; a < 4; a++)  {
      for (int i = 0; i < 4; i++) {
        r.putBeeper();
        r.move();
        r.turnLeft();
        r.move();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
      }
      r.turnLeft();
      r.turnLeft();
      r.turnLeft();
    }
    
    }

  }
