package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import java.util.List;

import com.peperonistudios.main.Game;
import com.peperonistudios.world.Camera;
import com.peperonistudios.world.Vector2i;
import com.peperonistudios.world.Node;

public class Creature extends Entity{

	public int right_dir = 0, left_dir = 1, up_dir = 2, down_dir = 3;
	public int dir = down_dir;

	protected List<Node> path;
	public double speed = 1;

    protected int frames = 0, maxFrames = 15, index = 0, maxIndex = 1;
	protected boolean moved = false;
	protected BufferedImage[] spriteCreature;

    public Creature(double x, double y, int width, int height, int xsprite, int ysprite, int maskx, int masky, int maskw, int maskh) {
		super(x, y, width, height, null, 0, maskx, masky, maskw, maskh);

		spriteCreature = new BufferedImage[2];
		spriteCreature[0] = Game.spritesheet.getSprite(xsprite, ysprite, 16, 16);
		spriteCreature[1] = Game.spritesheet.getSprite(xsprite+16, ysprite, 16, 16);
    }

	public static double calculateDistance (Entity e1, Entity e2) {
		int x1 = e1.getX(), y1 = e1.getY();
		int x2 = e2.getX(), y2 = e2.getY();
		return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));		
	}

	public static double calculateDistance (int x1, int y1, Entity e2) {
		int x2 = e2.getX(), y2 = e2.getY();
		return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));		
	}

	protected void destroySelf () { }

	public void followPath(List<Node> path) {
    	if (path != null && path.size() > 0) {
        	Vector2i target = path.get(path.size() - 1).tile;

	        if (x < target.x*16) {
        	    x += speed;
            	dir = right_dir;
                moved = true;
	        } else if (x > target.x*16) {
        	    x -= speed;
            	dir = left_dir;
                moved = true;
    	    } else if (y < target.y*16) {
            	y += speed;
                dir = down_dir;
	            moved = true;
        	} else if (y > target.y*16) {
                y -= speed;
            	dir = up_dir;
        	    moved = true;
	        }

			// Arredonda a coordenada para retirar a parte decimal
    	    if (Math.abs(x - target.x*16) < speed && Math.abs(y - target.y*16) < speed) {
        	    x = target.x*16; 
            	y = target.y*16;
            	path.remove(path.size() - 1);
        	}
    	}
	}
    
    public void render(Graphics2D g2d) {
		// Hitbox
        /*g2d.setColor(Color.BLUE);
        g2d.fillRect(this.getX() - Camera.x, this.getY() - Camera.y, 16, 16);*/

		// Descobre qual é a sprite atual com base na direção
    	BufferedImage spriteAtual = spriteCreature[index];

    	// Caso não tiver levado dano, desenha normalmente
        g2d.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y, null);
    }
}
