package main;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class LevelUpShadow_PlayScreenRun extends JPanel implements KeyListener{ //Class

	//Variables
		String title = "Level Up Shadow";
		String press = "Press SPACE to start...";
	
	
	public LevelUpShadow_PlayScreenRun() { //Constructor
	
		setBackground(Color.white);
		addKeyListener(this);
		setFocusable(true);
	
	
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		//Title
		g.setFont(new Font("Monospaced", Font.BOLD, 70));
		g.setColor(Color.black);
		g.drawString(title, 200, 200);
		
		//Press space
		g.setFont(new Font("DialogInput", Font.BOLD + Font.ITALIC, 30));
		g.setColor(Color.black);
		g.drawString(press, 340, 450);
		
	}
	
	public void keyPressed(KeyEvent e) {
	
		if (e.getKeyCode() == KeyEvent.VK_SPACE) {
		JOptionPane.showMessageDialog(this, "TEST", "LEVEL UP SHADOW",JOptionPane.INFORMATION_MESSAGE);
		System.exit(0);
		}
	
	
	}
	
	public void keyTyped(KeyEvent e) {}
	public void keyReleased(KeyEvent e) {}
	
	public static void main(String [] args) {
	
		JFrame frame = new JFrame ("Level Up Shadow");
		LevelUpShadow_PlayScreenRun panel = new LevelUpShadow_PlayScreenRun();
		frame.add(panel, BorderLayout.CENTER);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(1000,750);
		frame.setVisible(true);
		panel.requestFocusInWindow();
	
	
	}

}//Class
