package com.peperonistudios.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.main.Game;
import com.peperonistudios.world.Camera;

public class Particle extends Entity {

    public int lifeTime = 15, curLife = 0;

    public int spd = 1;
    public double dx = 0, dy = 0;

    public Particle(int x, int y, int width, int height, BufferedImage sprite, int depth, int maskx, int masky,
            int maskw, int maskh) {
        super(x, y, width, height, sprite, depth, maskx, masky, maskw, maskh);

        dx = Game.rand.nextGaussian();
        dy = Game.rand.nextGaussian();
    }

    public void tick() {
        x += spd*dx;
        y += spd*dy;

        curLife++;
        if (lifeTime == curLife)
            Game.entities.remove(this);

    }

	public void render(Graphics2D g2d) {
        g2d.setColor(Color.RED);
        g2d.fillRect(this.getX() - Camera.x, this.getY() - Camera.y, width, height);
    }

}
