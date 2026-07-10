package TRY_WITH_RESOURCES;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


/// now after implementing the closeable interface our class is acting like a resource
class Alien implements AutoCloseable {

    @Override
    public void close() throws IOException {
        System.out.println("Close method of alien");
    }
}

public class LaunchTryWithR {

    /// whenever we interact with the database,system hard-disk through java then we have to open those resources and
    /// it's a good practice to close those resources after using

    public static void main(String[] args) throws IOException {

        /// Eg if we are accessing any file from the hard-disk

        BufferedWriter writer = null;
        try {

            writer = new BufferedWriter(new FileWriter("/home/jatin/Downloads/photo_2026-04-23_15-05-49.jpg"));

        }
        catch (Exception e){
            e.printStackTrace();
        }

        ///  here we are closing that resource
        finally {
            writer.close();
        }

        /// same thing we can also do it like that --- Try with resources ----
        /// after the execution of task, here internally call goes to close  method present in the Closeable or autoCloseable interface

        try(BufferedWriter writer1 = new BufferedWriter(new FileWriter("/home/jatin/Downloads/photo_2026-04-23_15-05-49.jpg"))){

        } catch (Exception e) {
            e.printStackTrace();
        }

        /// so here we can try that same above thing with the class as well which is now acting like a resource

        try(Alien a = new Alien()) {

        }
    }
}
