package asteoid;

import java.util.ArrayList;
import java.util.Random;

/**
 * Játék pályályát megvalósító osztály
 */
public class Map {

	/**
	 * Az aszteroidákat tároló lista
	 */
	private ArrayList<Asteroid> asteroids = new ArrayList<>();
	/**
	 * A telepeseket tároló lista
	 */
	private ArrayList<Settler> settlers = new ArrayList<>();
	private ArrayList<Robot> robots = new ArrayList<>();
	private ArrayList<UFO> ufos = new ArrayList<>();

	private final int neighbourNumber = 4;
	private Game game;

	public Map(Game g){
		game = g;
	}

	/**
	 * Egy körben történő nem a játékos által kezelt dolgok kezelése
	 */
	public void RoundStarted() {

		Sunstorm st = new Sunstorm();
		Asteroid randAsteroid = GetRandomAsteroid();
		Random random = new Random();
		float sunstormChance = random.nextFloat();
		if (sunstormChance < 0.1){
			st.CreateSunstorm(randAsteroid);
			View.sunstormLabel.setText("Sunstorm hits");
		}else{
			View.sunstormLabel.setText("");
		}

		for(Asteroid a : asteroids) {
			a.Exposed();
		}
		ArrayList<Asteroid> latestExistingAsteroids = new ArrayList<>();
		for (Asteroid a : asteroids){
			if (!a.ShouldExplode()){
				latestExistingAsteroids.add(a);
			}
		}
		asteroids = latestExistingAsteroids;
	}

	/**
	 * Updates all views, and repaint frame
	 */
	public void UpdateViews() {

		for(Settler s : settlers) {
			s.UpdateView();
		}
		for(Robot r : robots) {
			r.UpdateView();
		}
		for(UFO u : ufos){
			u.UpdateView();
		}
		//View.asteroidPanel.remove(View.neighbourComponent);
		for(Asteroid a : asteroids) {
			a.DrawNeighbours();
			a.UpdateView();
		}

		View.jf.invalidate();
		View.jf.validate();
		View.jf.repaint();

	}


	/**
	 * Counts how many settlers are alive and tells the game if we lost or not
	 */
	public void CountAliveSettlers() {
		int db = settlers.size();
		if (db == 0){
			game.EndGame();
		}
	}

	/**
	 * This method gets called if we lost or won the game
	 */
	public void GameEnds() {
		System.out.println("\t\t\tmap.GameEnds()");
		game.EndGame();
	}

	/**
	 * This method initializes the map. Creates enough asteroids and workers for the tests to run properly.
	 */
	public void GenerateMap(int a, int s, int u) {

		Random rand = new Random();
		for (int i = 0; i < a; i++){
			float closeToSunChance = rand.nextFloat();
			boolean closeToSun = closeToSunChance <= 0.3;
			Asteroid ast = new Asteroid( this,  closeToSun);
			asteroids.add(ast);
			System.out.println("a"+ (i+1));
		}
		for(int i=0; i<a;i++) {
			Asteroid ast = GetAsteroid(i);
			int neighNum =rand.nextInt(neighbourNumber) + 1;
			for(int j =0; j<neighNum; j++) {
				Asteroid n = GetRandomAsteroid();
				if(n!=ast) {
					setneighbour(n,ast);
				}
			}
		}

		for (int i = 0; i < s; i++){
			Settler set = new Settler(this);
			settlers.add(set);
			settler(set,asteroids.get(i));
			System.out.println("s"+ (i+1));
		}

		for (int i = 0; i < u; i++){
			UFO ufo = new UFO(this);
			ufos.add(ufo);
			ufo(ufo, asteroids.get(i));
			System.out.println("u"+ (i+1));
		}
	}


	/**
	 * Szomszédsági viszony beállítása két aszteroida között
	 * @param a - egyik aszteroida
	 * @param b - másik aszteroida
	 */
	public void setneighbour(Asteroid a, Asteroid b){
		if (a == null || b == null ){ System.out.println("Unsuccesful action (setneighbour)"); return;}
		a.AddNeighbour(b);
		b.AddNeighbour(a);
		System.out.println("Succesful action(setneighbour)");
	}

	/**
	 * Egy telepes rárakása egy aszteroidára
	 * @param s - a telepes
	 * @param a - az aszteroida
	 */
	public void settler(Settler s, Asteroid a){
		s.asteroid = a;
		a.Accept(s);
		int x = a.GAst.getX();
		int y = a.GAst.GetY();
		s.GSet = new GSettler(x,y);
		System.out.println("Succesful action(settler)");
	}

	/**
	 * Egy ufo rárakása egy aszteroida
	 * @param u - az ufo
	 * @param a - az aszteroida
	 */
	public void ufo(UFO u, Asteroid a){
		u.asteroid = a;
		a.AcceptUFO(u);
		int x = a.GAst.getX();
		int y = a.GAst.GetY();
		u.gufo = new GUFO(x,y);
		System.out.println("Succesful action(ufo)");
	}

	/**
//	 * This method gets called when there is a sunstorm. It signals to every worker on the map.
//	 */
//	public void StormWorkers() {
//		System.out.println("\tmap.StormWorkers()");
//
//		for(Settler s: settlers) {
//			s.CheckIfDiedFromSunstorm();
//		}
//		for(Robot r: robots) {
//			r.CheckIfDiedFromSunstorm();
//		}
//	}

	/**
	 * Visszaad egy random aszteroidát a pályára
	 * @return - random aszteroida
	 */
	public Asteroid GetRandomAsteroid() {
		Random r = new Random();
		int rand = r.nextInt(asteroids.size());
		return GetAsteroid(rand);
	}

	/**
	 * This method gets called when we create a new robot.
	 * @param r - the new robot
	 */
	public void AddRobotToList(Robot r) {
		robots.add(r);
	}


	/**
	 * This method gets called when an asteroid needs to be removed e.g. an asteroide explodes.
	 * @param a - the asteroid we want to remove
	 */
	public void RemoveAsteroid(Asteroid a) {
		asteroids.remove(a);

	}

	/**
	 * Egy telepes törlése a telepes listából
	 * @param s - a telepes, akit törölni akarunk
	 */
	public void RemoveSettler(Settler s) {
		settlers.remove(s);
	}

	/**
	 * Egy robot törlése a robot listából
	 * @param r - robot, amit törölni akarunk
	 */
	public void RemoveRobot(Robot r) {
		robots.remove(r);
	}

	/**
	 * This method gets called when we need to check whether we lost already or not.
	 */
	public void CallLoseCheck(){
		game.LoseCheck(this);
	}

	/**
	 * Visszaadja az i-edik aszteroidát az aszteorida listából
	 * @param i - index
	 * @return - i-edik aszteroida
	 */
	public Asteroid GetAsteroid(int i){
		return asteroids.get(i);
	}

	/**
	 * Egy körben történő cselekvések végrehajtása
	 */
	public void WaitForActions() {
		for(Settler s : settlers) {
			View.WaitForAction(s);
		}
		if (robots.size() != 0){
			for(Robot r : robots){
				r.AIMove();
			}
		}
		for(Asteroid a : asteroids){
			a.ChangeSunDistance();
		}


		for(UFO u : this.ufos){
			u.MovesRandomly();
			this.UpdateViews();
		}
	}
}
