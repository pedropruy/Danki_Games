package com.peperonistudios.entities;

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
	
	public Player(double x, double y, int width, int height, int xsprite, int ysprite) {
		super(x, y, width, height, xsprite, ysprite);

		this.depth = 1;

		this.dir = null_dir;

		this.speed = 1.1;

		sidePlayer = new BufferedImage[2];
		for(int i = 0; i < 2; i++) 
			sidePlayer[i] = Game.spritesheet.getSprite(xsprite+(i*16), ysprite, width, height);
	}

	public void tick() {
		moved = false;
		if(right && World.isFreeCreature((int)(x + speed),this.getY(), this.getZ())) {
			moved = true;
			dir = right_dir;
			x+=speed;
		} else if (left && World.isFreeCreature((int)(x - speed),this.getY(), this.getZ())) {
			moved = true;
			dir = left_dir;
			x-=speed;
		} else if(up && World.isFreeCreature(this.getX(),(int)(y - speed), this.getZ())) {
			moved = true;
			dir = up_dir;
			y-=speed;
		} else if (down && World.isFreeCreature(this.getX(),(int)(y + speed), this.getZ())) {
			moved = true;
			dir = down_dir;
			y+=speed;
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
			Entity atual = Game.collectables.get(i);
			if (Entity.isColliding(this, atual)) {
				Game.collectables.remove(i);
				Game.entities.remove(atual);
				pontuacao += 500;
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
		Game.player = new Player(0,0,16,16,0,0);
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
		g2d.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y - this.getZ(), null);
	}
}
