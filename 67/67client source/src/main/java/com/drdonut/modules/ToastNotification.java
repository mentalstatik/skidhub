package com.drdonut.modules;

class ToastNotification {

    final String title;

    final String subtitle;

    final WeatherCondition weather;

    final boolean active;

    final long createdAtNanos = System.nanoTime();

    final EasedFloat enterAnimation = new EasedFloat(220.0F, 0.0F, EasingFunction.EASE_OUT_CUBIC);

    ToastNotification(String title, String subtitle, WeatherCondition weather, boolean active) {
        this.title = title;
        this.subtitle = subtitle;
        this.weather = weather;
        this.active = active;
        this.enterAnimation.setTarget(1.0F);
    }
}
