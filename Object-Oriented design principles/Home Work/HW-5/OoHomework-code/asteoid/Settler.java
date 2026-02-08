package asteoid;


import java.util.ArrayList;

/**
 * Telepeseket megvalósító osztály
 */
public class Settler extends Worker {

	/**
	 * A telepes nyersanyag tárolója (raktér)
	 */

	private ArrayList<Resource> rInventory = new ArrayList<Resource>();
	/**
	 * 	A teleport kapuk tárolója (másik raktér)
	 */
	private ArrayList<Stargate> sInventory = new ArrayList<Stargate>();
	private boolean actionDone;
	public GSettler GSet;			//	Grafikus osztálya a telepesnek


	/**
	 *  megfelelő Settler nevek teszteléshez, így egyértelműen beazonosíthatóak a függvényhívások
	 */
	private  int id = 0;
	public static int count = 1;
	private  String name;

	public Settler(Map m){
		super(m);
		id = count;
		count++;
		name = "s" + id;
	}

	/**
	 * Updates the view of the settler
	 */
	public void UpdateView() {

		GSet.UpdateWhenMoved(asteroid.GAst.getX(), asteroid.GAst.GetY());
	}

	/**
	 * Gets the name of the settler
	 * @return the name
	 */
	public String GetSettlerName(){
		return name;
	}

	/**
	 * Writes the inventory to the list
	 */
	public void WriteInventory() {
		for(Resource r : rInventory) {
			View.dfmSettler.addElement(r.getClass().getName());
		}
	}

	/**
	 * Writes the stargates to the list
	 */
	public void WriteStargates() {
		for(Stargate sg : sInventory) {
			View.dfmStargate.addElement(sg.GetStargateName());
		}
	}


	/**
	 * Writes asteroids info to the list
	 */
	public void WriteAsteroid() {
		View.asteroidLayer.setText("Layers: " + Integer.toString(asteroid.GetLayer()));
		if(asteroid.IsMined()) View.asteroidResource.setText("Asteroid is empty");
		else {
			if (asteroid.GetLayer() == 0) View.asteroidResource.setText("Resource: " + asteroid.GetResourceName());
			else View.asteroidResource.setText("Asteroid is not drilled");
		}
		asteroid.WriteInventory();
	}

	/**
	 * Settler moves to the neighbour
	 * @param a the neighbour
	 */
	@Override
	public void Move(Asteroid a) {
		if(asteroid.IsNeighbour(a)) {
			asteroid.Remove(this);
			a.Accept(this);
			SetAsteroid(a);
			System.out.println("Successful action(move)");
			actionDone = true;
		}
		else System.out.println("Unsuccessful action(move)");
	}

	/**
	 * Settler drills on the asteroid
	 */
	@Override
	public void Drill() {
		asteroid.GetDrilled();
		actionDone = true;
	}

	/**
	 * Set the asteroid of the settler
	 * @param a the asteroid
	 */
	@Override
	public void SetAsteroid(Asteroid a){
		asteroid = a;
	}

	/**
	 * Settler mines
	 */
	public void Mine() {

		asteroid.BecomeMined(this);
		actionDone = true;
	}

	/**
	 * Settler places resource inside the asteroid
	 * @param r
	 */
	public void DumpInside(Resource r) {
		asteroid.SettlerDumpsInside(r);
		RemoveResource(r);
		actionDone = true;
	}

	/**
	 * Settler puts a resource outside the asteroid
	 * @param r the resource
	 */
	public void DumpOutside(Resource r) {
		RemoveResource(r);
		asteroid.SettlerDumpsOutside(r);
		actionDone=true;
		System.out.println("Successful action(settlerdumpsresource)");
	}

	/**
	 * Settler dies after explosin or sunstorm
	 */
	@Override
	public void Die() {
		map.RemoveSettler(this);
		System.out.println("Settler dies "+GetSettlerName());
		GSet.UpdateWhenDied();
		map.CallLoseCheck();
	}

	/**
	 * Gets the resource by its index in the inventory
	 * @param i the index
	 * @return the resource
	 */
	public Resource GetResourceByIndex(int i) {
		return rInventory.get(i);
	}

	/**
	 * Settler carft a robot, and puts it on the asteroid
	 */
	public void CraftRobot() {

		if (CountResource(new Uran()) >= 1 && CountResource(new Iron()) >= 1 && CountResource(new Coal()) >= 1) {
			Robot r = new Robot(map);
			map.AddRobotToList(r);
			asteroid.Accept(r);
			r.SetAsteroid(asteroid);
			r.GRob = new GRobot(asteroid.GAst.getX(), asteroid.GAst.getY());

			RemoveResource(new Uran());
			RemoveResource(new Iron());
			RemoveResource(new Coal());
			System.out.println("Successful action(craftrobot)");
			actionDone =true;
		}
		else System.out.println("Unsuccessful action(craftrobot)");
	}


	/**
	 * Settler crafts a stargate and puts it in the inventory
	 */
	public void CraftStargate() {
		if (CountResource(new Uran()) >= 1 && CountResource(new Iron()) >= 2 && CountResource(new Ice()) >= 1 && sInventory.size() < 2) {
			Stargate sg1 = new Stargate();
			Stargate sg2 = new Stargate();
			sInventory.add(sg1);
			sInventory.add(sg2);
			sg1.SetPair(sg2);
			sg2.SetPair(sg1);
			RemoveResource(new Uran());
			RemoveResource(new Iron());
			RemoveResource(new Iron());
			RemoveResource(new Ice());
			System.out.println("Successful action(craftstargate)");
			actionDone = true;
		}
		else System.out.println("Unsuccessful action(craftstargate)");
	}

	/**
	 * Settler places stargate on the asteroid from its inventory
	 * @param sg the stargate
	 */
	public void PlaceStargate(Stargate sg) {
		sg.SetAsteroid(asteroid);
		asteroid.StargatePlaced(sg);
		int x = asteroid.GAst.GetX();
		int y = asteroid.GAst.GetY();
		sg.gstar = new GStargate(x,y);
		System.out.println("Successful action(placestargate)");
		sInventory.remove(sg);
		actionDone = true;
	}

	/**
	 * Settler uses the asteroids teleport
	 */
	@Override
	public void UseTeleport() {

		Stargate s1 = asteroid.GetStargate();
		Asteroid a2 = null;
		if (s1 != null)
			a2 = s1.GetAsteroidPair();
		if(a2 == null) {System.out.println("Unsccessful action(useteleport) - no pair found"); return;}
		this.SetAsteroid(a2);
		a2.Accept(this);
		System.out.println("Successful action(useteleport)");
		actionDone = true;
	}

	/**
	 * Counts the resource of a specific type
	 * @param r the resource
	 * @return the count
	 */
	public int CountResource(Resource r) {
		int db = 0;
		for (Resource i: rInventory) {
			if (i.Equals(r)) db++;
		}
		return db;
	}

	/**
	 * Removing a resource from the inventory
	 * @param r
	 */
	public void RemoveResource(Resource r) {
		for(Resource re : rInventory) {
			if(r.getClass().getName().equals(re.getClass().getName())) {
				rInventory.remove(re);
				break;
			}
		}
	}

	/**
	 * Adding a resource to the inventory of the settler
	 * @param r the resource
	 */
	public void AddResourceToInventory(Resource r) {
		rInventory.add(r);
	}

	/**
	 * The asteroid exploded the settler is on
	 */
	@Override
	public void ExplodedAsteroid() {
		Die();
	}

	/**
	 * Is the player done with the action on the current settler
	 * @return the answer
	 */
	public boolean isActionDone() {
		return actionDone;
	}

	/**
	 * If the player completed the action of current settler sets the action done flag tur
	 * @param actionDone the flag
	 */
	public void setActionDone(boolean actionDone) {
		this.actionDone = actionDone;
	}

	/**
	 * Gets the stargate of the asteroid the worker is currentl on
	 * @param idx the index of the stargate
	 * @return the stargate
	 */
	public Stargate GetStargate(int idx){
		return sInventory.get(idx);
	}

}
