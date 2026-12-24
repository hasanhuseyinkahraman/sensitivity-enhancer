package lostagent.sensitivityenhancer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;


public class SensitivitySettings {
    public static int cpi = 1600;
    public static double cmper360 = 43.2;
    public static void save(){
        String text = "cpi=" + cpi + "\ncmper360=" + cmper360;
        Path file = FabricLoader.getInstance().getConfigDir().resolve("sensitivity-enhancer.txt");
        try {
            Files.writeString(file, text);


        } catch(IOException e) {
            IO.println("Could not write settings to file.");

        }
    }
    public static void load() {
    Path file = FabricLoader.getInstance().getConfigDir().resolve("sensitivity-enhancer.txt");
    try {
        String text = Files.readString(file);
        String[] lines = text.split("\n");
        cpi = Integer.parseInt(lines[0].replace("cpi=", ""));
        cmper360 = Double.parseDouble(lines[1].replace("cmper360=", ""));
    } catch (IOException e) {
        IO.println("No settings file, using the defaults.");
    }
}


}