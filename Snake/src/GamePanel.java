import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import java.util.Random;
import javax.swing.JPanel;

//Actionlistner used for  key element for adding interactivity in Java applications by handling user actions.
//he main task of JPanel is to organize components, various layouts can be set in JPanel which provide better organization of components, however, it does not have a title bar.
public class GamePanel extends JPanel implements ActionListener{
	//Declase everything before constructors
	static final int SCREEN_WIDTH=600;
	static final int SCREEN_HEIGHT=600;
	//How Big Objects or items in game are
	static final int UNIT_SIZE=25;
	//Calc For Objects
	static final int GAME_UNIT=(SCREEN_WIDTH*SCREEN_HEIGHT)/UNIT_SIZE;
	//Delay for timer and game
	static final int DELAY=80;
	//Creating arrays for the cordinates of snake
	final int x[]=new int[GAME_UNIT];//x cordinates of snake
	final int y[]=new int[GAME_UNIT];
	//body parts of snake when start
	int bodyParts=6;
	//for score
	int applesEaten;
	//cordinates for the apple
	int appleX;
	int appleY;
	//Direction
	char direction='R';
	boolean running=false;
	Timer timer;
	Random random;
	
	
	
	
	
	//Construcor
	 GamePanel(){
		random= new Random();
		//size for game panel
		this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
		this.setBackground(Color.black);
		this.setFocusable(true);
		this.addKeyListener(new MyKeyAdapter());
		//after everything we want to start the game
		startGame();
	}
	
	 //Delcare all Methods
	 public void startGame() {
		newApple();
		running=true;
		//instance for timer when game starts
		timer=new Timer(DELAY, this);
		timer.start();
	}
	 
	 public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	 
	 //Draw method
	public void draw(Graphics g) {
	//Statement for when game is running
	if(running) {
		//for grid pattern used to draw lines
		for (int i = 0; i <SCREEN_HEIGHT/UNIT_SIZE; i++) {
			//position for x1,y1,x2,y2
			g.drawLine(i*UNIT_SIZE, 0, i*UNIT_SIZE, SCREEN_HEIGHT);
			g.drawLine(0, i*UNIT_SIZE, SCREEN_WIDTH, i*UNIT_SIZE);
		}
		//to draw apple
		g.setColor(Color.red);
		//Draws apple according to cordinates
		g.fillOval(appleX, appleY, UNIT_SIZE,UNIT_SIZE);
		//to draw snake head and body/it iterates throught the body parts of the snake
		for(int i=0;i<bodyParts;i++) {
			//for head of snake
			if(i==0) {
				g.setColor(Color.green);
				g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
			}//if i!=0 its the body of snake (or else)
			else {
					g.setColor(Color.yellow);			
					g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
			}
		}
		//for timer
		g.setColor(Color.red);
		g.setFont(new Font("Ink free", Font.BOLD,40));
		//used to align text on screen
		FontMetrics metrics= getFontMetrics(g.getFont());
		g.drawString("Score: " + applesEaten, (SCREEN_WIDTH-metrics.stringWidth("Score: " + applesEaten))/2,g.getFont().getSize());
	}else {
		//graphics
		gameOver(g);
	}	
}
	
	//For apples to be ingame
	public void newApple() {
		//Cordinates of new apple when method calledeg when game start, or eat apple
		appleX= random.nextInt((int)(SCREEN_WIDTH/UNIT_SIZE))* UNIT_SIZE;
		appleY= random.nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))* UNIT_SIZE;
	}
	
	//Move function
	public void Move() {
		//shift body part of snake around/ iterate through it
		for (int i = bodyParts; i>0; i--) {
			x[i]=x[i-1];
			y[i]=y[i-1];
		}
		
		switch(direction) {
		case'U':
			y[0]=y[0]-UNIT_SIZE;
			break;
		case 'D':
			y[0]=y[0]+UNIT_SIZE;
			break;
		case 'L'://for left
			x[0]=x[0]-UNIT_SIZE;
			break;
		case 'R'://for right
			x[0]=x[0]+UNIT_SIZE;
			break;
		}
	}
	
	//For the snake to grow
	public void checkApple() {
		//index of snake head and apple position
		if((x[0]==appleX)&&(y[0]==appleY)) {
			//increase body of snake
			bodyParts++;
			applesEaten++;//score
			newApple();
		}
	}
	
	//For collions
	public void checkCollisions() {
		//check to see if head hits body
		for(int i=bodyParts;i>0;i--) {
			//Means head colided with body
			if((x[0]==x[i])&&(y[0]==y[i])) {
				running=false;//Gameover
			}
		}
		//Checks if snake hits left borders 
		if(x[0]<0) {
			running=false;
		}
		//checks if snake hits right border
		if(x[0]>SCREEN_WIDTH) {
			running=false;
		}
		//Checks to see if head touches top boarder
		if(y[0]<0) {
			running=false;
		}
		//Checks to see if head touches bottom boarder
		if(y[0]>SCREEN_HEIGHT) {
			running=false;
		}
		//stop timer, if game is not running
		if(!running) {
			timer.stop();
		}
		
		
	}
	
	//to end game
	public void gameOver(Graphics g) {
		//gameover text
		g.setColor(Color.red);
		g.setFont(new Font("Ink free", Font.BOLD,75));
		//used to align text on screen
		FontMetrics metrics1= getFontMetrics(g.getFont());
		g.drawString("Game Over", (SCREEN_WIDTH-metrics1.stringWidth("Game Over"))/2,SCREEN_WIDTH/2 );
		//GAme over score
		g.setColor(Color.red);
		g.setFont(new Font("Ink free", Font.BOLD,40));
		//used to align text on screen
		FontMetrics metrics2= getFontMetrics(g.getFont());
		g.drawString("Score: " + applesEaten, (SCREEN_WIDTH-metrics2.stringWidth("Score: " + applesEaten))/2,g.getFont().getSize());
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		//This means the game running is true
		if(running){
			//We want snake to move first
			//check to see if we eat an apple
			Move();
			checkCollisions();
			checkApple();
		}
		//if game is not running
		repaint();
	}
	
	public class MyKeyAdapter extends KeyAdapter{
		@Override
		public void keyPressed(KeyEvent e) {
			//to control the snake
			switch(e.getKeyCode()) {
			case KeyEvent.VK_LEFT: //for arrow press
				//direction not right, go left
				if(direction !='R') {
					direction='L';
				}
				break;
			case KeyEvent.VK_RIGHT: //for  arrow press
				if(direction !='L') {
					direction='R';
				}
				break;	
			case KeyEvent.VK_UP: //for arrow press
				if(direction !='D') {
					direction='U';
				}
				break;	
			case KeyEvent.VK_DOWN: //for  arrow press
				if(direction !='U') {
					direction='D';
				}
				break;			
	
			}
			
		}
	}

}
