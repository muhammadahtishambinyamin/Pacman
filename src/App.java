import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame();
        int myrows = 21;
        int mycols = 19;
        int boxsize = 32;
        frame.setSize(myrows * boxsize, mycols * boxsize);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setTitle("Pacman Game");

        Pacman MyPacman = new Pacman();
        frame.add(MyPacman);
        frame.pack();
        MyPacman.requestFocusInWindow();
        frame.setVisible(true);
    }
}
