package Main.CheckLayers.CheckLayer3;

import DataManage.User.USER;

import java.util.HashMap;

public interface Checker {
    void check(USER user, String userId,HashMap<String, Object> updateType);
}
