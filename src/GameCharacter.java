import java.awt.Image;
import java.util.HashSet;

public class GameCharacter extends GameObject {
    private int startX;
    private int startY;
    private char direction = 'U';
    private char nextDirection = 'U';
    private int speedX = 0;
    private int speedY = 0;
    private int boxSize;

    public GameCharacter(int x, int y, int width, int height, Image image, int boxSize) {
        super(x, y, width, height, image);
        this.startX = x;
        this.startY = y;
        this.boxSize = boxSize;
    }

    public char getDirection() { return direction; }
    public void setDirection(char direction) { this.direction = direction; }

    public char getNextDirection() { return nextDirection; }
    public void setNextDirection(char nextDirection) { this.nextDirection = nextDirection; }

    public int getSpeedX() { return speedX; }
    public void setSpeedX(int speedX) { this.speedX = speedX; }

    public int getSpeedY() { return speedY; }
    public void setSpeedY(int speedY) { this.speedY = speedY; }

    public int getStartX() { return startX; }
    public int getStartY() { return startY; }

    // Logic to modify speed based on the current direction
    public void updateSpeed() {
        if (this.direction == 'U') {
            this.speedX = 0;
            this.speedY = -boxSize / 4;
        } else if (this.direction == 'D') {
            this.speedX = 0;
            this.speedY = boxSize / 4;
        } else if (this.direction == 'L') {
            this.speedX = -boxSize / 4;
            this.speedY = 0;
        } else if (this.direction == 'R') {
            this.speedX = boxSize / 4;
            this.speedY = 0;
        }
    }

    // Move character by checking collisions with walls
    public void modifyDirection(char newDir, HashSet<GameObject> walls) {
        char oldDirection = this.direction;
        this.direction = newDir;
        updateSpeed();
        
        // Temporarily move to check for collision
        this.x += this.speedX;
        this.y += this.speedY;
        
        for (GameObject wall : walls) {
            if (this.checkCollision(wall)) {
                // Revert move and direction if collision occurs
                this.x -= this.speedX;
                this.y -= this.speedY;
                this.direction = oldDirection;
                updateSpeed();
                return;
            }
        }
    }

    // Helper method to move based on speed
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    // Helper method to revert a move
    public void revertMove() {
        this.x -= this.speedX;
        this.y -= this.speedY;
    }
}
