package Features.StorageManagementSystem.AccessData;

import java.util.ArrayList;
import java.util.HashMap;

public class OperationsArrayList {
    private static final HashMap<String,ArrayList<String>> operations = new HashMap<>();

    private OperationsArrayList(){}

    static {
        ArrayList<String> userStorage = new ArrayList<>();
        userStorage.add("Add");
        userStorage.add("delete");
        userStorage.add("copy");
        userStorage.add("move");
        userStorage.add("share");
        userStorage.add("rename");

        ArrayList<String> userShared = new ArrayList<>();
        userShared.add("delete");

        ArrayList<String> doneSelection =new ArrayList<>();
        doneSelection.add("Done Selection");

        ArrayList<String> pasteHere = new ArrayList<>();
        pasteHere.add("Choose Here");

        operations.put("userStorage", userStorage);
        operations.put("userShared", userShared);
        operations.put("sharedWith", null);
        operations.put("doneSelection", doneSelection);
        operations.put("chosePath", pasteHere);
    }

    public static ArrayList<String> get(String Layer){
        return operations.get(Layer);
    }
}
