package Features.Commands;

import DataManage.ActionsDTO;
import Features.Commands.Cancel.CancelCurrentFunc;
import Features.Commands.DefaultCommands.AboutUs;
import Features.Commands.DefaultCommands.Help;
import Features.Commands.DefaultCommands.Info;
import Features.Commands.DefaultCommands.Start;


public class SetCommandsActions {
    public static void setToOrigin(){

        ActionsDTO.setNewGuestAction("/start", Start.getINSTANCE());
        ActionsDTO.setNewGuestAction("/help", Help.getINSTANCE());
        ActionsDTO.setNewGuestAction("/info", Info.getINSTANCE());
        ActionsDTO.setNewGuestAction("/about_us", AboutUs.getINSTANCE());

        ActionsDTO.setNewAction("/start", Start.getINSTANCE());
        ActionsDTO.setNewAction("/help", Help.getINSTANCE());
        ActionsDTO.setNewAction("/info", Info.getINSTANCE());
        ActionsDTO.setNewAction("/about_us", AboutUs.getINSTANCE());

        ActionsDTO.setForceAction("/cancel", CancelCurrentFunc.getINSTANCE());
        ActionsDTO.setNewAction("CancelCurrentFunc", CancelCurrentFunc.getINSTANCE());
    }
}


