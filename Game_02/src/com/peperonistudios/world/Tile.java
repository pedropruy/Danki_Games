package com.peperonistudios.world;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;

public class Tile {

	public static BufferedImage TILE_FLOOR = Game.spritesheet.getSprite(0, 80, 16, 16);
	public static BufferedImage TILE_WALL = Game.spritesheet.getSprite(16, 80, 16, 16);
	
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

