package org.objectweb.asm;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
public final class Handle {
    public final String descriptor;
    public final boolean isInterface;
    public final String name;
    public final String owner;
    public final int tag;

    public Handle(String str, int i2, String str2, String str3, boolean z2) {
        this.tag = i2;
        this.owner = str;
        this.name = str2;
        this.descriptor = str3;
        this.isInterface = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Handle)) {
            return false;
        }
        Handle handle = (Handle) obj;
        return this.tag == handle.tag && this.isInterface == handle.isInterface && this.owner.equals(handle.owner) && this.name.equals(handle.name) && this.descriptor.equals(handle.descriptor);
    }

    public final int hashCode() {
        return (this.descriptor.hashCode() * this.name.hashCode() * this.owner.hashCode()) + this.tag + (this.isInterface ? 64 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.owner);
        sb.append('.');
        sb.append(this.name);
        sb.append(this.descriptor);
        sb.append(" (");
        sb.append(this.tag);
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.isInterface ? " itf" : "", sb);
    }
}
