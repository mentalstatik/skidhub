package com.drdonut.modules;

record StaffRank(String rankLabel, int rankPriority) {

    public String label() {
        return this.rankLabel;
    }

    public int priority() {
        return this.rankPriority;
    }
}
