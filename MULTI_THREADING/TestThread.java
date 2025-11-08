package  MULTI_THREADING;

//import java.util.*;

public class TestThread {
    public static void main(String[] args) {
         ThreadCreation t1 = new ThreadCreation('#');
         t1.start();
         ThreadCreation t2 = new ThreadCreation('$');
         t2.start();
         ThreadCreation t3 = new ThreadCreation('*');
         t3.start();
    }

}
