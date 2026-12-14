package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;
import com.peperonistudios.world.Camera;

public class Collectable extends Entity {
	
    protected int pontos;

	public Collectable(int x, int y, int width, int height, BufferedImage sprite, int pontos) {
        super(x, y, width, height, sprite, 2);

		this.pontos = pontos;
    }

	public int Get_Points() { return this.pontos; }

    public void tick() { }

	public void render(Graphics2D g2d) {
		g2d.drawImage(sprite, this.getX() - Camera.x, this.getY() - Camera.y, null);
    }
}
