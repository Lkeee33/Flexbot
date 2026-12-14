package com.amazon.rabbit.android.data.region.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class Attribute {
    private final String name;
    private final String value;

    public Attribute(String str, String str2) {
        this.name = (String) Preconditions.checkNotNull(str, "name must be provided");
        this.value = (String) Preconditions.checkNotNull(str2, "value must be provided");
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
        if (!attribute.canEqual(this)) {
            return false;
        }
        String name = getName();
        String name2 = attribute.getName();
        if (name != null ? !name.equals(name2) : name2 != null) {
            return false;
        }
        String value = getValue();
        String value2 = attribute.getValue();
        return value != null ? value.equals(value2) : value2 == null;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        String name = getName();
        int iHashCode = name == null ? 43 : name.hashCode();
        String value = getValue();
        return ((iHashCode + 59) * 59) + (value != null ? value.hashCode() : 43);
    }

    public String toString() {
        return "Attribute(name=" + getName() + ", value=" + getValue() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
