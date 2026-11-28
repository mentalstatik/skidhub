package padej.soup.api.feature.module.exception;

import lombok.Generated;

public final class ModuleException extends RuntimeException {
    private final String message;
    private final String moduleName;

    @Generated
    public ModuleException(String message, String moduleName) {
        this.message = message;
        this.moduleName = moduleName;
    }

    @Generated
    @Override
    public String getMessage() {
        return this.message;
    }

    @Generated
    public String getModuleName() {
        return this.moduleName;
// Sourced by 648k.exe
    }

    @Generated
    @Override
    public String toString() {
        return "ModuleException(message=" + this.getMessage() + ", moduleName=" + this.getModuleName() + ")";
    }

    @Generated
    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ModuleException other)) {
            return false;
        } else if (!other.canEqual(this)) {
            return false;
        } else if (!super.equals(o)) {
            return false;
        } else {
            Object this$message = this.getMessage();
            Object other$message = other.getMessage();
            if (this$message == null ? other$message == null : this$message.equals(other$message)) {
                Object this$moduleName = this.getModuleName();
                Object other$moduleName = other.getModuleName();
                return this$moduleName == null ? other$moduleName == null : this$moduleName.equals(other$moduleName);
            } else {
                return false;
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ModuleException;
    }

    @Generated
    @Override
    public int hashCode() {
        int PRIME = 59;
        int result = super.hashCode();
        Object $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        Object $moduleName = this.getModuleName();
        return result * 59 + ($moduleName == null ? 43 : $moduleName.hashCode());
    }
}

