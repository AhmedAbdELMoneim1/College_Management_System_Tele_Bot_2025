package Features.StorageManagementSystem;


import DataManage.ActionsDTO;
import Features.StorageManagementSystem.AccessData.AccessBack.Back;
import Features.StorageManagementSystem.AccessData.ChoosePathButton;
import Features.StorageManagementSystem.Operations.Add.*;
import Features.StorageManagementSystem.Operations.ChooseHere;
import Features.StorageManagementSystem.Operations.Copy;
import Features.StorageManagementSystem.Operations.Delete.Delete;
import Features.StorageManagementSystem.Operations.Delete.ShareDelete;
import Features.StorageManagementSystem.Operations.Move;
import Features.StorageManagementSystem.Operations.Rename.RenameS1;
import Features.StorageManagementSystem.Operations.Rename.RenameS2;
import Features.StorageManagementSystem.Operations.Rename.RenameS3;
import Features.StorageManagementSystem.Operations.Selector.Selector;
import Features.StorageManagementSystem.Operations.Selector.ShareSelector;
import Features.StorageManagementSystem.Operations.Selector.StorageSelector;
import Features.StorageManagementSystem.Operations.share.ChoseReceiver;
import Features.StorageManagementSystem.SMSCommands.CheckRootName;
import Features.StorageManagementSystem.SMSCommands.SMSCommand;
import Features.StorageManagementSystem.SMSCommands.SMSHelp;
import Features.StorageManagementSystem.SMSCommands.SMSInfo;

public class SetSMSActionsPath {
    static void set(){
        ActionsDTO.setNewAction("CheckRootName", new CheckRootName());
        ActionsDTO.setNewAction("ChoosePathButton", new ChoosePathButton());

        SMSActions.setGuestAction("/sms", SMSCommand.getINSTANCE());
        SMSActions.setGuestAction("/sms_info", SMSInfo.getINSTANCE());
        SMSActions.setGuestAction("/sms_help", SMSHelp.getINSTANCE());

        // operations to smsChecker to selector
        SMSActions.setSMSOperationsAction("Add", Add.getInstance());
        SMSActions.setSMSOperationsAction("delete", Selector.getINSTANCE());
        SMSActions.setSMSOperationsAction("ShareDelete", new ShareDelete());
        SMSActions.setSMSOperationsAction("copy", Selector.getINSTANCE());
        SMSActions.setSMSOperationsAction("move", Selector.getINSTANCE());
        SMSActions.setSMSOperationsAction("share", Selector.getINSTANCE());

        // operations to smsChecker to it's class Instance

        SMSActions.setSMSOperationsAction("deleteAction", new Delete());
        SMSActions.setSMSOperationsAction("moveAction", Move.getInstance());
        SMSActions.setSMSOperationsAction("copyAction", Copy.getInstance());
        SMSActions.setSMSOperationsAction("shareAction", ChoseReceiver.getInstance());
        SMSActions.setSMSOperationsAction("Choose Here", ChooseHere.getINSTANCE());
        SMSActions.setSMSOperationsAction("rename", new RenameS1());

        SMSActions.setSMSOperationsAction("\uD83D\uDD19 Back", new Back());


        SMSActions.setAction("Selector", Selector.getINSTANCE());
        SMSActions.setAction("ShareSelector", ShareSelector.getInstance());
        SMSActions.setAction("StorageSelector", StorageSelector.getInstance());
        SMSActions.setAction("AddFileOrFolder", AddFileOrFolder.getInstance());
        SMSActions.setAction("File \uD83D\uDCC4", AddFileS1.getInstance());
        SMSActions.setAction("AddFileS2", AddFileS2.getInstance());
        SMSActions.setAction("Folder \uD83D\uDDC2", AddFolder.getInstance());
        SMSActions.setAction("shareAction", ChoseReceiver.getInstance());
        SMSActions.setAction("RenameS2", new RenameS2());
        SMSActions.setAction("RenameS3", new RenameS3());

    }
}
