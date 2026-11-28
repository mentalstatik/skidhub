package padej.soup.api.feature.module.setting.implement;

import java.util.function.Supplier;
import lombok.Generated;
import padej.soup.api.feature.module.setting.Setting;

public class ButtonSetting extends Setting {
    private Runnable runnable;
    private String buttonName;

    public ButtonSetting(String name, String description) {
        super(name, description);
    }

    public ButtonSetting onClick(Runnable action) {
        this.runnable = action;
        return this;
    }

    public ButtonSetting visible(Supplier<Boolean> visible) {
        this.setVisible(visible);
        return this;
    }

    @Override
    public boolean isModified() {
        return false;
    }

    @Override
    public void reset() {
    }

    @Generated
    public Runnable getRunnable() {
        return this.runnable;
    }

    @Generated
    public String getButtonName() {
        return this.buttonName;
    }

    @Generated
    public ButtonSetting setRunnable(Runnable runnable) {
        this.runnable = runnable;
        return this;
    }

    @Generated
    public ButtonSetting setButtonName(String buttonName) {
        this.buttonName = buttonName;
        return this;
    }
// Sourced by 648k.exe
}

