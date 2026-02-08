package asteoid;

/**
 * A vízjég nyersanyag implementációja
 */
public class Ice extends Resource {

	/**
	 * Vízjég számláló
	 */
	public static int count = 1;

	/**
	 * Konstruktor
	 */
	public Ice(){
		id = count;
		count++;
		name = "ic" + id;
	}


	@Override
	public String GetName() {
		return name;
	}
	/**
	 * If ice is exposed to sun, it melts and disappears
	 * @param asteroid - the asteroid containing the ice
	 */
	public void ExposedToSun(Asteroid asteroid) {
		asteroid.RemoveResource();
		System.out.println("Ice melts on " + asteroid.GetAsteroidName());
	}
}
