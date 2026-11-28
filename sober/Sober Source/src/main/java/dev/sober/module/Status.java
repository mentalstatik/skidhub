package dev.sober.module;

import java.util.List;

public interface Status {
   String statusTitle();

   List<Status.Row> statusRows();

   String statusDescription();

   record Row(String title, String detail, String badge, int badgeColor, String link) {
   }
}
