package Features.StorageManagementSystem.SMSDataManage;

import java.util.HashMap;
import java.util.HashSet;

class DefaultData {
    static HashMap<String, Object> getSMS(String userRoot) {
        HashMap<String, Object> SMS = new HashMap<>();
        SMS.put("userRoot", userRoot);
        SMS.put("parentPath", "0");
        SMS.put("currentLayer", "userStorage");
        SMS.put("currentPathId", "0");
        SMS.put("currentRootOpened", null);
        SMS.put("specificId", null);
        SMS.put("groupsNum", "0");
        SMS.put("selector", new HashSet<String>());
        return SMS;
    }
}
