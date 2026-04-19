import java.awt.Image;

public class GameObject {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected Image image;

    public GameObject(int x, int y, int width, int height, Image image) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.image = image;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getWidth() { return width; }
    public void setWidth(int width) { this.width = width; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }

    // Beginner-friendly collision detection (AABB)
    public boolean checkCollision(GameObject other) {
        return this.x < other.x + other.width && 
               this.x + this.width > other.x && 
               this.y < other.y + other.height && 
               this.y + this.height > other.y;
    }
}
