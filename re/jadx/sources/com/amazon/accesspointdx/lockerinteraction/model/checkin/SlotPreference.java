package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class SlotPreference {

    @SerializedName("at")
    private List<Attribute> attributes;

    @SerializedName("dim")
    private Long dimensionId;

    public static class SlotPreferenceBuilder {
        private List<Attribute> attributes;
        private Long dimensionId;

        public SlotPreferenceBuilder attributes(List<Attribute> list) {
            this.attributes = list;
            return this;
        }

        public SlotPreference build() {
            return new SlotPreference(this.dimensionId, this.attributes);
        }

        public SlotPreferenceBuilder dimensionId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("dimensionId is marked non-null but is null");
            }
            this.dimensionId = l2;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SlotPreference.SlotPreferenceBuilder(dimensionId=");
            sb.append(this.dimensionId);
            sb.append(", attributes=");
            return D$$ExternalSyntheticOutline0.m(sb, this.attributes, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SlotPreference(Long l2, List<Attribute> list) {
        if (l2 == null) {
            throw new NullPointerException("dimensionId is marked non-null but is null");
        }
        this.dimensionId = l2;
        this.attributes = list;
    }

    public static SlotPreferenceBuilder builder() {
        return new SlotPreferenceBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SlotPreference;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SlotPreference)) {
            return false;
        }
        SlotPreference slotPreference = (SlotPreference) obj;
        if (!slotPreference.canEqual(this)) {
            return false;
        }
        Long dimensionId = getDimensionId();
        Long dimensionId2 = slotPreference.getDimensionId();
        if (dimensionId != null ? !dimensionId.equals(dimensionId2) : dimensionId2 != null) {
            return false;
        }
        List<Attribute> attributes = getAttributes();
        List<Attribute> attributes2 = slotPreference.getAttributes();
        return attributes != null ? attributes.equals(attributes2) : attributes2 == null;
    }

    public List<Attribute> getAttributes() {
        return this.attributes;
    }

    public Long getDimensionId() {
        return this.dimensionId;
    }

    public int hashCode() {
        Long dimensionId = getDimensionId();
        int iHashCode = dimensionId == null ? 43 : dimensionId.hashCode();
        List<Attribute> attributes = getAttributes();
        return ((iHashCode + 59) * 59) + (attributes != null ? attributes.hashCode() : 43);
    }

    public String toString() {
        return "SlotPreference(dimensionId=" + getDimensionId() + ", attributes=" + getAttributes() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
