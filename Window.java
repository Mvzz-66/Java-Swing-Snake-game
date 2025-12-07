import javax.swing.*;

public class Window {
    private JFrame jFrame;

    public Window(Pannel pannel){
        jFrame = new JFrame("Bouncing Simulation");
        jFrame.add(pannel);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setSize(1050, 730);
        jFrame.setVisible(true);
        jFrame.setLocationRelativeTo(null);
    }
}
