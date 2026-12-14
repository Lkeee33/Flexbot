package com.amazon.accesspointdxcore.modules.odin.packagemanager.dao;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class PackageAttributeEntity {

    @SerializedName("ism")
    private boolean isMandatory;

    @SerializedName("n")
    private String name;

    public static class PackageAttributeEntityBuilder {
        private boolean isMandatory;
        private String name;

        public PackageAttributeEntity build() {
            return new PackageAttributeEntity(this.name, this.isMandatory);
        }

        public PackageAttributeEntityBuilder isMandatory(boolean z2) {
            this.isMandatory = z2;
            return this;
        }

        public PackageAttributeEntityBuilder name(String str) {
            this.name = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PackageAttributeEntity.PackageAttributeEntityBuilder(name=");
            sb.append(this.name);
            sb.append(", isMandatory=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isMandatory, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public PackageAttributeEntity(String str, boolean z2) {
        this.name = str;
        this.isMandatory = z2;
    }

    public static PackageAttributeEntityBuilder builder() {
        return new PackageAttributeEntityBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof PackageAttributeEntity;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PackageAttributeEntity)) {
            return false;
        }
        PackageAttributeEntity packageAttributeEntity = (PackageAttributeEntity) obj;
        if (!packageAttributeEntity.canEqual(this) || isMandatory() != packageAttributeEntity.isMandatory()) {
            return false;
        }
        String name = getName();
        String name2 = packageAttributeEntity.getName();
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
        return "PackageAttributeEntity(name=" + getName() + ", isMandatory=" + isMandatory() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
