package com.peperonistudios.entities;

import java.awt.Graphics2D;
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
	

	public Enemy(double x, double y, int width, int height, int xsprite, int ysprite, double speed) {
		super(x, y, width, height, xsprite, ysprite);
		
		this.speed = speed;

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
		//enemyMovement();
		
		if(moved) {
			frames++;
			if(frames == maxFrames) {
				frames = 0;
				index++;
				if(index > maxIndex) {
					index = 0;
				}
			}
			moved = false;
		}
	}

	private void enemyMovement() {
		if (path == null || path.size() == 0) {
			Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
			Vector2i end = new Vector2i((Game.player.getX()+8)/16, (Game.player.getY()+8)/16);
			path = AStar.findPath(Game.world, start, end);
		}
		
		if (Game.rand.nextInt(100) < 50 ) followPath(path);

		if (x % 16 == 0 && y % 16 == 0) {
			if (Game.rand.nextInt(100) < 50) {
				Vector2i start = new Vector2i((this.getX()+8)/16, (this.getY()+8)/16);
				Vector2i end = new Vector2i((Game.player.getX()+8)/16, (Game.player.getY()+8)/16);
				path = AStar.findPath(Game.world, start, end);
			}
		}
	}

	protected void destroySelf () {
		Sounds.deathEffect.play();
		Game.enemies.remove(this);
		Game.entities.remove(this);
	}

	public void render(Graphics2D g2d) {
		// Descobre qual é a sprite atual com base na direção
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

    	if (spriteAtual == null) return;
		g2d.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y - this.getZ(), null);
	}
}
