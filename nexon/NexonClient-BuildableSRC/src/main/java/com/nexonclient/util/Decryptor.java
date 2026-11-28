package com.nexonclient.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Pattern;

public class Decryptor {
   public static void main(String[] args) throws IOException {
      Path input = Paths.get(args[0]);
      String content = Files.readString(input);
      Pattern p = Pattern.compile("Deobf\\.decrypt\\(\\([^)]*\\)\\\"([^)]*)\\\"\\)");
      p = Pattern.compile("\\\\u[0-9a-fA-F]{4}|[^\"]*");
      int idx = 0;

      while ((idx = content.indexOf("Deobf.decrypt(\"", idx)) != -1) {
         int start = idx + "Deobf.decrypt(\"".length();
         int end = start;
         StringBuilder raw = new StringBuilder();

         while (end < content.length()) {
            char c = content.charAt(end);
            if (c == '\\' && end + 5 < content.length() && content.charAt(end + 1) == 'u') {
               String hex = content.substring(end + 2, end + 6);
               raw.append((char)Integer.parseInt(hex, 16));
               end += 6;
            } else {
               if (c == '"') {
                  break;
               }

               raw.append(c);
               end++;
            }
         }

         String encrypted = raw.toString();
         String decrypted = Deobf.decrypt(encrypted);
         System.out.println(decrypted);
         idx = end + 1;
      }
   }
}
