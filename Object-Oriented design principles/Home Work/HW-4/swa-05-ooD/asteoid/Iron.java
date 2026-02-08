package asteoid;

/**
 * A vas nyersanyag implementációja
 */
public class Iron extends Resource {

    /**
     * A vas nyersanyag számlálója
     */
    public static int count = 1;

    /**
     * Paraméternélkül hívható konstruktor
     */
    public Iron(){
        id = count;
        count++;
        name = "ir" + id;
    }

    @Override
    public String GetName() {
        return name;
    }
}
