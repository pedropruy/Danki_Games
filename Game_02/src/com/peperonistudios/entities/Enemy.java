package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;
import com.peperonistudios.main.Sounds;
import com.peperonistudios.world.AStar;
import com.peperonistudios.world.Camera;
import com.peperonistudios.world.Vector2i;
import com.peperonistudios.world.World;

public class Enemy extends Creature {

	protected BufferedImage[] sideEnemy;
	protected BufferedImage[] upEnemy;
	protected BufferedImage[] downEnemy;

	protected BufferedImage[] eyesSprites;
	protected BufferedImage[] scatterSprites;

	public boolean scatterMode = false, eyesMode = false, drawWhite = false;
	public int scatterTime = 0, scatterTimeMax = 60*10;
	public int scatterFrames = 0, scatterFramesMax = 60*4, scatterIndex = 0, scatterIndexMax = 1;
	public double normal_spd, scatter_spd, eyes_spd;	

	public Enemy(double x, double y, int width, int height, int xsprite, int ysprite, double speed,
				 int maskx, int masky, int maskw, int maskh) {
		super(x, y, width, height, xsprite, ysprite, maskx, masky, maskw, maskh);
		
		this.speed = speed;
		this.normal_spd = this.speed;
		this.scatter_spd = this.speed*1.1;
		this.eyes_spd = this.speed*2;

		this.maxFrames = 5;

		sideEnemy = new BufferedImage[2];
		upEnemy = new BufferedImage[2];
		downEnemy = new BufferedImage[2];

		for(int i = 0; i < 2; i++) {
			sideEnemy[i] = Game.spritesheet.getSprite(xsprite+(i*16), ysprite, 16, 16);
			upEnemy[i] = Game.spritesheet.getSprite(xsprite+32+(i*16), ysprite, 16, 16);
			downEnemy[i] = Game.spritesheet.getSprite(xsprite+64+(i*16), ysprite, 16, 16);
		}

		eyesSprites = new BufferedImage[4];
		for(int i = 0; i < 4; i++)
			eyesSprites[i] = Game.spritesheet.getSprite(96+(i*16), 32, 16, 16);

		scatterSprites = new BufferedImage[4];
		for(int i = 0; i < 4; i++)
			scatterSprites[i] = Game.spritesheet.getSprite(96+(i*16), 48, 16, 16);
	}

	public void tick () {
		if(scatterMode) tick_scatterMode();
		else if(eyesMode) tick_eyesMode();
		else tick_normal();
	}

	public void changeMode(String mode) {
		switch (mode) {
			case "normal":
				this.drawWhite = false;
				scatterMode = false; eyesMode = false;
				this.speed = this.normal_spd;
				break;
			case "scatter":
				this.drawWhite = false;
				scatterMode = true; eyesMode = false;
				this.speed = this.scatter_spd;
				break;
			case "eyes":
				this.drawWhite = false;
				scatterMode = false; eyesMode = true;
				this.speed = this.eyes_spd;
				break;
		
			default:
				this.drawWhite = false;
				scatterMode = false; eyesMode = false;
				this.speed = this.normal_spd;
				break;
		}

	}

	protected void tick_normal() {
		if (path == null || path.size() == 0) {
			Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
			Vector2i end = new Vector2i((Game.player.getX()+8)/16, (Game.player.getY()+8)/16);
			path = AStar.findPath(Game.world, start, end);
		}
		
		if (Game.rand.nextInt(100) < 85) followPath(path);

		if (x % 16 == 0 && y % 16 == 0) {
			if (Game.rand.nextInt(100) < 50) {
				Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
				Vector2i end = new Vector2i((Game.player.getX()+8)/16, (Game.player.getY()+8)/16);
				path = AStar.findPath(Game.world, start, end);
			}
		}

		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index > maxIndex) { index = 0; }
		}
		moved = false;
	}
	
	protected void tick_scatterMode() {
		if(!isCollidingWithPlayer()) {
			/*if (path == null || path.size() == 0) {
				Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
				Vector2i end = new Vector2i((Game.player.getX()+8)/16, (Game.player.getY()+8)/16);
				path = AStar.findPath(Game.world, start, end);
			}
			
			if (Game.rand.nextInt(100) < 85) followPath(path);

			if (x % 16 == 0 && y % 16 == 0) {
				if (Game.rand.nextInt(100) < 50) {
					Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
					Vector2i end = new Vector2i((Game.player.getX()+8)/16, (Game.player.getY()+8)/16);
					path = AStar.findPath(Game.world, start, end);
				}
			}*/
		} else { changeMode("eyes"); }

		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index > maxIndex) { index = 0; }
		}
		moved = false;

		// Tempo máximo do modo
		scatterTime++;
		if (scatterTime >= scatterTimeMax*0.65) {
			if (scatterTime % 15 == 0) drawWhite = !drawWhite;
		}
		if (scatterTime == scatterTimeMax) {
			scatterTime = 0;
			changeMode("normal");
		}
	}
	
	protected void tick_eyesMode() {
		if (path == null || path.size() == 0) { changeMode("normal"); }
		
		followPath(path);	

		if (x % 16 == 0 && y % 16 == 0) {
			Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
			Vector2i end = new Vector2i((World.WIDTH/2), (World.HEIGHT/2));
			path = AStar.findPath(Game.world, start, end);
		}
	}

	public boolean isCollidingWithPlayer() {
		Rectangle enemyCurrent = new Rectangle(this.getX() + maskx, this.getY() + masky, maskw, maskh);
		Rectangle player = new Rectangle(Game.player.getX(), Game.player.getY(), 16, 16);

		return enemyCurrent.intersects(player);
	}

	protected void destroySelf () {
		Sounds.deathEffect.play();
		Game.enemies.remove(this);
		Game.entities.remove(this);
	}

	public void render(Graphics2D g2d) {
		// Descobre qual é a sprite atual com base na direção
    	BufferedImage spriteAtual = null;
    	if(scatterMode) spriteAtual = render_scatterMode();
		else if(eyesMode) spriteAtual = render_eyesMode();
		else spriteAtual = render_normal();

    	if (spriteAtual == null) return;

		//g2d.setColor(Color.red);
		//g2d.fillRect(this.getX() - Camera.x + maskx, this.getY() - Camera.y + masky, maskw, maskh);

		g2d.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y, null);
	}

	protected  BufferedImage render_normal() {
		BufferedImage spriteAtual = null;
		if (dir == right_dir) {
			// Forma de inverter a imagem horizontalmente
			spriteAtual = sideEnemy[index];
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
    		tx.translate(-spriteAtual.getWidth(), 0);
    
    		AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
			spriteAtual = op.filter(spriteAtual, null);
		} else if (dir == left_dir) {
			spriteAtual = sideEnemy[index];
		}else if (dir == up_dir) {
			spriteAtual = upEnemy[index];
		} else if (dir == down_dir) {
			spriteAtual = downEnemy[index];
		}
		return spriteAtual;
	}

	protected BufferedImage render_scatterMode() {
		BufferedImage spriteAtual = null;
    	if (this.drawWhite) { spriteAtual = scatterSprites[index+2]; }
		else { spriteAtual = scatterSprites[index]; }
		return spriteAtual;
	}

	protected BufferedImage render_eyesMode() {
		BufferedImage spriteAtual = null;
		if (dir == right_dir) {
			spriteAtual = eyesSprites[1];
		} else if (dir == left_dir) {
			spriteAtual = eyesSprites[0];
		}else if (dir == up_dir) {
			spriteAtual = eyesSprites[2];
		} else if (dir == down_dir) {
			spriteAtual = eyesSprites[3];
		}
		return spriteAtual;
	}
}