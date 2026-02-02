package Features.Login.Email;

import DataManage.JsonManage.Transfer;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import Features.Commands.DefaultCommands.Help;

import java.util.HashMap;

public class EmailS3 implements Actions {

    // this class should check if the OTP written by the user is the same that was sent
    @Override
    public void run(USER user){
        String userId = user.getUserId();
        MessageDTO message = user.getLastMessageData();

        if(message.getText().equals(((HashMap<String, String>)data.getActiveUsers().get(userId).get("sni")).get("funcData"))){
            bot.sendMessage(userId,"اهلا بحضرتك، دلوقتي تقدر توصل لكل ميزات البوت" +
                    "\n" +
                    "الشعر أشرقَ وجهُه وتهلَّلا       وتراقصَتْ لقدومِكُم رُتبُ العُلا\n" +
                    "والشَّطر في إيوانِه مُتبسمٌ          والقهوةُ الصهباءُ دارت أوّلا\n" +
                    "والقلبُ ذي نَبَضَاتُه لو تُرجِمَتْ        لسمعتَ أهلًا بالحبيب ويا هلا\n" +
                    "يتزاحمُ الترحيبُ يسبِقُ بعضَه          بعضًا، ويأتي بعضُه متمهّلا\n" +
                    "متمهلًا يختارُ أفضلَ حُلةٍ         يكسو بها الألفاظَ حرفًا أجملا").request();
            Help.getINSTANCE().run(user);
            user.getSNI().put("currentFunc", null);
            user.getSNI().put("funcData", null);
            Transfer.transferGuestToUser(user, (HashMap<String, String>)data.getActiveUsers().get(userId).get("sni"));
        }
        else bot.sendMessage(userId, "الرقم الي كتبته غير صحيح، حاول مرة تانية").request();
    }
}
