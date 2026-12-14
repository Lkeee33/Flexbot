package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.lockerinteraction.model.common.Slot;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class CheckInSlot extends Slot {

    @SerializedName("att")
    private List<String> attributes;

    @SerializedName("cmds")
    private List<Command> commands;

    @SerializedName("dim")
    private Long dimensionId;

    @SerializedName("oc")
    private Boolean isOccupied;

    @SerializedName("lid")
    private String localSlotId;

    public static class CheckInSlotBuilder {
        private List<String> attributes;
        private List<Command> commands;
        private Long dimensionId;
        private String id;
        private Boolean isOccupied;
        private String localSlotId;

        public CheckInSlotBuilder attributes(List<String> list) {
            this.attributes = list;
            return this;
        }

        public CheckInSlot build() {
            return new CheckInSlot(this.id, this.isOccupied, this.dimensionId, this.attributes, this.commands, this.localSlotId);
        }

        public CheckInSlotBuilder commands(List<Command> list) {
            this.commands = list;
            return this;
        }

        public CheckInSlotBuilder dimensionId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("dimensionId is marked non-null but is null");
            }
            this.dimensionId = l2;
            return this;
        }

        public CheckInSlotBuilder id(String str) {
            this.id = str;
            return this;
        }

        public CheckInSlotBuilder isOccupied(Boolean bool) {
            this.isOccupied = bool;
            return this;
        }

        public CheckInSlotBuilder localSlotId(String str) {
            if (str == null) {
                throw new NullPointerException("localSlotId is marked non-null but is null");
            }
            this.localSlotId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CheckInSlot.CheckInSlotBuilder(id=");
            sb.append(this.id);
            sb.append(", isOccupied=");
            sb.append(this.isOccupied);
            sb.append(", dimensionId=");
            sb.append(this.dimensionId);
            sb.append(", attributes=");
            sb.append(this.attributes);
            sb.append(", commands=");
            sb.append(this.commands);
            sb.append(", localSlotId=");
            return G$$ExternalSyntheticOutline0.m(sb, this.localSlotId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public CheckInSlot(String str, Boolean bool, Long l2, List<String> list, List<Command> list2, String str2) {
        super(str);
        if (l2 == null) {
            throw new NullPointerException("dimensionId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("localSlotId is marked non-null but is null");
        }
        this.dimensionId = l2;
        this.attributes = list;
        this.commands = list2;
        this.localSlotId = str2;
        this.isOccupied = bool;
    }

    public static CheckInSlotBuilder builder() {
        return new CheckInSlotBuilder();
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public boolean canEqual(Object obj) {
        return obj instanceof CheckInSlot;
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckInSlot)) {
            return false;
        }
        CheckInSlot checkInSlot = (CheckInSlot) obj;
        if (!checkInSlot.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        Long dimensionId = getDimensionId();
        Long dimensionId2 = checkInSlot.getDimensionId();
        if (dimensionId != null ? !dimensionId.equals(dimensionId2) : dimensionId2 != null) {
            return false;
        }
        Boolean isOccupied = getIsOccupied();
        Boolean isOccupied2 = checkInSlot.getIsOccupied();
        if (isOccupied != null ? !isOccupied.equals(isOccupied2) : isOccupied2 != null) {
            return false;
        }
        List<String> attributes = getAttributes();
        List<String> attributes2 = checkInSlot.getAttributes();
        if (attributes != null ? !attributes.equals(attributes2) : attributes2 != null) {
            return false;
        }
        List<Command> commands = getCommands();
        List<Command> commands2 = checkInSlot.getCommands();
        if (commands != null ? !commands.equals(commands2) : commands2 != null) {
            return false;
        }
        String localSlotId = getLocalSlotId();
        String localSlotId2 = checkInSlot.getLocalSlotId();
        return localSlotId != null ? localSlotId.equals(localSlotId2) : localSlotId2 == null;
    }

    public List<String> getAttributes() {
        return this.attributes;
    }

    public List<Command> getCommands() {
        return this.commands;
    }

    public Long getDimensionId() {
        return this.dimensionId;
    }

    public Boolean getIsOccupied() {
        return this.isOccupied;
    }

    public String getLocalSlotId() {
        return this.localSlotId;
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public int hashCode() {
        int iHashCode = super.hashCode();
        Long dimensionId = getDimensionId();
        int iHashCode2 = (iHashCode * 59) + (dimensionId == null ? 43 : dimensionId.hashCode());
        Boolean isOccupied = getIsOccupied();
        int iHashCode3 = (iHashCode2 * 59) + (isOccupied == null ? 43 : isOccupied.hashCode());
        List<String> attributes = getAttributes();
        int iHashCode4 = (iHashCode3 * 59) + (attributes == null ? 43 : attributes.hashCode());
        List<Command> commands = getCommands();
        int i2 = iHashCode4 * 59;
        int iHashCode5 = commands == null ? 43 : commands.hashCode();
        String localSlotId = getLocalSlotId();
        return ((i2 + iHashCode5) * 59) + (localSlotId != null ? localSlotId.hashCode() : 43);
    }

    @Override // com.amazon.accesspointdx.lockerinteraction.model.common.Slot
    public String toString() {
        return "CheckInSlot(super=" + super.toString() + ", dimensionId=" + getDimensionId() + ", attributes=" + getAttributes() + ", commands=" + getCommands() + ", isOccupied=" + getIsOccupied() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
