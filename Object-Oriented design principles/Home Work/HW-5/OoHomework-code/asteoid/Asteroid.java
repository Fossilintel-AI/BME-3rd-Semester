package asteoid;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * Az aszteroidát megvalósító osztály
 */
public class Asteroid {
	/**
	 * Az aszteroidában tárolt nyersanyag
	 */
	private Resource resource;

	/**
	 * Jelzi, hogy üreges-e ez aszteroida vagy sem
	 */
	private boolean hollow;
	/**
	 * Az aszteroida szomszédjainak listája
	 */
	private ArrayList<Asteroid> neighbours;

	/**
	 * Az aszteroida rétegének száma
	 */
	private int layers;

	/**
	 * Az aszteroida felszínén lévő nyersanyagok listája
	 */
	private ArrayList<Resource> aInventory;

	/**
	 * Jelzi, hogy az aszteroida napközelben van-e
	 */
	private boolean closeToSun;

	/**
	 * Az aszteroidán lévő teleport kapu.
	 */
	private Stargate stargate;

	/**
	 * Az aszteroidán lévő munkások listája
	 */
	private ArrayList<Worker> workers = new ArrayList<>();

	/**
	 * Az aszteroidán lévő UFO-k listája.
	 */
	private ArrayList<UFO> ufos = new ArrayList<>();
	/**
	 * Az aszteroida grafikus megjelenítéséért felelős GAasteroid.
	 */
	public GAsteroid GAst;

	/**
	 * Az aszteroida map-ja
	 */
	private Map map;

	/**
	 * Flag amely az aszteroida robbanását jelzi.
	 */
	private boolean shouldExplode = false;

	/**
	 *  megfelelő Asteroid nevek teszteléshez, így egyértelműen beazonosíthatóak a függvényhívások
	 */
	private  int id = 0;
	public static int count = 1;
	private  String name;

	/**
	 * Asteroid constructor
	 * @param map which map contains the asteroid
	 * @param closeToSun is it close to the sun
	 */
	public Asteroid(Map map, boolean closeToSun){
		Random r = new Random();
		GAst = new GAsteroid(r.nextInt(View.windowX-330)+1 , r.nextInt(View.windowY-60)+1,this);
		int rand = r.nextInt(4)+1;
		switch (rand) {
			case 1: resource = new Coal(); break;
			case 2: resource = new Iron(); break;
			case 3: resource = new Ice(); break;
			default: resource = new Uran(); break;
		}
		hollow = false;
		rand = r.nextInt(5)+1;
		neighbours = new ArrayList<>();
		aInventory = new ArrayList<>();
		this.map = map;
		layers = rand;
		this.closeToSun = closeToSun;
		id = count;
		count++;
		name = "a" + id;
	}

	/**
	 * Draw a line to the neighbour
	 * @param a the neighbour
	 */
	public void DrawNeighbour(Asteroid a) {
		GAst.DrawNeighbour(a);
	}

	/**
	 * Redraw the asteroid after every round
	 */
	public void UpdateView() {
		if (closeToSun){
			GAst.UpdateIfCloseToSun();
		}
		else {
			GAst.Update();
		}
		if(stargate!=null) stargate.Update();
	}

	/**
	 * Draw all the neighbours of an asteroid
	 */
	public void DrawNeighbours() {
		for(Asteroid a : neighbours)
			a.DrawNeighbour(this);
	}

	/**
	 * Gets asteroids name for identification
	 * @return asteroid name
	 */
	public String GetAsteroidName(){
		return name;
	}

	/**
	 * Az aszteroida nyersanyagának beazonosításához kell
	 * @return
	 */
	public Resource GetResource() {
		return resource;
	}

	/**
	 * Asteroid becomes mined
	 * @param s which settler mines it
	 */
	public void BecomeMined(Settler s) {
		if(layers>0 || resource == null) System.out.println("Unsuccessful action(mine)");
		else  {System.out.println("Successful action(mine)");
		s.AddResourceToInventory(resource);
		resource = null;
		makeHollow();}
	}
	/**
	 * Make asteroid hollow
	 */
	private void makeHollow() {
		hollow = true;
	}

	/**
	 * Adding resource to the asteroid
	 * @param r the resource
	 */
	public void AddResource(Resource r) {
		resource = r;
	}
	/**
	 * Settler places resource inside the asteroid
	 * @param r the resource
	 */
	public void SettlerDumpsInside(Resource r) {
		if(layers == 0 && resource == null) {
			AddResource(r);
			hollow = false;
			System.out.println("Successful action(dumpinside)");
		}
		else System.out.println("Unsuccessful action(dumpinside)");
	}
	/**
	 *	Settler places resource outside the asteroid
	 * @param r the resource
	 */
	public void SettlerDumpsOutside(Resource r) {
		aInventory.add(r);
		this.WinCheck();
	}
	/**
	 * Worker moves to the asteroid
	 * @param w the worker
	 */
	public void Accept(Worker w) {
		workers.add(w);
	}
	/**
	 * UFO moves to the asteroid
	 * @param u the ufo
	 */
	public void AcceptUFO(UFO u) {
		ufos.add(u);
	}

	/**
	 * Removing worker from the asteroid
	 * @param w the worker
	 */
	public void Remove(Worker w) {
		workers.remove(w);
	}
	/**
	 * Removing the ufo from the asteroid
	 * @param u the ufo
	 */
	public void RemoveUFO(UFO u) {
		ufos.remove(u);
	}
	/**
	 * Asteroid gets drilled
	 */
	public void GetDrilled() {
		if(layers == 0) {

			System.out.println("Unsuccessful action(drill)");
			return;
		}
		--layers;
		System.out.println("Successful action(drill)");
	}

	/**
	 * Asteroid is exposed to the sun
	 */
	public void Exposed() {
		if(layers == 0 && closeToSun && resource!= null) resource.ExposedToSun(this);
	}

	/**
	 * Settler places stargate on the asteroid
	 * @param s the stargate
	 */
	public void StargatePlaced(Stargate s) {
		stargate = s;
	}

	/**
	 * Asteroid explodes, if resource is uran and it is close to the sun
	 */
	public void AsteroidExplodes() {
		for (Worker w : workers){
			w.ExplodedAsteroid();
		}
		for(Asteroid n : neighbours) {
			n.RemoveNeighbour(this);
		}

		shouldExplode = true;
		GAst.UpdateIfExploded(this);
		if (stargate != null){
			stargate.gstar.UpdateWhenAsteroidExplodes();
			RemoveStargate();
		}
	}

	/**
	 * Gets the neighbours of the asteroid
	 * @return the neighbours
	 */
	public ArrayList<Asteroid> GetNeighbours() {
		return neighbours;
	}

	/**
	 * Is the asteroid exploded at the start of the round
	 * @return the answer
	 */
	public boolean ShouldExplode() {
		return shouldExplode;
	}

	/**
	 * Removes a neighbour from the list
	 * @param a the neighbour
	 */
	public void RemoveNeighbour(Asteroid a) {
		neighbours.remove(a);
	}

	/**
	 * Asteroid moves away from teh sun
	 */
	public void MoveFromSun() {
		closeToSun = false;
		System.out.println("Successful action(movetosun)");
	}

	/**
	 * Asteroid moves close to the sun
	 */
	public void MoveToSun() {
		closeToSun = true;
		System.out.println("Successful action(movetosun)");
	}

	/**
	 * The distance dinamycally changes from the sun
	 */
	public void ChangeSunDistance(){
		Random random = new Random();
		float moveChance = random.nextFloat();
		if (moveChance <= 0.3f){
			if (closeToSun){
				MoveFromSun();
			}else{
				MoveToSun();
			}
		}
	}

	/**
	 * Removes the resource from the asteroid
	 */
	public void RemoveResource() {
		resource = null;
	}

	/**
	 * Is the game over, if enough resources are on an asteroid
	 */
	public void WinCheck() {
		int ice = 0;
		int iron = 0;
		int coal = 0;
		int uran = 0;
		for (Resource r : aInventory) {
			if (r.Equals(new Ice())) ice++;
			else if (r.Equals(new Iron())) iron++;
			else if (r.Equals(new Coal())) coal++;
			else if (r.Equals(new Uran())) uran++;
		}
		if(ice >= 3 && iron >= 3 && coal >= 3 && uran >= 3) {
			JOptionPane.showMessageDialog(new Button("Ok"),  "You won! :)", "Congrats!", JOptionPane.INFORMATION_MESSAGE);
			View.jf.dispose();
		}
	}
	/**
	 * Gets the stargate on the asteroid
	 * @return the stargate
	 */
	public Stargate GetStargate() {
		return stargate;
	}
	/**
	 * Gets a random neighbour
	 * @return the neighbour
	 */
	public Asteroid GetRandomNeighbour() {
	if(neighbours.size()==0) {
		return null;
	}
	Random rand = new Random();
	int rand_neighbour = rand.nextInt(neighbours.size());
	return neighbours.get(rand_neighbour);
}
	/**
	 * Sets an asteroid as the neighbour
	 * @param a the neighbour
	 */
	public void SetNeighbour(Asteroid a) {
		AddNeighbour(a);
		a.AddNeighbour(this);
		System.out.println("Successful action(setneighbour)");
	}

	/**
	 * Adding a neighbour
	 * @param a the neighbour
	 */
	public void AddNeighbour(Asteroid a){
		neighbours.add(a);
	}
	/**
	 * Remove the stargate from the asteroid
	 */
	public void RemoveStargate(){
		stargate = null;
	}

	/**
	 * An ufo pirates the asteroid
	 */
	public void BecomePirated(){
		aInventory.clear();
		if (hollow){
			resource = null;
		}
		System.out.print("Successful action(pirateresource)");
	}
	/**
	 * A sunstorm hits the asteroid, kills everyone
	 */
	public void SunstormHits(){

		if(!this.hollow)
			for( Worker w : workers){
				w.Die();
			}
		if(this.stargate != null){
			this.stargate.HitBySunstorm();
			RemoveStargate();
		}
	}
	/**
	 * Sets the resource of the asteroid
	 * @param r
	 */
	public void setResource(Resource r){
		this.resource = r;
		System.out.println("Successful action(setresource)");
	}


	/**
	 * Gets the number of layers
	 * @return layers
	 */
	public int GetLayer() {
		return layers;
	}

	/**
	 * Gets the name of its resource
	 * @return the name
	 */
	public String GetResourceName() {
		return resource.getClass().getName();
	}

	/**
	 * Writes the inventory to the list
	 */
	public void WriteInventory() {
		for(Resource r : aInventory) {
			View.dfmAsteroid.addElement(r.getClass().getName());
		}
	}

	/**
	 * Is the asteroid mined
	 * @return the answer
	 */
	public boolean IsMined() {
		return resource == null;
	}

	/**
	 *Is the asteroid a neighbour
	 * @param as - the asteroid
	 * @return the answer
	 */
	public boolean IsNeighbour(Asteroid as) {
		for(Asteroid a : neighbours) {
			if(a==as) return true;
		}
		return false;
	}

	/**
	 * Is the surface empty
	 * @return the answer
	 */
	public boolean IsTheSurfaceEmpty(){
		return aInventory.isEmpty();
	}
}
