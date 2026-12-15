package com.peperonistudios.entities;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.Comparator;

import com.peperonistudios.main.Game;

public class Entity {
	
	protected double x;
	protected double y;
	protected int width;
	protected int height;
	
	protected BufferedImage sprite;
	protected int depth;

	public static BufferedImage COIN = Game.spritesheet.getSprite(112,64, 16, 16);
	public static BufferedImage BIG_COIN1 = Game.spritesheet.getSprite(128,64, 16, 16);
	public static BufferedImage BIG_COIN2 = Game.spritesheet.getSprite(144,64, 16, 16);
	
	public static BufferedImage CHERRY = Game.spritesheet.getSprite(96,80, 16, 16);
	public static BufferedImage STRAWBERRY = Game.spritesheet.getSprite(112,80, 16, 16);
	public static BufferedImage ORANGE = Game.spritesheet.getSprite(128,80, 16, 16);
	public static BufferedImage APPLE = Game.spritesheet.getSprite(144,80, 16, 16);
	
	protected int maskx, masky, maskw, maskh;

	public Entity(double x, double y, int width, int height, BufferedImage sprite, int depth, int maskx, int masky, int maskw, int maskh) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.sprite = sprite;
		this.depth = depth;
	
		this.maskx = maskx;
		this.masky = masky;
		this.maskw = maskw;
		this.maskh = maskh;
	}
	
	public void setMask(int maskx, int masky, int maskw, int maskh) {
		this.maskx = maskx;
		this.masky = masky;
		this.maskw = maskw;
		this.maskh = maskh;
	}
	
	public void setX(double newX) { this.x = newX; }

	public void setY(double newY) { this.y = newY; }
	
	public int getX() { return (int)this.x; }
	
	public int getY() { return (int)this.y; }
	
	public int getWidth() {	return this.width; }
	
	public int getHeight() { return this.height; }
	
	public void tick() { }

	public static boolean isColliding (Entity e1, Entity e2) {
		Rectangle e1Mask = new Rectangle(e1.getX() + e1.maskx, e1.getY() + e1.masky, e1.maskw, e1.maskh);
		Rectangle e2Mask = new Rectangle(e2.getX() + e2.maskx, e2.getY() + e2.masky, e2.maskw, e2.maskh);

		return e1Mask.intersects(e2Mask);
	}

	public static Comparator<Entity> entitySorter = new Comparator<Entity>() {
        @Override
		// Quem tem o depth maior será o último renderizado
        public int compare (Entity e0, Entity e1) {
            if (e1.depth < e0.depth) return +1;
            if (e1.depth > e0.depth) return -1;
            else return 0;
        }
    };

	public void render(Graphics2D g2d) { }
}
