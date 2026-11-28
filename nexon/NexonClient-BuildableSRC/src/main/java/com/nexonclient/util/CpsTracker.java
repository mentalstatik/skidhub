package com.nexonclient.util;

import java.util.ArrayDeque;
import java.util.Deque;

public final class CpsTracker {
   private static final Deque<Long>[] CLICKS = new Deque[]{new ArrayDeque(), new ArrayDeque()};

   private CpsTracker() {
   }

   public static void onClick(int button) {
      if (button >= 0 && button <= 1) {
         long now = System.nanoTime();
         Deque<Long> deque = CLICKS[button];
         deque.addLast(now);

         while (!deque.isEmpty() && now - deque.peekFirst() > 1000000000L) {
            deque.removeFirst();
         }
      }
   }

   public static int get(int button) {
      if (button >= 0 && button <= 1) {
         long now = System.nanoTime();
         Deque<Long> deque = CLICKS[button];

         while (!deque.isEmpty() && now - deque.peekFirst() > 1000000000L) {
            deque.removeFirst();
         }

         return deque.size();
      } else {
         return 0;
      }
   }
}
