package asteoid;

/**
 * Telepes és Robot közös abstract ősosztálya
 */
public abstract class Worker implements Activities{
	/**
	 * Az aszteroid, amin a worker van
	 */
	protected Asteroid asteroid;

	/**
	 * A Map
	 */
	protected Map map;

	public Worker (Map m){
		map = m;
	}

	// We must have an option to set the workers asteroid
	public abstract void SetAsteroid(Asteroid a);

	public abstract void Move(Asteroid a);

	public abstract void Drill();

	public abstract void Die();

	public abstract void ExplodedAsteroid();
	
	public void CheckIfDiedFromSunstorm() {
	}

	/**
	 * Teleportkapu használata
	 */
	public void UseTeleport(){
				Stargate s1 = asteroid.GetStargate();
				Asteroid a2 = s1.GetAsteroidPair();
				if(a2 == null) {System.out.println("Unsccessful action(useteleport) - no pair found"); return;}
				this.SetAsteroid(a2);
				a2.Accept(this);
				System.out.println("Successful action(useteleport)");
	}


}
