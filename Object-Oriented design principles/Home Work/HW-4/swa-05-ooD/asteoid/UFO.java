package asteoid;

/**
 * Ufo-kat megvalósító osztály
 */
public class UFO implements Activities{
    protected Asteroid asteroid;

    protected Map map;
    
    /**
    *   Az ufú nevének kiírásához szükséges dolgok, hogy olvasható legyen a függvényhívásoknál
    */
    private int id = 0;
    public static int count = 1;
    private  String name;
    public GUFO gufo;

    public UFO(Map m){
        map = m;
        id = count;
        count++;
        name = "u" + id;
    }

    /**
     * A kirajzoláshoz szükséges update, amikor mozog az ufo
     */
    public void UpdateView(){
        gufo.UpdateWhenMoved(asteroid.GAst.getX(), asteroid.GAst.GetY());
    }

    /**
     * Az ufót mozgató fv. átmegy egy szomszédos asztreroidára
     */
    public void Move(Asteroid a){
        if(asteroid.IsNeighbour(a)) {
            asteroid.RemoveUFO(this);
            a.AcceptUFO(this);
            asteroid = a;
            this.UpdateView();
            System.out.println("Successful action(move)");
        }
        else System.out.println("Unsuccessful action(move)");
    }

    /**
     * Egy random szomszédos aszteroidára megy át
     */
    public void MovesRandomly(){
        if(this.asteroid.IsTheSurfaceEmpty()){
            this.Move(this.asteroid.GetRandomNeighbour());
        }else{
            this.asteroid.BecomePirated();
        }
    }

    /**
     * UFO használja a teleportkaput, itt van implementálva az interface virtuális fv.-e
     */
    public void UseTeleport(){
        Stargate s1 = asteroid.GetStargate();
        Asteroid a2 = s1.GetAsteroidPair();
        SetAsteroidUFO(a2);
        a2.AcceptUFO(this);
        System.out.println("Successful action(useteleport)");
    }

    /**
     * UFO aszteroidájának beállítása
     */
    public void SetAsteroidUFO(Asteroid a){
        asteroid = a;
    }
}
