package Features.AddUserByAdmin;

import DataManage.ActionsDTO;

public class SetAddUserByAdminActions {
    public static void setToOrigin(){
        ActionsDTO.setNewGuestAction("/promote", PromoteUserS1.getINSTANCE());
        ActionsDTO.setNewGuestAction("PromoteUserS2", PromoteUserS2.getINSTANCE());
        ActionsDTO.setNewGuestAction("AskToJoin",  new AskToJoin());
        ActionsDTO.setNewGuestAction("Accept", new Accept());
        ActionsDTO.setNewGuestAction("Reject", new Reject());

        ActionsDTO.setNewAction("/promote", PromoteUserS1.getINSTANCE());
        ActionsDTO.setNewAction("PromoteUserS2", PromoteUserS2.getINSTANCE());
        ActionsDTO.setNewAction("AskToJoin",  new AskToJoin());
        ActionsDTO.setNewAction("Accept", new Accept());
        ActionsDTO.setNewAction("Reject", new Reject());
    }
}
