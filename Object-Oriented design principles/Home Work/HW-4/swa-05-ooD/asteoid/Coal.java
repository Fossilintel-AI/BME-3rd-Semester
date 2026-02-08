package asteoid;

/**
 * A szén nyersanyag implementációja
 */
public class Coal extends Resource {
    /**
     * Szén számláló
     */
    public static int count = 1;

    /**
     * Konstruktor
     */
    public Coal(){
        id = count;
        count++;
        name = "c" + id;
    }



    @Override
    public String GetName() {
        return name;
    }
}
