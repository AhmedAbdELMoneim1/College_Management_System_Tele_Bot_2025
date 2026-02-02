package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.InlineKeyboardMarkup;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Set;

public class DeadLine implements Actions {
    public static final String askForGroupText = "Finally, choose a group to post the assignment in or /cancel";
    private String userId, messageText, title, file;
    HashMap<String, HashMap<String, String>> profAssignments;
    static HashMap<String, HashMap<String, Object>> profGroupsIds;
    static DeadLine INSTANCE = new DeadLine();
    private DeadLine(){}
    public static DeadLine getINSTANCE() {return INSTANCE;}

    public InlineKeyboardMarkup getGroupButton(USER user){
        InlineKeyboardMarkup groupButton = new InlineKeyboardMarkup();
        String userId = user.getUserId();
        profGroupsIds = (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("groups_ids");
        Set<String> keys = profGroupsIds.keySet();
        int i = 0;
        for (String profGroupId :  keys){
            if (i == 0){
                groupButton.nextButton((String) profGroupsIds.get(profGroupId).get("name")).callback("Advertise", profGroupId, user.getSNI().get("funcData"));
            }else groupButton.nextButtonRow((String) profGroupsIds.get(profGroupId).get("name")).callback("Advertise", profGroupId, user.getSNI().get("funcData"));
            i++;
        }
        return groupButton;
    }

    @Override
    public void run(USER user) {
        MessageDTO message = user.getLastMessageData();
        userId = user.getUserId();
        messageText = message.getText();
        title = user.getSNI().get("funcData");
        profAssignments = (HashMap<String, HashMap<String, String>>) data.getActiveUsers().get(userId).get("assignments");
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try {
            LocalDateTime dateTime = LocalDateTime.parse(messageText, formatter);
            if (dateTime.isBefore(now)){
                bot.sendMessage(userId,"Please put a deadline time after now :)").request();
                return;
            }
            bot.sendMessage(userId, "The deadline is added as: "+ messageText).request();
            profAssignments.get(title).put("deadline", messageText);
            bot.sendMessage(message.getUserId(), askForGroupText).replyMarkup().inlineKeyboard(getGroupButton(user)).request();
            user.getSNI().put("currentFunc", null);
            user.getSNI().put("funcData", null);
            DataOperations.getInstance().saveUserData(userId, "sni", user.getSNI());
            DataOperations.getInstance().saveUserData(userId, "assignments", profAssignments);
        } catch (DateTimeParseException e) {
            bot.sendMessage(userId, "Please put a valid deadline Date in this format: yyyy-MM-dd HH:mm or /cancel .").request();
        } catch (Exception ignored){
            bot.sendMessage(userId, "Please put a valid deadline Date in this format: yyyy-MM-dd HH:mm or /cancel .").request();
        }
    }
}
