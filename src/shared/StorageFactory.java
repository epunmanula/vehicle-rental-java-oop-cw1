package shared;

import java.io.File;

public class StorageFactory {
    public static DataStorage open(String configFile) {
        if (new File(configFile).exists()) {
            return new SqlStorage(configFile);
        }
        return new MemoryStorage();
    }
}
