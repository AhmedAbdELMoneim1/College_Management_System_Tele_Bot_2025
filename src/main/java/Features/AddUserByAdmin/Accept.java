package Features.AddUserByAdmin;

import DataManage.JsonManage.DataOperations;
import DataManage.JsonManage.Transfer;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;

import java.util.HashMap;

public class Accept implements Actions {
    @Override
    public void run(USER user) {
        CallbackDTO callback = user.getLastCallbackData();
        String userId = String.valueOf(callback.getCallBackData().getLast());

//        System.out.println("*****---> In Accept UserId is : " + userId);
//        System.out.println("*****---> Callback Data is : " + callback.getCallBackData());

        USER anotherUser = UserMemoryManage.getUser(userId);
        HashMap<String, String> userSNI = anotherUser.getSNI();

        String promotionType = (String) callback.getCallBackData().get(2);

        if (!promotionType.startsWith("prof"))
            userSNI.put("permission", promotionType);
        userSNI.put("type", (String) callback.getCallBackData().get(1));

        if (data.getUsersIds().get(userId)) DataOperations.getInstance().saveUserData(userId, "sni", userSNI);
        else Transfer.transferGuestToUser(anotherUser,userSNI);

        bot.editMessage(callback.getChatId(), callback.getMessageText() + "\nAccepted", callback.getMessageId()).request();
        if (userSNI.get("type").startsWith("prof"))
            bot.sendMessage(userId, "\uD83C\uDF8A Your Promotion Has Been Accepted\n" +
                "الشعر أشرقَ وجهُه وتهلَّلا       وتراقصَتْ لقدومِكُم رُتبُ العُلا\n" +
                "والشَّطر في إيوانِه مُتبسمٌ          والقهوةُ الصهباءُ دارت أوّلا\n" +
                "والقلبُ ذي نَبَضَاتُه لو تُرجِمَتْ        لسمعتَ أهلًا بالحبيب ويا هلا\n" +
                "يتزاحمُ الترحيبُ يسبِقُ بعضَه          بعضًا، ويأتي بعضُه متمهّلا\n" +
                "متمهلًا يختارُ أفضلَ حُلةٍ         يكسو بها الألفاظَ حرفًا أجملا").request();
        else bot.sendMessage(userId, "\uD83C\uDF8A Your Promotion Has Been Accepted").request();
    }
}
