package com.amazon.ion.impl;

/* JADX INFO: loaded from: classes24.dex */
class Marker {
    long endIndex;
    long startIndex;
    IonTypeID typeId = null;

    public Marker(int i2, int i3) {
        this.startIndex = i2;
        this.endIndex = i2 + i3;
    }

    public String toString() {
        return String.format("%s[%d:%d]", this.typeId, Long.valueOf(this.startIndex), Long.valueOf(this.endIndex));
    }
}
