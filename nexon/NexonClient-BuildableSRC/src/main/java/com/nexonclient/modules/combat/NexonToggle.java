package com.nexonclient.modules.combat;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.Module;

final class NexonToggle {
   private NexonToggle() {
   }

   static void off(Module m) {
      if (NexonClient.moduleManager != null) {
         NexonClient.moduleManager.setEnabled(m, false);
      }
   }
}
