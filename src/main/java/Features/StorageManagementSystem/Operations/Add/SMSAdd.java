package Features.StorageManagementSystem.Operations.Add;

import Features.StorageManagementSystem.SMS;

import java.util.LinkedList;

public interface SMSAdd extends SMS {
    String file = "File \uD83D\uDCC4";
    String folder = "Folder \uD83D\uDDC2";
    String  nameSpecs= """
                             \s
                             - Your file/folder name can only contain English letters and underscores. \s
                             - Maximum length: -> 25 characters <-. \s
            
                        🔄 Please enter a name! or /cancel \s
                        """;
    String acceptMsg = "file \uD83D\uDCC4 added successfully ✅";
    String alreadyExists = "This file/folder already exists, enter another name \n or /cancel";

    LinkedList<String> choice = new LinkedList<>();
    String nameRegex = "^[A-Za-z0-9_]{1,25}$";
}
