import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		double lv = 0.005; 
		double uv = 0.03;  //veritcal velocity
		int ballAmount = 3;
		double r = 0.05;  //radius
		int s = 0;
		int hs = 0;
		double playerPositionX = 0.5; // player
		double playerPositionY = 0.5;
		double playerSpeed = 0.01;
		double[] bx = new double[ballAmount];
		double[] bY = new double[ballAmount];
		double[] bxv = new double[ballAmount];
		double[] bYv = new double[ballAmount];
		
		for(int i = 0; i < ballAmount; i++) {
			bx[i] = Math.random();
			bY[i] = Math.random();
			bxv[i] = Math.random() * (uv - lv) + lv;
			bYv[i] = Math.random() * (uv - lv) + lv;
		}
		
		StdDraw.enableDoubleBuffering();
		
		long st = System.currentTimeMillis();
		long dt = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean c = false;
			for(int i = 0; i < ballAmount; i++) {
				
			
				bx[i] = bx[i] + bxv[i];
				bY[i] = bY[i] + bYv[i];
				if(bx[i] + r > 1 || bx[i] - r < 0) { 
					bxv[i] = -bxv[i];
				}
				if(bY[i] + r > 1 || bY[i] - r < 0) { 
					bYv[i] = -bYv[i];
				}
				for(int j = 0; j < ballAmount; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(bx[i] - bx[j], 2) + Math.pow(bY[i] - bY[j], 2));
						if(d < 2 * r) {
							bxv[i] = -bxv[i];
							bYv[i] = -bYv[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(bx[i] - playerPositionX, 2) + Math.pow(bY[i] - playerPositionY, 2));
				if(d < 2 * r) {
					c = true;
				}
			}
			
			if(c) {
				ballAmount = 3;
				for(int i = 0; i < ballAmount; i++) {
					bx[i] = Math.random();
					bY[i] = Math.random();
					bxv[i] = Math.random() * (uv - lv) + lv;
					bYv[i] = Math.random() * (uv - lv) + lv;
					s = 0;
					st = System.currentTimeMillis();
					dt = System.currentTimeMillis();
					playerPositionX = 0.5;
					playerPositionY = 0.5;
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				playerPositionY = playerPositionY + playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				playerPositionY = playerPositionY - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				playerPositionX = playerPositionX - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				playerPositionX = playerPositionX + playerSpeed;
			}
			
			if(playerPositionX > 1) {
				playerPositionX = 1;
			}
			if(playerPositionX < 0) {
				playerPositionX = 0;
			}
			if(playerPositionY > 1) {
				playerPositionY = 1;
			}
			if(playerPositionY < 0) {
				playerPositionY = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > st + 1000) {
				s++;
				if(s > hs) {
					hs = s;
				}
				st = now;
			}
			
			if(now > dt + 10000) {
				ballAmount++;
				double[] ballXnew = new double[ballAmount];
				double[] ballYnew = new double[ballAmount];
				double[] ballXVnew = new double[ballAmount];
				double[] ballYVnew = new double[ballAmount];
				for(int i = 0; i < ballAmount - 1; i++) {
					ballXnew[i] = bx[i];
					ballYnew[i] = bY[i];
					ballXVnew[i] = bxv[i];
					ballYVnew[i] = bYv[i];
				}
				ballXnew[ballAmount - 1] = Math.random();
				ballYnew[ballAmount - 1] = Math.random();
				ballXVnew[ballAmount - 1] = Math.random() * (uv - lv) + lv;
				ballYVnew[ballAmount - 1] = Math.random() * (uv - lv) + lv;
				bx = ballXnew;
				bY = ballYnew;
				bxv = ballXVnew;
				bYv = ballYVnew;
				dt = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < ballAmount; i++) {
				StdDraw.filledCircle(bx[i], bY[i], r);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerPositionX, playerPositionY, r);
			StdDraw.text(0.5, 0.1, "Score: " + s + " High Score: " + hs);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
