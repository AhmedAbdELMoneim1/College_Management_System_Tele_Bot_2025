package DataManage.JsonManage;

import DataManage.SystemData;
import DataManage.User.USER;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.logging.Level;

import static DataManage.JsonManage.DataOperations.LOGGER;

public class Transfer {
    private Transfer(){}
    public static boolean transferGuestToUser(USER user, HashMap<String, String> data) {
        String userId = user.getUserId();
        try {
            File userDir = new File("UsersData/" + userId.hashCode());
            if (!userDir.exists()) {
                if (userDir.mkdir()) {
                    // Create necessary files for new users
                    new File(userDir, "sni.json").createNewFile();
                    SystemData.getInstance().getUsersIds().put(userId, true);
                    DataOperations.getInstance().saveUserData(userId, "sni", data);
                    DataOperations.getInstance().saveSystemFile("users_ids", SystemData.getInstance().getUsersIds());
                    // Delete the NotActive file if it exists
                    Files.delete(Path.of("UsersData/NotActive/" + userId.hashCode() + ".json"));
                    user.setIsNewerUser(false);
                    user.updateSNI();
                    return true;
                }
            }
        } catch ( IOException e) {
            LOGGER.log(Level.SEVERE, "Error creating user directory", e);
        }
        return false;
    }

}
