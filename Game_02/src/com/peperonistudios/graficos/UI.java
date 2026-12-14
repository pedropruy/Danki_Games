package com.peperonistudios.graficos;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.peperonistudios.entities.Player;
import com.peperonistudios.main.Game;

public class UI {

	private static BufferedImage playerHealthy = Game.spritesheet.getSprite(128, 32, 16, 16);
	private static BufferedImage playerDamaged = Game.spritesheet.getSprite(144, 32, 16, 16);
   
    private static BufferedImage deathSkull = Game.spritesheet.getSprite(128, 80, 16, 16);

    private final static int offsetUI = 3;

	public static BufferedImage minimap = null;
    public static boolean showMinimap = false;
    public static int[] minimapPixels;

    private final int widthBox = Game.WIDTH - (offsetUI*2), heightBox = 40;
    private final int xBox = offsetUI, yBox = Game.HEIGHT - offsetUI - heightBox;
    private final int xMsg = xBox + 7, yMsg = yBox + 16;
    public static String currentDialogue = "";
    private static String[] currentLine;
    public static int curIndex = 0, lineIndex = 0, time = 0, maxTime = 1;

	public static boolean showMsgGameOver = false, loopBackGameOver = true;
	public static int framesMsgGameOver = 0, maxFramesMsgGameOver = 25;
	public static int framesBackGameOver = 0, maxFramesBackGameOver = 60;

    private static Lightmap lightmap = null;

    public void createLightmap(String path) {
        lightmap = new Lightmap(path);
    }

    public void tick() {
        /*switch (Game.gameState) {        
            case "Dialogue":
                if (curIndex < currentLine[lineIndex].length()) {
                    time++;
                    if (time >= maxTime) {
                        time = 0;
                        curIndex++;
                        // Som de digitação
                    }
                } else {
                    if (lineIndex < currentLine.length-1) {
                        time++;
                        if (time >= maxTime) {
                            time = 0;
                            curIndex = 0;
                            lineIndex++;
                        }
                    }
                }
                break;
            
            case "Normal":
                break;

            case "GameOver":
                framesMsgGameOver++;
                if (framesMsgGameOver == maxFramesMsgGameOver) {
                    framesMsgGameOver = 0;
                    if (showMsgGameOver) {
                        showMsgGameOver = false;
                    } else { showMsgGameOver = true; }
                }

                if (loopBackGameOver) {
                    framesBackGameOver++;
                    if (framesBackGameOver == maxFramesBackGameOver)
                        loopBackGameOver = false;
                } else {
                    if (framesBackGameOver > 0)
                        framesBackGameOver--;
                    else {
                        framesBackGameOver = 0;
                        loopBackGameOver = true;
                    }
                }
                break;
        }*/
    }

    public static void newDialogue(String text) {
        currentDialogue = text;
        currentLine = text.split("\n");
        curIndex = 0;
        lineIndex = 0;
        time = 0;
    }

    public static void endDialogue() {
        currentDialogue = "";
        currentLine = null;
        curIndex = 0;
        lineIndex = 0;
        time = 0;
    }

    public void drawDialogueScreen(Graphics2D g2d, String text) {
        String[] lines = currentLine;

        if (text == null || lines == null || lines.length == 0) return;

        // Dialogue box
        g2d.setColor(new Color(0, 0, 0, 200));
        g2d.fillRoundRect(xBox, yBox,
                          widthBox, heightBox, 15, 15);
        /*g2d.setColor(new Color(255, 255, 255, 255));
        g2d.setStroke(new BasicStroke(1));
        g2d.drawRoundRect(xBox+2, yBox+2, widthBox-4, heightBox-5, 13, 13);*/

        // Dialogue text
        g2d.setFont(Game.arial);
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < lines.length; i++) {
            if (lines[i] == null) continue;
            
            if (i < lineIndex) {
                g2d.drawString(currentLine[i], xMsg, yMsg + (i * 12));
            } 
            else if (i == lineIndex) {
                // Isso é uma trava de segurança para nuncar travar a substring
                int safeIndex = Math.min(curIndex, currentLine[i].length());
                g2d.drawString(currentLine[i].substring(0, safeIndex), xMsg, yMsg + (i * 16));
            }
        }
    }

    public void drawPlayerHUD (Graphics2D g2d) {
        if (lightmap != null) lightmap.applyLight();

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("arial", Font.BOLD, 10));
        g2d.drawString("Pontuação: "+Player.pontuacao, 2, 10);

    }

    public void drawGameOver(Graphics2D g2d) {
        g2d.setColor(new Color((framesBackGameOver/2)*6,0,0,150));
        g2d.fillRect(0, 0, Game.WIDTH, Game.HEIGHT);

        g2d.drawImage(deathSkull, 57, 98, null);
        g2d.drawImage(deathSkull, Game.WIDTH-55-16, 98, null);

        g2d.setFont(Game.kiwi);
        g2d.setColor(Color.RED);
        g2d.drawString("GAME OVER!", 80, 110);

        g2d.setColor(Color.WHITE);
        g2d.setFont(Game.hearts);
        if (showMsgGameOver)
            g2d.drawString("> Pressione enter para reiniciar <", 17, 127);
    }

    public void render(Graphics2D g2d) {
        drawPlayerHUD(g2d);

        /*switch (Game.gameState) {
            case "Menu":
                drawPlayerHUD(g2d);
                break;
            
            case "Cutscene":
                
                break;
        
            case "Dialogue":
                drawPlayerHUD(g2d);
                drawDialogueScreen(g2d, currentDialogue);
                break;
            
            case "Normal":
                drawPlayerHUD(g2d);
                break;

            case "GameOver":
                drawGameOver(g2d);
                break;
        }*/
    }
}
