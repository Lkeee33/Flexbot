package com.google.inject.internal.asm;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$Handle, reason: invalid class name */
/* JADX INFO: compiled from: Handle.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$Handle {
    public final String descriptor;
    public final boolean isInterface;
    public final String name;
    public final String owner;
    public final int tag;

    public C$Handle(String str, int i2, String str2, String str3, boolean z2) {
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
        if (!(obj instanceof C$Handle)) {
            return false;
        }
        C$Handle c$Handle = (C$Handle) obj;
        return this.tag == c$Handle.tag && this.isInterface == c$Handle.isInterface && this.owner.equals(c$Handle.owner) && this.name.equals(c$Handle.name) && this.descriptor.equals(c$Handle.descriptor);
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
