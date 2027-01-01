package creational.singleton;
// lazy loading and thread safe singleton
public class LazySingleton {

    private static LazySingleton obj = new LazySingleton();
    private LazySingleton(){}

    public static LazySingleton getInstance(){
        return obj;
    }
}
