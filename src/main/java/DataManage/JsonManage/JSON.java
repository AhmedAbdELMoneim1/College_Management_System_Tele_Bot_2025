package DataManage.JsonManage;

import java.util.HashMap;

/**
 * Guest is someone who does not have data stored in the app
 *      because he didn't complete the login process
 */
public interface JSON {
    <T> boolean saveGuestData(String id, HashMap<String, T> data);
    <T> boolean saveUserData(String id, String file_name, HashMap<String, T> data);
    <T> boolean saveSystemFile(String file_name, HashMap<String, T> data);

    <T> HashMap<String, T> loadGuestData(String id);
    <T> HashMap<String, T> loadUserData(String id, String file_name);
    <T> HashMap<String, T> loadSystemFile(String file_name);
}
