package Features.Login;

import DataManage.JsonManage.DataOperations;
import DataManage.JsonManage.JSON;
import DataManage.JsonManage.Transfer;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;
import Features.Commands.DefaultCommands.Help;

import java.util.HashMap;

public class CheckStudent implements Actions {
    private static final JSON json = DataOperations.getInstance();
    static HashMap<String, Actions> specialActions = new HashMap<>();

    public static void setSpecialAction(String actionName, Actions action) {
        specialActions.put(actionName,action);
    }

    private static final CheckStudent INSTANCE = new CheckStudent();
    public static CheckStudent getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        HashMap<String, String> userSNI = user.getSNI();
        String specialAction = userSNI.get("specialAction");
        CallbackDTO callback = user.getLastCallbackData();

        userSNI.put("level", String.valueOf(callback.getCallBackData().get(1)));
        json.saveGuestData(userId, userSNI);

        if (specialAction != null && specialActions.containsKey(specialAction)){
            specialActions.get(specialAction).run(user);
            return;
        }

        String groupKey = userSNI.get("department") + userSNI.get("level");

         if (userSNI.get("permission").equals("delegate") || data.getGroupsIds().containsKey(groupKey)){
             if(bot.chatService().isChatMember(userId, data.getGroupsIds().get(groupKey))){
                 Transfer.transferGuestToUser(user,userSNI);
                 bot.editMessage(userId,"\uD83C\uDF89 Welcome to our bot!\n" +
                         "\n" +
                         "الشعر أشرقَ وجهُه وتهلَّلا       وتراقصَتْ لقدومِكُم رُتبُ العُلا\n" +
                         "والشَّطر في إيوانِه مُتبسمٌ          والقهوةُ الصهباءُ دارت أوّلا\n" +
                         "والقلبُ ذي نَبَضَاتُه لو تُرجِمَتْ        لسمعتَ أهلًا بالحبيب ويا هلا\n" +
                         "يتزاحمُ الترحيبُ يسبِقُ بعضَه          بعضًا، ويأتي بعضُه متمهّلا\n" +
                         "متمهلًا يختارُ أفضلَ حُلةٍ         يكسو بها الألفاظَ حرفًا أجملا", callback.getMessageId()).request();
                 Help.getINSTANCE().run(user);
             }else bot.editMessage(userId,"\uD83D\uDED1 أنت مش عضو في الجروب ده!", callback.getMessageId()).request();
        }else bot.editMessage(userId,"⚠\uFE0F عذراً، لا يمكن العثور على هذا الجروب في البوت. يرجى التواصل مع المندوب لإضافته", callback.getMessageId()).request();
    }
}
