package Features.StorageManagementSystem.SMSUser;

import java.util.HashMap;
import java.util.LinkedList;

public class StorageControl {

    private static final StorageControl INSTANCE = new StorageControl();
    private StorageControl(){}
    private SMSUserData userData;

    public static StorageControl getInstance(){return INSTANCE;}

    StorageControl setUserData(SMSUserData userData){
        this.userData = userData;
        return INSTANCE;
    }
    public void addNewFile(String fileName, String parentId, String fileId){
        String newId = getNewId();
//        System.out.println(newId);
        userData.getKeyboard(parentId).addLast(newId);
        userData.pathControl().addPath(fileName, parentId, newId);
        HashMap<String, Object> newFile = new HashMap<>();
        newFile.put("PId", parentId);
        newFile.put("name", fileName);
        newFile.put("MessageId", fileId);
        userData.getUserStorage().put(newId, newFile);
    }

    public void addNewFolder(String newId, String folderName, String parentId){
        userData.getKeyboard(parentId).addFirst(newId);
        userData.pathControl().addPath(folderName, parentId, newId);
        HashMap<String, Object> newFolder = new HashMap<>();
        newFolder.put("PId", parentId);
        newFolder.put("name", folderName);
        newFolder.put("folderData", new LinkedList<String>());
        userData.getUserStorage().put(newId, newFolder);
    }

    public String getNewId(){
        if(userData.getSMS().containsKey("nextId")) userData.getSMS().put("nextId",
                String.valueOf(Integer.parseInt((String) userData.getSMS().get("nextId"))+1));
        else userData.getSMS().put("nextId",
                String.valueOf(userData.getUserStorage().size()));
        return (String) userData.getSMS().get("nextId");
    }
}
