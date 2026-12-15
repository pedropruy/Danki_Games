package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;
import com.peperonistudios.world.Camera;

public class Fruit extends Collectable {

    protected int frames = 0, maxFrames = 15, index = 0, maxIndex = 4, offset = 0;

    public Fruit(int x, int y, int width, int height, BufferedImage sprite, int pontos,
				 int maskx, int masky, int maskw, int maskh) {
        super(x, y, width, height, sprite, pontos, maskx, masky, maskw, maskh);
		index = Game.rand.nextInt(4);
    }

    public void tick() {
		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index >= maxIndex) {
				index = 0;
			}
		}
		
		switch (index) {
			case 0:
				offset = 0;
				break;
		
			case 1:
				offset = 1;
				break;

			case 2:
				offset = 2;
				break;
			
			case 3:
				offset = 1;
				break;
		}
	}

	public void render(Graphics2D g2d) {
		//g2d.setColor(Color.red);
		//g2d.fillRect(this.getX() - Camera.x + maskx, this.getY() - Camera.y + masky, maskw, maskh);

		g2d.drawImage(sprite, this.getX() - Camera.x, this.getY() - Camera.y - offset, null);
    }
    
}
