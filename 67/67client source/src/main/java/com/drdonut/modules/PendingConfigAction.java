package com.drdonut.modules;

record PendingConfigAction(ConfigAction action, int slotIndex, String title, String description, String payload) {
}
