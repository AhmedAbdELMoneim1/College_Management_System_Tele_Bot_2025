package Features.StorageManagementSystem;


import Features.ActionsData;
import Features.StorageManagementSystem.SMSUser.SMSUserData;


public interface SMS extends ActionsData {
    void run(SMSUserData smsUserData);
}
