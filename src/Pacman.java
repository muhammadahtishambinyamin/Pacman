import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.Timer;

public class Pacman extends JPanel implements ActionListener, KeyListener {
    private int myrows = 21;
    private int mycols = 19;
    private int boxsize = 32;

    Timer gameLoop;
    char[] directions = { 'U', 'D', 'L', 'R' };
    Random rand = new Random();

    private Image wall;
    private Image ghost1img;
    private Image ghost2img;
    private Image ghost3img;
    private Image ghost4img;

    private Image heroUpimg;
    private Image heroDownimg;
    private Image heroLeftimg;
    private Image heroRightimg;

    HashSet<myBlock> walls;
    HashSet<myBlock> ghosts;
    HashSet<myBlock> coins;

    myBlock hero;

    int score = 0;
    boolean gameOver = false;

    // X = wall, O = skip, P = hero, ' ' = food
    // Ghosts: b = ghot1, o = ghot2, p = ghot3, r = ghot4
    private String[] tileMap = {
            "XXXXXXXXXXXXXXXXXXX",
            "X                 X",
            "X XXXX XXXXX XXXX X",
            "X X      X      X X",
            "X X XX XXXXX XX X X",
            "X                 X",
            "XXXX XXXX XXXX XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXrXX X XXXX",
            "O       bpo       O",
            "XXXX X X   X X XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXXXX X XXXX",
            "X                 X",
            "X XXXXXX X XXXXXX X",
            "X        P        X",
            "XXX X XXXXXXX X XXX",
            "X   X         X   X",
            "X XXXXXXXXXXXXXXX X",
            "X                 X",
            "XXXXXXXXXXXXXXXXXXX"
    };

    public Pacman() {

        setPreferredSize(new Dimension(mycols * boxsize, myrows * boxsize));
        setBackground(Color.black);
        addKeyListener(this);
        setFocusable(true);

        // get the images to got laoded in the program
        wall = new ImageIcon(getClass().getResource("/wall.png")).getImage();
        ghost1img = new ImageIcon(getClass().getResource("/Ghost1.png")).getImage();
        ghost2img = new ImageIcon(getClass().getResource("/Ghost2.png")).getImage();
        ghost3img = new ImageIcon(getClass().getResource("/Ghost3.png")).getImage();
        ghost4img = new ImageIcon(getClass().getResource("/Ghost4.png")).getImage();
        heroUpimg = new ImageIcon(getClass().getResource("/heroUp.png")).getImage();
        heroDownimg = new ImageIcon(getClass().getResource("/heroDown.png")).getImage();
        heroLeftimg = new ImageIcon(getClass().getResource("/heroLeft.png")).getImage();
        heroRightimg = new ImageIcon(getClass().getResource("/heroRight.png")).getImage();
        LoadMap();
        for (myBlock ghost : ghosts) {
            char newDirection = directions[rand.nextInt(directions.length)];
            ghost.modifyDirection(newDirection);
        }

        gameLoop = new Timer(50, this);
        gameLoop.start();
    }

    class myBlock {
        private int x;
        private int y;
        private int width;
        private int height;
        private Image img;

        int startX;
        int startY;
        // directions could be UPDOWN (U), DOWN (D), LEFT (L), RIGHT (R)
        char myDirection = 'U';
        char nextDirection = 'U';
        int speedx = 0;
        int speedy = 0;

        public myBlock(int x, int y, int width, int height, Image img) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.img = img;
            this.startX = x;
            this.startY = y;
        }

        void modifyDirection(char a) {
            char oldDirection = this.myDirection;
            this.myDirection = a;
            modifySpeed();
            this.x += this.speedx;
            this.y += this.speedy;
            for (myBlock wall : walls) {
                if (checkCollision(this, wall)) {
                    this.x -= this.speedx;
                    this.y -= this.speedy;
                    this.myDirection = oldDirection;
                    modifySpeed();
                }
            }
        }

        void modifySpeed() {
            if (this.myDirection == 'U') {
                this.speedx = 0;
                this.speedy = -boxsize / 4;
            } else if (this.myDirection == 'D') {
                this.speedx = 0;
                this.speedy = boxsize / 4;
            } else if (this.myDirection == 'L') {
                this.speedx = -boxsize / 4;
                this.speedy = 0;
            } else if (this.myDirection == 'R') {
                this.speedx = boxsize / 4;
                this.speedy = 0;
            }
        }
    }

    private void LoadMap() {
        walls = new HashSet<>();
        ghosts = new HashSet<>();
        coins = new HashSet<>();

        for (int i = 0; i < myrows; i++) {
            for (int j = 0; j < mycols; j++) {
                char c = tileMap[i].charAt(j);
                if (c == 'X') { // blocks
                    walls.add(new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, wall));
                } else if (c == 'O') { // empty walls
                    walls.add(new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, null));
                } else if (c == 'P') { // hero
                    hero = new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, heroRightimg);
                } else if (c == ' ') { // coins
                    coins.add(new myBlock(14 + (j * boxsize), 14 + (i * boxsize), 4, 4, null));
                } else if (c == 'b') { // ghosts
                    ghosts.add(new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, ghost1img));
                } else if (c == 'o') { // ghosts
                    ghosts.add(new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, ghost2img));
                } else if (c == 'p') { // ghosts
                    ghosts.add(new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, ghost3img));
                } else if (c == 'r') { // ghosts
                    ghosts.add(new myBlock(j * boxsize, i * boxsize, boxsize, boxsize, ghost4img));
                }
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        for (myBlock wall : walls) {
            if (wall.img != null) {
                g.drawImage(wall.img, wall.x, wall.y, wall.width, wall.height, this);
            }
        }
        for (myBlock ghost : ghosts) {
            if (ghost.img != null) {
                g.drawImage(ghost.img, ghost.x, ghost.y, ghost.width, ghost.height, this);
            }
        }
        g.setColor(Color.white);
        for (myBlock coin : coins) {
            if (coin.img != null) {
                g.drawImage(coin.img, coin.x, coin.y, coin.width, coin.height, this);
            } else {
                g.fillOval(coin.x, coin.y, coin.width, coin.height);
            }
        }
        if (hero != null && hero.img != null) {
            g.drawImage(hero.img, hero.x, hero.y, hero.width, hero.height, this);
        }

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);

        if (gameOver) {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics fm = g.getFontMetrics();
            String msg = "GAME OVER";
            int msgWidth = fm.stringWidth(msg);
            g.drawString(msg, (mycols * boxsize - msgWidth) / 2, myrows * boxsize / 2);
        }
    }

    public void move() {
        if (gameOver)
            return;

        if (hero.myDirection != hero.nextDirection) {
            char oldDir = hero.myDirection;
            hero.myDirection = hero.nextDirection;
            hero.modifySpeed();
            
            hero.x += hero.speedx;
            hero.y += hero.speedy;
            boolean canTurn = true;
            for (myBlock wall : walls) {
                if (checkCollision(hero, wall)) {
                    canTurn = false;
                    break;
                }
            }
            hero.x -= hero.speedx;
            hero.y -= hero.speedy;

            if (canTurn) {
                if (hero.myDirection == 'U') {
                    hero.img = heroUpimg;
                } else if (hero.myDirection == 'D') {
                    hero.img = heroDownimg;
                } else if (hero.myDirection == 'L') {
                    hero.img = heroLeftimg;
                } else if (hero.myDirection == 'R') {
                    hero.img = heroRightimg;
                }
            } else {
                hero.myDirection = oldDir;
                hero.modifySpeed();
            }
        }

        hero.x += hero.speedx;
        hero.y += hero.speedy;

        for (myBlock wall : walls) {
            if (checkCollision(hero, wall)) {
                hero.x -= hero.speedx;
                hero.y -= hero.speedy;
                break;
            }
        }

        Iterator<myBlock> it = coins.iterator();
        while (it.hasNext()) {
            myBlock coin = it.next();
            if (checkCollision(hero, coin)) {
                it.remove();
                score += 10;
            }
        }

        for (myBlock ghost : ghosts) {
            if (checkCollision(hero, ghost)) {
                gameOver = true;
                gameLoop.stop();
                return;
            }

            ghost.x += ghost.speedx;
            ghost.y += ghost.speedy;
            for (myBlock wall1 : walls) {
                if (checkCollision(ghost, wall1)) {
                    ghost.x -= ghost.speedx;
                    ghost.y -= ghost.speedy;
                    char newDirection = directions[rand.nextInt(directions.length)];
                    ghost.modifyDirection(newDirection);
                    break;
                }
            }
        }
    }

    // now here we will the chk the collision between the hero with ghost, food,
    // wall
    public boolean checkCollision(myBlock a, myBlock b) {
        return a.x < b.x + b.width && a.x + a.width > b.x && a.y < b.y + b.height && a.y + a.height > b.y;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            hero.nextDirection = 'U';
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            hero.nextDirection = 'D';
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            hero.nextDirection = 'L';
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            hero.nextDirection = 'R';
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
