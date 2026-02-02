package Features.AddGroupFeature.AddMembersToGroup;

import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import Features.AddGroupFeature.AddGroupChecker;
import TelegramBotAPI.Bot;

import java.util.ArrayList;
import java.util.HashMap;

public class Refresh implements Actions {
    private final StringBuffer profGroupMembersNames = new StringBuffer();
    private final int originalMessageLength;

    static Refresh INSTANCE = new Refresh();
    public static Refresh getINSTANCE(){return INSTANCE;}

    public Refresh(){
        String originalMessageText = AddMembersList.getINSTANCE().getAddMembersText();
        profGroupMembersNames.append(originalMessageText).append("\n").append(Bot.getBot_Link()).append("\n");
        originalMessageLength = profGroupMembersNames.length();
    }

    private String toString(ArrayList<String> arrayList){
        profGroupMembersNames.setLength(originalMessageLength);
        for (int i = 0; i < arrayList.size(); i++) {
            profGroupMembersNames.append(i + 1).append("- ")
                    .append(UserMemoryManage.getUser(arrayList.get(i)).getSNI().get("name")).append("\n");
        }
        return profGroupMembersNames.toString();
    }

    @Override
    public void run(USER userData) {
        String chatId = userData.getLastCallbackData().getChatId();
        CallbackDTO callback = userData.getLastCallbackData();
        String profId = (String) callback.getCallBackData().get(1);
        if (!data.getUsersIds().containsKey(profId)){
            return;
        }
        USER prof = UserMemoryManage.getUser(profId);
        AddGroupChecker.checkGroupsIds(prof);

        //edit join message with all students names in prof list
        HashMap<String, HashMap<String, Object>> profGroupsIds = (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(profId).get("groups_ids");
        ArrayList<String> profGroupMembersIds = (ArrayList<String>) profGroupsIds.get(callback.getChatId()).get("groupMemberIds");
        String messageText = toString(profGroupMembersIds);
        if (callback.getMessageText().length() != messageText.length()-1)
            bot.editMessage(chatId, messageText, callback.getMessageId()).parseMode("HTML").replyMarkup()
                    .inlineKeyboard("Join").callback("CheckStudentLogin", callback.getCallBackData().get(1)).
                    nextButton("Refresh").callback("Refresh", callback.getCallBackData().get(1)).request();
        }
    }
