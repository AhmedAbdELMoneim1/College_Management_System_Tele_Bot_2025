package Features.StorageManagementSystem.SMSCommands;

import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.MenuButtonCommands;

public class SMSHelp implements Actions {

    String smsHelp =
            """
            ✨ How It Works \s
            
             📁 Folder Structure: \s
             1. Your Storage \s
                - Your private storage area for managing files and folders. \s
            
             2. Your Shared Files \s
                - Contains files or folders you’ve shared with others. \s
                - If you delete an item here, others will lose access to it. \s
            
             3. Files Shared With You \s
                - Displays files or folders others have shared with you. \s
                - If a file becomes inaccessible, it means the owner deleted it or revoked sharing. \s
            
             ---
            
             ⚙️ Operations: \s
            
             1. Add \s
                - Add a new file or create a folder. \s
                - Available in: Your Storage \s
            
             2. Delete \s
                - Delete files or folders. \s
                - Available in: Your Storage and Your Shared Files \s
            
             3. Copy \s
                - Duplicate your files or folders. \s
                - Available in: Your Storage \s
            
             4. Move \s
                - Relocate files or folders within your storage. \s
                - Available in: Your Storage \s
            
             5. Share \s
                - Share files or folders with others. \s
                - Shared items appear in their **Files Shared With You**. \s
                - Available in: Your Storage \s
            
             --- \s
             📝 Note: This system is tailored for efficient file management and secure sharing using Telegram’s unlimited cloud storage. 🚀
            """;
    static {
        MenuButtonCommands.getINSTANCE().installNewCommand("sms_help","How To Use sms Feature",
                "default");
    }
    private SMSHelp(){}
    static SMSHelp INSTANCE = new SMSHelp();
    public static SMSHelp getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user){
        bot.sendMessage(user.getUserId(), smsHelp).request();
    }
}
