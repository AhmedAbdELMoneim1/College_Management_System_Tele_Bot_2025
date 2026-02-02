package Tools;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class Encoding {
    public static String get(String word){
        try {
            return URLEncoder.encode(word, "UTF-8");
        }
        catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "error in encoding";
        }
    }
}
