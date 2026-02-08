package asteoid;

/**
 * Nyersanyagok közös abstract ősosztálya
 */
public abstract class Resource {

	/**
	 * A nyersanyag azonosítója
	 */
	protected int id;

	/**
	 * A nyersanyag neve
	 */
	protected String name;

	/**
	 * Megvizsgálja hogy a paraméterben kapott nyersanyag típusa megegyezik-e a hívó nyersanyagával
	 * @param r - nyersanyag
	 * @return
	 */
	public boolean Equals(Resource r) {
		return (r.getClass() == this.getClass());
	}


	/**
	 * Napnak van kitéve a nyersanyag
	 * @param a - aszteroida
	 */
	public void ExposedToSun(Asteroid a) {
	}


	/**
	 * Visszaadja a nyersanyag nevét
	 * @return - nyersanyag neve
	 */
	public String GetName() {
		return "";
	}
}
