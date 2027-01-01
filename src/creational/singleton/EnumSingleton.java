package creational.singleton;

public class EnumSingleton {
    enum DbManger{
        INSTANCE;
        public void connect(){
            System.out.println("connecting to db");
        }
    }



    public static void main(String[] args) {
        DbManger.INSTANCE.connect();
    }
}
