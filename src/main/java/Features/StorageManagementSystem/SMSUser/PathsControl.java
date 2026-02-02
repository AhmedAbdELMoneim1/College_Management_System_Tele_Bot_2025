package Features.StorageManagementSystem.SMSUser;

import java.util.HashMap;

public class PathsControl {

    static PathsControl INSTANCE = new PathsControl();
    public static PathsControl getINSTANCE() { return INSTANCE; }

    SMSUserData userData;
    HashMap<String, String> pathData;

    PathsControl setUserData(SMSUserData userData){
        this.userData = userData;
        return INSTANCE;
    }

    public Boolean checkIdInParentId(String parentId, String pathId){
        return userData.getUserStorage().get(pathId).get("PId").equals(parentId);
    }
    public Boolean checkIdInCurrentParent(String pathId){
        return userData.getUserStorage().get(pathId).get("PId").equals(getParentId(pathId));
    }

    public String getParentId(String pathId){
        return (String) userData.getUserStorage().get(pathId).get("PId");
    }


    public String getPath(String pathName, String parentId){
        pathData = userData.getUserPaths().get(pathName);
        if (pathData == null) return null;
        if (pathData.containsKey(parentId)) return pathData.get(parentId);
        else if (pathData.size() == 1) return pathData.values().iterator().next();
        return null;
    }

    public void addPath(String pathName, String parentId, String pathId){
        if (userData.getUserPaths().containsKey(pathName))
            userData.getUserPaths().get(pathName).put(parentId, pathId);
        else {
            pathData = new HashMap<>();
            pathData.put(parentId, pathId);
            userData.getUserPaths().put(pathName,pathData);
        }
    }

    public void deletePath(String folderID, String parentID) {
        String pathName = (String) userData.getUserStorage().get(folderID).get("name");
        if (userData.getUserPaths().get(pathName).size() == 1) userData.getUserPaths().remove(pathName);
        else userData.getUserPaths().get(pathName).remove(parentID);
    }

    public String rename(String folderID, String parentID){
        String fileName = (String) userData.getUserStorage().get(folderID).get("name");
        int number = 1;
        if (userData.getUserPaths().get(fileName).containsKey(parentID)){
            while (userData.getUserPaths().containsKey(fileName+"_"+number) &&
                    userData.getUserPaths().get(fileName + "_" + number).containsKey(parentID))
                number++;
            return fileName + "_" + number;
        }
        else return fileName;
    }
}
