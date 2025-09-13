import javax.swing.JFrame;


//serves as a GUI Main window
//Extends Keyword used for inheritance,So basically, extends keyword is used to extend the functionality of the parent class to the subclass.
public class GameFrame extends JFrame {
	
	//create Constructor
	 GameFrame() {
		this.add(new GamePanel());
		this.setTitle("Snake");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		//this. pack used for jframe to set ciomponents around jfram
		this.pack();
		this.setVisible(true);
		//window to be in middle of monitor
		this.setLocationRelativeTo(null);
	}
}
