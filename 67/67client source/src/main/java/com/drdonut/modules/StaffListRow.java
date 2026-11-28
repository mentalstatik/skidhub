package com.drdonut.modules;

final class StaffListRow {

    PlayerEntry player;

    final EasedFloat visibilityAnimation = new EasedFloat(220.0F, 0.0F, EasingFunction.EASE_OUT_CUBIC);

    StaffListRow(PlayerEntry playerEntry) {
        this.player = playerEntry;
    }
}
