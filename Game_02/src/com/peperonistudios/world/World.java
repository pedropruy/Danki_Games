package com.peperonistudios.world;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import com.peperonistudios.entities.Collectable;
import com.peperonistudios.entities.Enemy;
import com.peperonistudios.entities.Entity;
import com.peperonistudios.entities.Fruit;
import com.peperonistudios.entities.Player;
import com.peperonistudios.entities.Power_Pallet;
import com.peperonistudios.graficos.Spritesheet;
import com.peperonistudios.main.Game;

public class World {
	
	public static Tile[] tiles;
	public static int WIDTH, HEIGHT;
    public static final int TILE_SIZE = 16;
	
	public World(String path) {
		try {
			BufferedImage map = ImageIO.read(getClass().getResource(path));
			int[] pixels = new int[map.getWidth() * map.getHeight()];
			tiles = new Tile[map.getWidth() * map.getHeight()];
			WIDTH = map.getWidth();
			HEIGHT = map.getHeight();
			map.getRGB(0, 0,map.getWidth(), map.getHeight(), pixels, 0, map.getWidth());
			for(int xx = 0; xx < map.getWidth(); xx++) {
    for(int yy = 0; yy < map.getHeight(); yy++) {
        int pixelAtual = pixels[xx + (yy * map.getWidth())];

    	// Por padrão, sempre criamos o tile do chão
        tiles[xx + (yy * WIDTH)] = new FloorTile(xx * 16, yy * 16, Tile.TILE_FLOOR);

        switch(pixelAtual) {
            case 0xFF000000:
                //tiles[xx + (yy * WIDTH)] = new FloorTile(xx * 16, yy * 16, Tile.TILE_FLOOR);
                break;
            case 0xFFFFFFFF:
                tiles[xx + (yy * WIDTH)] = new WallTile(xx * 16, yy * 16, Tile.TILE_WALL);
                break;
            case 0xFF808080:
                tiles[xx + (yy * WIDTH)] = new DoorTile(xx * 16, yy * 16, Tile.TILE_DOOR);
                break;
            case 0xFFFFD800:
                // PLAYER
                Game.player.setX(xx * 16);
                Game.player.setY(yy * 16);
                break;
            case 0xFFFF006E:
                // MAGENTA GHOST
                Enemy magenta = new Enemy(xx * 16, yy * 16, 16, 16, 0,
                                     16, 1,1,1,14,14);
                Game.entities.add(magenta);
                Game.enemies.add(magenta);
                break;
            case 0xFFFF6A00:
                // ORANGE GHOST
                Enemy orange = new Enemy(xx * 16, yy * 16, 16, 16, 0,
                                     32, 1,1,1,14,14);
                Game.entities.add(orange);
                Game.enemies.add(orange);
                break;
            case 0xFFB6FF00:
                // LIME GHOST
                Enemy lime = new Enemy(xx * 16, yy * 16, 16, 16, 0,
                                     48, 1,1,1,14,14);
                Game.entities.add(lime);
                Game.enemies.add(lime);
                break;
            case 0xFF8900FF:
                // LAVENDER GHOST
                Enemy lavender = new Enemy(xx * 16, yy * 16, 16, 16, 0,
                                     64, 1,1,1,14,14);
                Game.entities.add(lavender);
                Game.enemies.add(lavender);
                break;
            case 0xFFFFF0A8:
                // COIN
                Collectable coin = new Collectable(xx*16, yy*16, 16, 16, Entity.COIN, 100,5,5,6,6);
                Game.entities.add(coin);
                Game.collectables.add(coin);
                break;
            case 0xFFE5CF6B:
                // BIG COIN
                Power_Pallet ppallet = new Power_Pallet(xx*16, yy*16, 16, 16, null, 250,3,3,10,10);
                Game.entities.add(ppallet);
                Game.collectables.add(ppallet);
                break;
            case 0xFFAF0026:
                // CHERRY
                Fruit cherry = new Fruit(xx*16, yy*16, 16, 16, Entity.CHERRY, 500,0,0,16,16);
                Game.entities.add(cherry);
                Game.collectables.add(cherry);
                break;
            case 0xFFFF7F7F:
                // STRAWBERRY
                Fruit strawberry = new Fruit(xx*16, yy*16, 16, 16, Entity.STRAWBERRY, 500,1,1,14,14);
                Game.entities.add(strawberry);
                Game.collectables.add(strawberry);
                break;
            case 0xFFFFB27F:
                // ORANGE
                Fruit oranges = new Fruit(xx*16, yy*16, 16, 16, Entity.ORANGE, 500,1,1,14,14);
                Game.entities.add(oranges);
                Game.collectables.add(oranges);
                break;
            case 0xFFFF4538:
                // APPLE
                Fruit apple = new Fruit(xx*16, yy*16, 16, 16, Entity.APPLE, 500,1,1,14,14);
                Game.entities.add(apple);
                Game.collectables.add(apple);
                break;

            default:
        		// Por padrão, sempre criamos o tile do chão
        		tiles[xx + (yy * WIDTH)] = new WallTile(xx * 16, yy * 16, Tile.TILE_FLOOR);
                break;
        }
    }
}
        boolean right = false, left = false, up = false, down = false, door = false;
		for(int xx = 0; xx < map.getWidth(); xx++) {
            for(int yy = 0; yy < map.getHeight(); yy++) {
                Tile t = tiles[xx + (yy * WIDTH)];
                if (t instanceof WallTile) {
                    // Verifica à esquerda (só se não estiver na borda esquerda)
                    if (xx > 0 && tiles[(xx-1) + (yy * WIDTH)] instanceof WallTile) 
                        left = true;
                    
                    // Verifica à direita (só se não estiver na borda direita)
                    if (xx < map.getWidth() - 1 && tiles[(xx+1) + (yy * WIDTH)] instanceof WallTile)
                        right = true;
                    
                    // Verifica acima (só se não estiver na borda superior)
                    if (yy > 0 && tiles[xx + ((yy-1) * WIDTH)] instanceof WallTile)
                        up = true;
                    
                    // Verifica abaixo (só se não estiver na borda inferior)
                    if (yy < map.getHeight() - 1 && tiles[xx + ((yy+1) * WIDTH)] instanceof WallTile)
                        down = true;

                    if (!left && right && !up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_1);
                    else if (left && right && !up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_2);
                    else if (left && !right && !up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_3);
                    else if (!left && !right && !up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_4);
                    else if (!left && !right && up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_5);
                    else if (!left && !right && up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_6);
                    else if (!left && right && !up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_7);
                    else if (left && right && !up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_8);
                    else if (left && !right && !up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_9);
                    else if (!left && right && up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_10);
                    else if (left && right && up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_11);
                    else if (left && !right && up && down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_12);
                    else if (!left && right && up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_13);
                    else if (left && right && up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_14);
                    else if (left && !right && up && !down)
                        tiles[xx + (yy * WIDTH)] = new WallTile(xx*16, yy*16, Tile.TILE_WALL_15);

                    right = false; left = false; up = false; down = false;
                }
            }
        }

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

    // Geração de mapa "automática"
    public World() {
        Game.player.setX(25*16);
        Game.player.setY(25*16);
        WIDTH = 50;
        HEIGHT = 50;
        tiles = new Tile[WIDTH*HEIGHT];
        for (int xx = 0; xx < WIDTH; xx++) {
            for (int yy = 0; yy < HEIGHT; yy++) {
                tiles[xx + yy*WIDTH] = new WallTile(xx*16, yy*16, Tile.TILE_WALL);
            }
        }

        int dir = 0;
        int xx = 25, yy = 25;
        for (int i = 0; i < 400; i++) {

            // Direita
            if (dir == 0) {
                if (xx < WIDTH) xx++;

            // Esquerda
            } else if (dir == 1) {
                if (xx > 0) xx--;

            // Baixo
            } else if (dir == 2) {
                if (yy < HEIGHT) yy++;

            // Cima
            } else if (dir == 3) {
                if (yy > 0) yy--;
            }

            if (Game.rand.nextInt(100) < 30) {
                dir = Game.rand.nextInt(4);
            }

            tiles[xx + yy*WIDTH] = new FloorTile(xx*16, yy*16, Tile.TILE_FLOOR);
        }
    }

    public static boolean isFreeCreature(int xnext, int ynext) {
        // Facilita a movimentação do Player
        int pxl_a_menos = 1;

        // Cantos superiores
        int x1 = (xnext+pxl_a_menos) / TILE_SIZE;
        int y1 = (ynext+pxl_a_menos) / TILE_SIZE;

        int x2 = (xnext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;
        int y2 = (ynext+pxl_a_menos) / TILE_SIZE;

        // Cantos inferiores
        int x3 = (xnext+pxl_a_menos) / TILE_SIZE;
        int y3 = (ynext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;

        int x4 = (xnext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;
        int y4 = (ynext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;

        if (!((tiles[x1 + (y1*World.WIDTH)] instanceof WallTile) ||
              (tiles[x2 + (y2*World.WIDTH)] instanceof WallTile) ||
              (tiles[x3 + (y3*World.WIDTH)] instanceof WallTile) ||
              (tiles[x4 + (y4*World.WIDTH)] instanceof WallTile)) &&
            !((tiles[x1 + (y1*World.WIDTH)] instanceof ObstacleTile) ||
              (tiles[x2 + (y2*World.WIDTH)] instanceof ObstacleTile) ||
              (tiles[x3 + (y3*World.WIDTH)] instanceof ObstacleTile) ||
              (tiles[x4 + (y4*World.WIDTH)] instanceof ObstacleTile)))
            return true;
        
        return false;
    }

    public static boolean isFreeProjectile(int xnext, int ynext) {
        int pxl_a_menos = 2;
        // Cantos superiores
        int x1 = (xnext+pxl_a_menos) / TILE_SIZE;
        int y1 = (ynext+pxl_a_menos) / TILE_SIZE;

        int x2 = (xnext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;
        int y2 = (ynext+pxl_a_menos) / TILE_SIZE;

        // Cantos inferiores
        int x3 = (xnext+pxl_a_menos) / TILE_SIZE;
        int y3 = (ynext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;

        int x4 = (xnext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;
        int y4 = (ynext+TILE_SIZE-1-pxl_a_menos) / TILE_SIZE;

        return !((tiles[x1 + (y1*World.WIDTH)] instanceof WallTile
             && !(tiles[x1 + (y1*World.WIDTH)] instanceof ObstacleTile)) ||
                 (tiles[x2 + (y2*World.WIDTH)] instanceof WallTile
             && !(tiles[x2 + (y2*World.WIDTH)] instanceof ObstacleTile)) ||
                 (tiles[x3 + (y3*World.WIDTH)] instanceof WallTile
             && !(tiles[x3 + (y3*World.WIDTH)] instanceof ObstacleTile)) ||
                 (tiles[x4 + (y4*World.WIDTH)] instanceof WallTile
             && !(tiles[x4 + (y4*World.WIDTH)] instanceof ObstacleTile)));
    }

    public static void restartGame (String level) {
		Game.entities.clear();
		Game.enemies.clear();
		Game.entities = new ArrayList<Entity>();
		Game.enemies = new ArrayList<Enemy>();
		Game.spritesheet = new Spritesheet("/spritesheet.png");
		Game.player = new Player(0,0,16,16,0,
                          0,1,1,14,14);
		Game.entities.add(Game.player);
        Game.world = new World("/level.png");
	}

    public static void loadLevel (String level) {
		Game.entities.clear();
		Game.enemies.clear();
		Game.entities = new ArrayList<Entity>();
		Game.enemies = new ArrayList<Enemy>();
		Game.spritesheet = new Spritesheet("/spritesheet.png");
		Game.entities.add(Game.player);
        Game.world = new World("/level.png");
	}

    public static double calculateDistance (int x1, int y1, int x2, int y2) {
		return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));		
	}

	public void render(Graphics2D g2d) {
		int xstart = Camera.x >> 4;
		int ystart = Camera.y >> 4;

		int xfinal = xstart + (Game.WIDTH >> 4) + 1;
		int yfinal = ystart + (Game.HEIGHT >> 4) + 1;

		/*if (xstart < 0) xstart = 0;
   		if (ystart < 0) ystart = 0;

    	// Impede que passemos do tamanho máximo do mapa (neste caso, usando as variáveis do próprio mapa)
    	if (xfinal >= WIDTH) xfinal = WIDTH - 1;
    	if (yfinal >= HEIGHT) yfinal = HEIGHT - 1;*/

		for (int xx = xstart; xx <= xfinal; xx++) {
			for (int yy = ystart; yy <= yfinal; yy++) {
				if (xx < 0 || yy < 0 || xx >= WIDTH || yy >= HEIGHT)
					continue;
				Tile tile = tiles[xx + (yy*WIDTH)];
				tile.render(g2d);
			}
		}
	}
}
