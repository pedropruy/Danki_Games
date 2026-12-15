package com.peperonistudios.main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

import com.peperonistudios.entities.Entity;
import com.peperonistudios.entities.Collectable;
import com.peperonistudios.entities.Enemy;
import com.peperonistudios.entities.Player;
import com.peperonistudios.graficos.Spritesheet;
import com.peperonistudios.graficos.UI;
import com.peperonistudios.world.World;

public class Game extends Canvas implements Runnable, KeyListener, MouseListener {
	/* jar --create --file=out/Game.jar --main-class=com.peperonistudios.main.Game -C bin . */

	private static final long serialVersionUID = 1L;
	public static JFrame frame;
	private  Thread thread;
	private boolean isRunning = true;
	public static final int WIDTH = 240;
	public static final int HEIGHT = 240;
	public static final int SCALE = 2;
	
	private BufferedImage image;
	
	public static List<Entity> entities;
	public static List<Enemy> enemies;
	public static List<Collectable> collectables;
	public static Spritesheet spritesheet;
	
	public static World world;
	
	public static Player player;
	public static boolean playerAction = true;

	public static Random rand;

	public static UI ui;
	public Sound sound;
	public InputStream k_stream = ClassLoader.getSystemClassLoader().getResourceAsStream("KiwiSoda.ttf");
	public static Font kiwi;
	public InputStream h_stream = ClassLoader.getSystemClassLoader().getResourceAsStream("rainyhearts.ttf");
	public static Font hearts;
	public InputStream a_stream = ClassLoader.getSystemClassLoader().getResourceAsStream("PIXEARG_.ttf");
	public static Font arial;

	public static int[] screenPixels;

	// Menu, Normal, GameOver, Cutscene, Dialogue
	//public static String gameState = "Menu";
	//private static boolean restartGame = false;
	
	public Game() {
		rand = new Random();
		addKeyListener(this);
		addMouseListener(this);
		setPreferredSize(new Dimension(WIDTH*SCALE, HEIGHT*SCALE));
		initFrame();
		image = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB);

		//Inicializando objetos
		screenPixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
		
		entities = new ArrayList<Entity>();
		enemies = new ArrayList<Enemy>();
		collectables = new ArrayList<Collectable>();

		spritesheet = new Spritesheet("/spritesheet.png");
		player = new Player(0,0,16,16,0,
			         0,1,1,14,14);
		entities.add(player);

		try {
			kiwi = Font.createFont(Font.TRUETYPE_FONT, k_stream).deriveFont(16f);
			hearts = Font.createFont(Font.TRUETYPE_FONT, h_stream).deriveFont(16f);
			arial = Font.createFont(Font.TRUETYPE_FONT, a_stream).deriveFont(8f);
		} catch (FontFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		world = new World("/level.png");

		ui = new UI();
		//ui.createLightmap("/lightmap.png");
    
		//Sounds.musicBackground.loop();
	}
	
	public void initFrame() {
		frame = new JFrame("Pac-Man");
		frame.add(this);
		frame.setResizable(false);
		frame.pack();

		// Icone de Janela
		Image image = null;
		try {
			image = ImageIO.read(getClass().getResource("/icon.png"));
		} catch (IOException e) { e.printStackTrace(); }
		frame.setIconImage(image);

		frame.setAlwaysOnTop(true);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	
    public synchronized void start() {
		thread = new Thread(this);
		isRunning = true;
		thread.start();
	}
	
    public synchronized void stop() {
    	isRunning = false;
		try {
			thread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
    
    
	public static void main(String args[]) {
		Game game = new Game();
		game.start();
	}
	
	public void tick() {
		ui.tick();

		for (int i = 0; i < entities.size(); i++) {
			entities.get(i).tick();
		}
	}
	
	public void render() {
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		Graphics2D g2d = (Graphics2D) image.getGraphics();
		ui.render(g2d);
		g2d.setColor(Color.BLACK);
		g2d.fillRect(0, 0,WIDTH,HEIGHT);

		world.render(g2d);

		Collections.sort(entities,Entity.entitySorter);
		for (int i = 0; i < entities.size(); i++) {
			entities.get(i).render(g2d);
		}

		ui.render(g2d);
			
		g2d.dispose();
		g2d = (Graphics2D) bs.getDrawGraphics();
		g2d.drawImage(image, 0, 0, WIDTH*SCALE, HEIGHT*SCALE, null);

		bs.show();
	}
	
	public void run() {
		requestFocus();
		long lastTime = System.nanoTime();
		double amountOfTicks = 60.0;
		double ns = 1000000000/amountOfTicks;
		double delta = 0;
		int frames = 0;
		double timer = System.currentTimeMillis();
		while(isRunning) {
			long now = System.nanoTime();
			delta+= (now - lastTime)/ ns;
			lastTime = now;
			if(delta >= 1) {
				tick();
				render();
				frames++;
				delta--;
			}
			if(System.currentTimeMillis() - timer >= 1000) {
				System.out.println("FPS: "+ frames);
				frames = 0;
				timer+=1000;
			}	
		}
		stop();
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_RIGHT ||
			e.getKeyCode() == KeyEvent.VK_D) {
			player.right = true;
		}else if(e.getKeyCode() == KeyEvent.VK_LEFT ||
			e.getKeyCode() == KeyEvent.VK_A) {
			player.left = true;
		}
		
		if(e.getKeyCode() == KeyEvent.VK_UP ||
				e.getKeyCode() == KeyEvent.VK_W) {
			player.up = true;

		}else if (e.getKeyCode() == KeyEvent.VK_DOWN ||
				e.getKeyCode() == KeyEvent.VK_S) {
			player.down = true;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_RIGHT ||
			e.getKeyCode() == KeyEvent.VK_D) {
			player.right = false;
		}else if(e.getKeyCode() == KeyEvent.VK_LEFT ||
			e.getKeyCode() == KeyEvent.VK_A) {
			player.left = false;
		}
			
		if(e.getKeyCode() == KeyEvent.VK_UP ||
			e.getKeyCode() == KeyEvent.VK_W) {
			player.up = false;
		}else if (e.getKeyCode() == KeyEvent.VK_DOWN ||
				e.getKeyCode() == KeyEvent.VK_S) {
			player.down = false;
		}
	}


	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
	}


	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
	}


	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
	}


	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
	}


	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
	}
	
}
