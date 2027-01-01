package creational.singleton;

// classic double-checking locking thread safe
public class ThreadSafeSingleton {
// private Static obj
    private static volatile ThreadSafeSingleton obj;

    //private constructor
    private ThreadSafeSingleton(){
    }

    public static ThreadSafeSingleton getObj(){
        if (obj== null) { // first check no locking
            synchronized (ThreadSafeSingleton.class){
                if (obj == null) { // second check with locking
                    return new ThreadSafeSingleton();
                }
            }
        }
        return obj;
    }
}
