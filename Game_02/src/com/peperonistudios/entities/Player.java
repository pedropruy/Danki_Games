package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import com.peperonistudios.graficos.Spritesheet;
import com.peperonistudios.main.Game;
import com.peperonistudios.world.Camera;
import com.peperonistudios.world.World;

public class Player extends Creature {
	
	public boolean right, up, down, left;
	public int null_dir = -1;
	public BufferedImage nullPlayer = Game.spritesheet.getSprite(0, 0, 16, 16);
	public BufferedImage[] sidePlayer;

	public static int pontuacao = 0;
	
	public Player(double x, double y, int width, int height, int xsprite, int ysprite,
				  int maskx, int masky, int maskw, int maskh) {
		super(x, y, width, height, xsprite, ysprite, maskx, masky, maskw, maskh);

		this.depth = 1;

		this.maxFrames = 4;
		this.maxIndex = 2;

		this.dir = null_dir;

		this.speed = 1.1;

		sidePlayer = new BufferedImage[3];
		for(int i = 0; i < 3; i++) 
			sidePlayer[i] = Game.spritesheet.getSprite(xsprite+(i*16), ysprite, width, height);
	}

	public void tick() {
		moved = false;

		if(dir == right_dir && World.isFreeCreature((int)(x + speed),this.getY())) {
			moved = true;
			x+=speed;
		} else if (dir == left_dir && World.isFreeCreature((int)(x - speed),this.getY())) {
			moved = true;
			x-=speed;
		} else if(dir == up_dir && World.isFreeCreature(this.getX(),(int)(y - speed))) {
			moved = true;
			y-=speed;
		} else if (dir == down_dir && World.isFreeCreature(this.getX(),(int)(y + speed))) {
			moved = true;
			y+=speed;
		}

		if(right && World.isFreeCreature((int)(x + speed),this.getY())) {
			dir = right_dir;
		} else if (left && World.isFreeCreature((int)(x - speed),this.getY())) {
			dir = left_dir;
		} else if(up && World.isFreeCreature(this.getX(),(int)(y - speed))) {
			dir = up_dir;
		} else if (down && World.isFreeCreature(this.getX(),(int)(y + speed))) {
			dir = down_dir;
		}

		if(moved) {
			frames++;
			if(frames == maxFrames) {
				frames = 0;
				index++;
				if(index > maxIndex) { index = 0; }
			}
		}

		checkCollisionItems();
	}

	public void checkCollisionItems () {
		for (int i = 0; i < Game.collectables.size(); i++) {
			Collectable atual = Game.collectables.get(i);
			if (Entity.isColliding(this, atual)) {
				Game.collectables.remove(i);
				Game.entities.remove(atual);
				pontuacao += atual.Get_Points();
				if (atual instanceof Power_Pallet) {
					// Change all ghosts to scatter
					for (int j = 0; j < Game.enemies.size(); j++) {
						Enemy e = Game.enemies.get(j);
						e.scatterTime = 0;
						if (!e.scatterMode && !e.eyesMode)
							e.changeMode("scatter");
					}
				}
				return;
			}
		}
	}

	protected void destroySelf () {
		Game.entities.clear();
		Game.enemies.clear();
		Game.entities = new ArrayList<Entity>();
		Game.enemies = new ArrayList<Enemy>();
		Game.spritesheet = new Spritesheet("/spritesheet.png");
		Game.player = new Player(0,0,16,16,0,
						  0,1,1,14,14);
		Game.entities.add(Game.player);
		Game.world = new World("/level.png");
	}

	public void render(Graphics2D g2d) {
		// Descobre qual é a sprite atual com base na direção
    	BufferedImage spriteAtual = null;
		if (dir == null_dir) {
			spriteAtual = nullPlayer;
		} else if (dir == right_dir) {
			spriteAtual = sidePlayer[index];
		} else if (dir == left_dir) {
			// Forma de inverter o sprite horizontalmente
			spriteAtual = sidePlayer[index];
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
    		tx.translate(-spriteAtual.getWidth(), 0);
    
    		AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			spriteAtual = op.filter(spriteAtual, null);
		}else if (dir == up_dir) {
			// Rotaciona -90 graus em torno do centro do sprite
			spriteAtual = sidePlayer[index];
			double radianos = Math.toRadians(-90);
			AffineTransform tx = AffineTransform.getRotateInstance(radianos, spriteAtual.getWidth() / 2.0, spriteAtual.getHeight() / 2.0);

			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			spriteAtual = op.filter(spriteAtual, null);

		} else if (dir == down_dir) {
			// Rotaciona +90 graus em torno do centro do sprite
			spriteAtual = sidePlayer[index];
			double radianos = Math.toRadians(90);
			AffineTransform tx = AffineTransform.getRotateInstance(radianos, spriteAtual.getWidth() / 2.0, spriteAtual.getHeight() / 2.0);

			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			spriteAtual = op.filter(spriteAtual, null);
		}

    	if (spriteAtual == null) return;
		
		//g2d.setColor(Color.red);
		//g2d.fillRect(this.getX() - Camera.x + maskx, this.getY() - Camera.y + masky, maskw, maskh);

		g2d.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y, null);
	}
}
