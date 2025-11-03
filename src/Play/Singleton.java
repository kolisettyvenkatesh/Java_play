package Play;

public class Singleton {
    private static Singleton instance;

    private Singleton() {
    } // private constructor

    public static Singleton getInstance() {
        if (instance == null)
            instance = new Singleton();
        return instance;
    }

    public static void main(String[] args) {
        System.out.println(Singleton.getInstance());
        System.out.println(Singleton.getInstance());

        Singleton s1 = new Singleton();
        Singleton s2 = new Singleton();

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1 == s2);

    }
}