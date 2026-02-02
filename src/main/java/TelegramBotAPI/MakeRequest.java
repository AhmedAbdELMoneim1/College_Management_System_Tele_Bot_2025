package TelegramBotAPI;

import Tools.Request;

import java.util.HashMap;

public class MakeRequest {
    static final MakeRequest INSTANCE = new MakeRequest();
    private MakeRequest(){}
    static MakeRequest getINSTANCE() {return INSTANCE;}

    public void request(){Request.request(Bot.REQUEST_BODY.toString());}

    HashMap<String, Object> requestGetResponse(){
        return Request.requestGetResponseHashMap(Bot.REQUEST_BODY.toString());}
}
