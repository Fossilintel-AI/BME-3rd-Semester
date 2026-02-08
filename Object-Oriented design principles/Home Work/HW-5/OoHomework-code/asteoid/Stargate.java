package asteoid;

/**
 * A teleportkaput implementáló osztály
 */
public class Stargate {

	/**
	 * A teleportkapu párja
	 */
	private Stargate pair;
	/**
	 * Aszteroida, amin a teleportkapu van
	 */
	private Asteroid asteroid;

	/**
	 * A grafikus megjelenítést segítő attribútum
	 */
	public GStargate gstar;

	/**
	 *  megfelelő Stargate nevek teszteléshez, így egyértelműen beazonosíthatóak a függvényhívások
	 */
	private  int id = 0;
	public static int count = 1;
	private  String name;

	public Stargate(){
		id = count;
		count++;
		name = "sg" + id;
	}


	/**
	 * A teleport eltárolt párját adja vissza
	 */
	public Asteroid GetAsteroidPair() {
		return pair.GetAsteroid();
	}
	

	/**
	 * A teleport eltárolt aszteroidáját adja vissza, azt az aszteroidát amin épp van
	 */
	public Asteroid GetAsteroid() {
		return asteroid;
	}


	/**
	 * A teleport nevét adja meg, a parancsok kiírásánál kell, hogy átlátható legyen
	 */
	public String GetStargateName(){
		return name;
	}


	/**
	 * Beállítja a paraméterül kapott teleportot a teleport párjának
	 */
	public void SetPair(Stargate sg) {
		pair = sg;
	}


	/**
	 * Beállítja a paraméterül kapott aszteroidát a teleport aszteroidájának, amin épp tartózkodik
	 */
	public void SetAsteroid(Asteroid a) {
		asteroid = a;
	}

	/**
	 * A napvihar éri az aszteroidát és ezért "megbolondul" és egy szomszédos aszteroidára áthelyeződik
	 */
	public void HitBySunstorm(){
		Asteroid newA = this.asteroid.GetRandomNeighbour();
		if(newA != null){

			this.asteroid = newA;
			this.asteroid.StargatePlaced(this);
			gstar.UpdateWhenSunstormHits(asteroid.GAst.getX(), asteroid.GAst.getY());
		}
	}


	/**
	 * 	Kirajzoláshoz szükséges update
	 */
	public void Update() {
		gstar.Update();
	}
}
