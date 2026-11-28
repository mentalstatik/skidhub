package com.drdonut.modules;

import java.util.List;
import java.util.Set;

public record StaffDetectionConfig(String detectionMode, Set<String> staffNames, List<String> rankKeywordList, String starSymbols, boolean includeFontIcons, boolean includeVanished) {

    public String mode() {
        return this.detectionMode;
    }

    public Set<String> names() {
        return this.staffNames;
    }

    public List<String> rankKeywords() {
        return this.rankKeywordList;
    }

    public String symbols() {
        return this.starSymbols;
    }

    public boolean fontIcons() {
        return this.includeFontIcons;
    }

    public boolean showVanished() {
        return this.includeVanished;
    }
}
