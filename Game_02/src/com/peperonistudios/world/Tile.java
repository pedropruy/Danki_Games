package com.peperonistudios.world;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;

public class Tile {

	public static BufferedImage TILE_FLOOR = Game.spritesheet.getSprite(0, 80, 16, 16);

	public static BufferedImage TILE_WALL = Game.spritesheet.getSprite(16, 80, 16, 16);
	public static BufferedImage TILE_WALL_1 = Game.spritesheet.getSprite(32, 80, 16, 16);
	public static BufferedImage TILE_WALL_2 = Game.spritesheet.getSprite(48, 80, 16, 16);
	public static BufferedImage TILE_WALL_3 = Game.spritesheet.getSprite(64, 80, 16, 16);
	public static BufferedImage TILE_WALL_4 = Game.spritesheet.getSprite(16, 96, 16, 16);
	public static BufferedImage TILE_WALL_5 = Game.spritesheet.getSprite(16, 112, 16, 16);
	public static BufferedImage TILE_WALL_6 = Game.spritesheet.getSprite(16, 128, 16, 16);
	public static BufferedImage TILE_WALL_7 = Game.spritesheet.getSprite(32, 96, 16, 16);
	public static BufferedImage TILE_WALL_8 = Game.spritesheet.getSprite(48, 96, 16, 16);
	public static BufferedImage TILE_WALL_9 = Game.spritesheet.getSprite(64, 96, 16, 16);
	public static BufferedImage TILE_WALL_10 = Game.spritesheet.getSprite(32, 112, 16, 16);
	public static BufferedImage TILE_WALL_11 = Game.spritesheet.getSprite(48, 112, 16, 16);
	public static BufferedImage TILE_WALL_12 = Game.spritesheet.getSprite(64, 112, 16, 16);
	public static BufferedImage TILE_WALL_13 = Game.spritesheet.getSprite(32, 128, 16, 16);
	public static BufferedImage TILE_WALL_14 = Game.spritesheet.getSprite(48, 128, 16, 16);
	public static BufferedImage TILE_WALL_15 = Game.spritesheet.getSprite(64, 128, 16, 16);
	
	public static BufferedImage TILE_DOOR = Game.spritesheet.getSprite(48, 144, 16, 16);
	
	private BufferedImage sprite;
	private int x,y;
	
	public Tile(int x, int y, BufferedImage sprite) {
		this.x = x;
		this.y = y;
		this.sprite = sprite;
	}
	
	public void render(Graphics2D g2d) {
		g2d.drawImage(sprite,x - Camera.x,y - Camera.y,null);
	}
}

