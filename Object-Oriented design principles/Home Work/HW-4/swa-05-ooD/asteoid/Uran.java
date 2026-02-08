package asteoid;

/**
 * Urán nyersanyagot reprezentáló osztály
 */
public class Uran extends Resource {

	/**
	 * Napnak kitett számláló
	 */
	private int exposedcounter = 0;

	/**
	 * Urán számláló
	 */
	public static int count = 1;


	public Uran(){
		id = count;
		count++;
		name = "u" + id;
	}

	public Uran(String name){
		this.name = name;
	}
	@Override
	public String GetName() {
		return name;
	}

	/**
	 * Növeli az urán napnak kitettségénék számlálóját és ha eléri a 3-mat, akkor felrobbantja az aszteoridát
	 * @param asteroid - aszteroida
	 */
	@Override
	public void ExposedToSun(Asteroid asteroid) {
		this.exposedcounter++;
		System.out.println("Successful action(exposedcounterincrement)");
		if(exposedcounter>=3) {
			asteroid.AsteroidExplodes();
			System.out.println("Uran explodes on "+ asteroid.GetAsteroidName());
		}
	}


}
