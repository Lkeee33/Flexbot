package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.lockerinteraction.model.common.CommandType;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class Command {

    @SerializedName(WeightUnit.TONS)
    private CommandType type;

    @SerializedName("v")
    private String value;

    public static class CommandBuilder {
        private CommandType type;
        private String value;

        public Command build() {
            return new Command(this.type, this.value);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Command.CommandBuilder(type=");
            sb.append(this.type);
            sb.append(", value=");
            return G$$ExternalSyntheticOutline0.m(sb, this.value, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public CommandBuilder type(CommandType commandType) {
            if (commandType == null) {
                throw new NullPointerException("type is marked non-null but is null");
            }
            this.type = commandType;
            return this;
        }

        public CommandBuilder value(String str) {
            if (str == null) {
                throw new NullPointerException("value is marked non-null but is null");
            }
            this.value = str;
            return this;
        }
    }

    public Command(CommandType commandType, String str) {
        if (commandType == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.type = commandType;
        this.value = str;
    }

    public static CommandBuilder builder() {
        return new CommandBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Command;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Command)) {
            return false;
        }
        Command command = (Command) obj;
        if (!command.canEqual(this)) {
            return false;
        }
        CommandType type = getType();
        CommandType type2 = command.getType();
        if (type != null ? !type.equals(type2) : type2 != null) {
            return false;
        }
        String value = getValue();
        String value2 = command.getValue();
        return value != null ? value.equals(value2) : value2 == null;
    }

    public CommandType getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        CommandType type = getType();
        int iHashCode = type == null ? 43 : type.hashCode();
        String value = getValue();
        return ((iHashCode + 59) * 59) + (value != null ? value.hashCode() : 43);
    }

    public String toString() {
        return "Command(type=" + getType() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
