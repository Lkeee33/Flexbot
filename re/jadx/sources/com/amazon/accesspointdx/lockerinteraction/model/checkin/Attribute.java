package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class Attribute {

    @SerializedName("ism")
    private boolean isMandatory;

    @SerializedName("n")
    private String name;

    public static class AttributeBuilder {
        private boolean isMandatory;
        private String name;

        public Attribute build() {
            return new Attribute(this.name, this.isMandatory);
        }

        public AttributeBuilder isMandatory(boolean z2) {
            this.isMandatory = z2;
            return this;
        }

        public AttributeBuilder name(String str) {
            this.name = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Attribute.AttributeBuilder(name=");
            sb.append(this.name);
            sb.append(", isMandatory=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isMandatory, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public Attribute(String str, boolean z2) {
        this.name = str;
        this.isMandatory = z2;
    }

    public static AttributeBuilder builder() {
        return new AttributeBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Attribute;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Attribute)) {
            return false;
        }
        Attribute attribute = (Attribute) obj;
        if (!attribute.canEqual(this) || isMandatory() != attribute.isMandatory()) {
            return false;
        }
        String name = getName();
        String name2 = attribute.getName();
        return name != null ? name.equals(name2) : name2 == null;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        int i2 = isMandatory() ? 79 : 97;
        String name = getName();
        return ((i2 + 59) * 59) + (name == null ? 43 : name.hashCode());
    }

    public boolean isMandatory() {
        return this.isMandatory;
    }

    public String toString() {
        return "Attribute(name=" + getName() + ", isMandatory=" + isMandatory() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
