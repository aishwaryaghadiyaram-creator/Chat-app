package com.snist.chatapp.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class XmlMessageService {

    private static final String FILE = "messages.xml";

    public static void saveMessage(String message) {

        try {

            File file = new File(FILE);

            if (!file.exists()) {

                FileWriter fw = new FileWriter(file);
                fw.write("<chat>\n</chat>");
                fw.close();
            }

            String content = new String(java.nio.file.Files.readAllBytes(file.toPath()));

            String newMessage =
                    "<message>" + message + "</message>\n";

            content = content.replace("</chat>", newMessage + "</chat>");

            FileWriter fw = new FileWriter(file);
            fw.write(content);
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}