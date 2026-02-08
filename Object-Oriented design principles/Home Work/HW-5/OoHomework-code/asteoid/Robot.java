package asteoid;

/**
 * Robotokat megvalósító osztály
 */
public class Robot extends Worker {


	/**
	 * Megfelelő Robot nevek teszteléshez, így egyértelműen beazonosíthatóak a függvényhívások
	 */
	private  int id = 0;
	/**
	 * Robot számláló
	 */
	public static int count = 1;

	/**
	 * A robot grafikus megjelenítést segítí
	 */
	public GRobot GRob;

	public Robot(Map m){
		super(m);
		id = count;
		count++;
		String name = "r" + id;
	}

	@Override
	public void SetAsteroid(Asteroid a) {
		asteroid = a;
	}

	/**
	 * This method is used if the workers are moving between asteroids.
	 * @param a - The asteroid the workers wants to move to.
	 */
	@Override
	public void Move(Asteroid a) {
		if(asteroid.IsNeighbour(a)) {
			asteroid.Remove(this);
			a.Accept(this);
			SetAsteroid(a);
			System.out.println("Successful action(move)");
		}
		else System.out.println("Unsuccessful action(move)");
	}

	/**
	 * Frissíti a robot grafikáját
	 */
	public void UpdateView() {
		GRob.UpdateWhenMoved(asteroid.GAst.getX(), asteroid.GAst.GetY());
	}

	/**
	 * Method used for drilling.
	 */
	@Override
	public void Drill() {
		asteroid.GetDrilled();
	}

	/**
	 * This method is called when a robot is destroyed. E.g. sunstorm hits a robot.
	 */
	@Override
	public void Die() {
		map.RemoveRobot(this);
		GRob.UpdateWhenDied();
	}

	/**
	 * This method is called when robot makes an action.
	 */
	public void AIMove() {
		if (asteroid.GetLayer() != 0){
			this.Drill();
		}else{
			this.Move(asteroid.GetRandomNeighbour());
		}
	}

	@Override
	public void ExplodedAsteroid() {
		Asteroid rndAsteroid = asteroid.GetRandomNeighbour();
		rndAsteroid.Accept(this);
		SetAsteroid(rndAsteroid);

	}
}
