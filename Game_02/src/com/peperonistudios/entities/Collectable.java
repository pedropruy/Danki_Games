package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;
import com.peperonistudios.world.Camera;

public class Collectable extends Entity {
	
    protected int pontos;

	public Collectable(int x, int y, int width, int height, BufferedImage sprite, int pontos,
                       int maskx, int masky, int maskw, int maskh) {
        super(x, y, width, height, sprite, 2, maskx, masky, maskw, maskh);

		this.pontos = pontos;
    }

	public int Get_Points() { return this.pontos; }

    public void tick() { }

	public void render(Graphics2D g2d) {
		//g2d.setColor(Color.red);
		//g2d.fillRect(this.getX() - Camera.x + maskx, this.getY() - Camera.y + masky, maskw, maskh);

		g2d.drawImage(sprite, this.getX() - Camera.x, this.getY() - Camera.y, null);
    }
}
