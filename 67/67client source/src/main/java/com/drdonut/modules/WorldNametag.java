package com.drdonut.modules;

record WorldNametag(double distance, double worldX, double worldY, double worldZ, String displayName, String suffixText, int accentColor, float healthFraction, float renderScale, float alpha) {

    public double dist() {
        return this.distance;
    }

    public double wx() {
        return this.worldX;
    }

    public double wy() {
        return this.worldY;
    }

    public double wz() {
        return this.worldZ;
    }

    public String name() {
        return this.displayName;
    }

    public String suffix() {
        return this.suffixText;
    }

    public int accent() {
        return this.accentColor;
    }

    public float healthFrac() {
        return this.healthFraction;
    }

    public float scale() {
        return this.renderScale;
    }

    public float opacity() {
        return this.alpha;
    }
}
