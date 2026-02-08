package asteoid;

/**
 * A napvihar implementációja
 */
public class Sunstorm{
	/**
	 * Napvihar generálása a paraméterben kapott aszteroidára és szomszédaira
	 * @param a - aszteroida
	 */
	public void CreateSunstorm(Asteroid a) {
		System.out.println("Successful action(createsunstorm)");
		a.SunstormHits();
		for (Asteroid na : a.GetNeighbours()){
			na.SunstormHits();
		}

	}
}
