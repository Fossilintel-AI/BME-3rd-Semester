package asteoid;

import javax.swing.*;
import java.awt.*;

/**
 * Játékot megvalósító osztály
 */
public class Game {

	/**
	 * Jelzi, hogy véget ért-e már a játék
	 */
	private boolean gameOver = false;

	/**
	 * Játék elindítása
	 * @param m - map
	 */
	public void StartGame(Map m) {
		while(!gameOver) {
			RoundStart(m);
		}
	}


	/**
	 * Játék vége kezelése
	 */
	public void EndGame() {
		gameOver = true;
		JOptionPane.showMessageDialog(new Button("Ok"),  "Game over!", "Error", JOptionPane.ERROR_MESSAGE);
		View.jf.dispose();
	}

	/**
	 * Checks if there are any alive settlers on the map
	 * @param map - the method checks the settlers on this map
	 */
	public void LoseCheck(Map map) {
		map.CountAliveSettlers();
	}

	/**
	 * Egy kör elkezdése, frissíti minden grafikus objektum állapotát, minden entitásra meghívja az adott körben a végrehajtandó cselekvést
	 * @param m - map
	 */
	public void RoundStart(Map m) {
		m.UpdateViews();
		if(!gameOver) {
			m.RoundStarted();
			m.WaitForActions();
		}
	}
}
