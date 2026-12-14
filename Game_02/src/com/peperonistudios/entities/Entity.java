package com.peperonistudios.entities;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.Comparator;

import com.peperonistudios.main.Game;

public class Entity {
	
	protected double x;
	protected double y;
	protected double z;
	protected int width;
	protected int height;
	
	protected BufferedImage sprite;
	protected int depth;

	public static BufferedImage COIN = Game.spritesheet.getSprite(112,64, 16, 16);
	public static BufferedImage BIG_COIN = Game.spritesheet.getSprite(128,64, 16, 16);
	
	public static BufferedImage CHERRY = Game.spritesheet.getSprite(96,80, 16, 16);
	public static BufferedImage STRAWBERRY = Game.spritesheet.getSprite(112,80, 16, 16);
	public static BufferedImage ORANGE = Game.spritesheet.getSprite(128,80, 16, 16);
	public static BufferedImage APPLE = Game.spritesheet.getSprite(144,80, 16, 16);
	
	public Entity(double x, double y, int width, int height, BufferedImage sprite, int depth) {
		this.x = x;
		this.y = y;
		this.z = 0;
		this.width = width;
		this.height = height;
		this.sprite = sprite;
		this.depth = depth;
	}
	
	public void setX(double newX) { this.x = newX; }

	public void setY(double newY) { this.y = newY; }

	public void setZ(double newZ) { this.z = newZ; }
	
	public int getX() { return (int)this.x; }
	
	public int getY() { return (int)this.y; }

	public int getZ() { return (int)this.z; }
	
	public int getWidth() {	return this.width; }
	
	public int getHeight() { return this.height; }
	
	public void tick() { }

	public static boolean isColliding (Entity e1, Entity e2) {
		Rectangle e1Mask = new Rectangle(e1.getX(), e1.getY(), e1.getWidth(), e1.getHeight());
		Rectangle e2Mask = new Rectangle(e2.getX(), e2.getY(), e2.getWidth(), e2.getHeight());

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
