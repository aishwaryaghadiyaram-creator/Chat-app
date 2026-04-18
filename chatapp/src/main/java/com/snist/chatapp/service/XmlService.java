package com.snist.chatapp.service;

import java.io.File;
import java.io.FileWriter;

public class XmlService {

    public static void saveMessage(String username, String message) {

        try {

            File file = new File("messages.xml");

            FileWriter writer = new FileWriter(file, true);

            writer.write("<message>\n");
            writer.write("<user>" + username + "</user>\n");
            writer.write("<text>" + message + "</text>\n");
            writer.write("</message>\n");

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}