package com.peperonistudios.entities;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.world.Camera;

public class Power_Pallet extends Collectable {

    protected int frames = 0, maxFrames = 15, index = 0, maxIndex = 1;
	protected BufferedImage[] spritePallet;

    public Power_Pallet(int x, int y, int width, int height, BufferedImage sprite, int pontos,
                        int maskx, int masky, int maskw, int maskh) {
        super(x, y, width, height, null, pontos, maskx, masky, maskw, maskh);

        spritePallet = new BufferedImage[2];
        spritePallet[0] = Entity.BIG_COIN1;
        spritePallet[1] = Entity.BIG_COIN2;
    }

    
    public void tick() {
		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index > maxIndex) { index = 0; }
		}
    }

	public void render(Graphics2D g2d) {
		//g2d.setColor(Color.red);
		//g2d.fillRect(this.getX() - Camera.x + maskx, this.getY() - Camera.y + masky, maskw, maskh);

        BufferedImage spriteAtual = spritePallet[index];
        if(spriteAtual == null) return;
		g2d.drawImage(spriteAtual, this.getX() - Camera.x, this.getY() - Camera.y, null);
    }
    
}
