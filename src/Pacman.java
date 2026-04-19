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

    HashSet<GameObject> walls;
    HashSet<GameCharacter> ghosts;
    HashSet<GameObject> coins;

    GameCharacter hero;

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

        // load the images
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
        for (GameCharacter ghost : ghosts) {
            char newDirection = directions[rand.nextInt(directions.length)];
            ghost.modifyDirection(newDirection, walls);
        }

        gameLoop = new Timer(50, this);
        gameLoop.start();
    }

    public void resetGame() {
        score = 0;
        gameOver = false;
        LoadMap();
        for (GameCharacter ghost : ghosts) {
            char newDirection = directions[rand.nextInt(directions.length)];
            ghost.modifyDirection(newDirection, walls);
        }
        gameLoop.start();
    }

    private void LoadMap() {
        walls = new HashSet<>();
        ghosts = new HashSet<>();
        coins = new HashSet<>();

        for (int i = 0; i < myrows; i++) {
            for (int j = 0; j < mycols; j++) {
                char c = tileMap[i].charAt(j);
                if (c == 'X') { // blocks
                    walls.add(new GameObject(j * boxsize, i * boxsize, boxsize, boxsize, wall));
                } else if (c == 'O') { // empty walls
                    walls.add(new GameObject(j * boxsize, i * boxsize, boxsize, boxsize, null));
                } else if (c == 'P') { // hero
                    hero = new GameCharacter(j * boxsize, i * boxsize, boxsize, boxsize, heroRightimg, boxsize);
                    hero.setDirection('R');
                    hero.setNextDirection('R');
                } else if (c == ' ') { // coins
                    coins.add(new GameObject(14 + (j * boxsize), 14 + (i * boxsize), 4, 4, null));
                } else if (c == 'b') { // ghosts
                    ghosts.add(new GameCharacter(j * boxsize, i * boxsize, boxsize, boxsize, ghost1img, boxsize));
                } else if (c == 'o') { // ghosts
                    ghosts.add(new GameCharacter(j * boxsize, i * boxsize, boxsize, boxsize, ghost2img, boxsize));
                } else if (c == 'p') { // ghosts
                    ghosts.add(new GameCharacter(j * boxsize, i * boxsize, boxsize, boxsize, ghost3img, boxsize));
                } else if (c == 'r') { // ghosts
                    ghosts.add(new GameCharacter(j * boxsize, i * boxsize, boxsize, boxsize, ghost4img, boxsize));
                }
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        for (GameObject wall : walls) {
            if (wall.getImage() != null) {
                g.drawImage(wall.getImage(), wall.getX(), wall.getY(), wall.getWidth(), wall.getHeight(), this);
            }
        }
        for (GameCharacter ghost : ghosts) {
            if (ghost.getImage() != null) {
                g.drawImage(ghost.getImage(), ghost.getX(), ghost.getY(), ghost.getWidth(), ghost.getHeight(), this);
            }
        }
        g.setColor(Color.white);
        for (GameObject coin : coins) {
            if (coin.getImage() != null) {
                g.drawImage(coin.getImage(), coin.getX(), coin.getY(), coin.getWidth(), coin.getHeight(), this);
            } else {
                g.fillOval(coin.getX(), coin.getY(), coin.getWidth(), coin.getHeight());
            }
        }
        if (hero != null && hero.getImage() != null) {
            g.drawImage(hero.getImage(), hero.getX(), hero.getY(), hero.getWidth(), hero.getHeight(), this);
        }

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);

        if (gameOver) {
            if (coins.isEmpty()) {
                g.setColor(Color.green);
                g.setFont(new Font("Arial", Font.BOLD, 40));
                String msg = "YOU WIN!";
                int msgWidth = g.getFontMetrics().stringWidth(msg);
                g.drawString(msg, (mycols * boxsize - msgWidth) / 2, myrows * boxsize / 2);
            } else {
                g.setColor(Color.red);
                g.setFont(new Font("Arial", Font.BOLD, 40));
                String msg = "GAME OVER";
                int msgWidth = g.getFontMetrics().stringWidth(msg);
                g.drawString(msg, (mycols * boxsize - msgWidth) / 2, myrows * boxsize / 2);
            }
            
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            String rMsg = "Press 'R' to Restart";
            int rMsgWidth = g.getFontMetrics().stringWidth(rMsg);
            g.drawString(rMsg, (mycols * boxsize - rMsgWidth) / 2, myrows * boxsize / 2 + 40);
        }
    }

    public void move() {
        if (gameOver)
            return;
            
        if (coins.isEmpty()) {
            gameOver = true;
            gameLoop.stop();
            return;
        }

        if (hero.getDirection() != hero.getNextDirection()) {
            char oldDir = hero.getDirection();
            hero.setDirection(hero.getNextDirection());
            hero.updateSpeed();
            
            hero.move();
            boolean canTurn = true;
            for (GameObject wall : walls) {
                if (hero.checkCollision(wall)) {
                    canTurn = false;
                    break;
                }
            }
            hero.revertMove();

            if (canTurn) {
                if (hero.getDirection() == 'U') hero.setImage(heroUpimg);
                else if (hero.getDirection() == 'D') hero.setImage(heroDownimg);
                else if (hero.getDirection() == 'L') hero.setImage(heroLeftimg);
                else if (hero.getDirection() == 'R') hero.setImage(heroRightimg);
            } else {
                hero.setDirection(oldDir);
                hero.updateSpeed();
            }
        }

        hero.move();
        
        // Wrap-around logic
        if (hero.getX() < -boxsize) hero.setX(mycols * boxsize);
        else if (hero.getX() > mycols * boxsize) hero.setX(-boxsize);

        for (GameObject wall : walls) {
            if (hero.checkCollision(wall)) {
                hero.revertMove();
                break;
            }
        }

        Iterator<GameObject> it = coins.iterator();
        while (it.hasNext()) {
            GameObject coin = it.next();
            if (hero.checkCollision(coin)) {
                it.remove();
                score += 10;
            }
        }

        for (GameCharacter ghost : ghosts) {
            if (hero.checkCollision(ghost)) {
                gameOver = true;
                gameLoop.stop();
                return;
            }

            ghost.move();
            
            // Wrap-around logic for ghosts
            if (ghost.getX() < -boxsize) ghost.setX(mycols * boxsize);
            else if (ghost.getX() > mycols * boxsize) ghost.setX(-boxsize);

            for (GameObject wall1 : walls) {
                if (ghost.checkCollision(wall1)) {
                    ghost.revertMove();
                    
                    // Simple logic to keep ghost moving by picking random until valid
                    char newDirection = directions[rand.nextInt(directions.length)];
                    ghost.modifyDirection(newDirection, walls);
                    break;
                }
            }
        }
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
            hero.setNextDirection('U');
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            hero.setNextDirection('D');
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            hero.setNextDirection('L');
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            hero.setNextDirection('R');
        } else if (e.getKeyCode() == KeyEvent.VK_R) {
            if (gameOver) {
                resetGame();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
