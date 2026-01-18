package software.ulpgc.kata6.application.remote;

import software.ulpgc.kata6.application.Dekstop;
import software.ulpgc.kata6.application.MovieDeserializer;
import software.ulpgc.kata6.application.RemoteStore;

import java.io.IOException;

public class Main {
    static void main() throws IOException {

        Dekstop.
                create(new RemoteStore(MovieDeserializer::fromTsv))
                .display()
                .setVisible(true);
    }


}
