package com.withpersona.sdk2.commonmark.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes19.dex */
public final class Delimiter {
    public final boolean canClose;
    public final boolean canOpen;
    public final ArrayList characters;
    public final char delimiterChar;
    public Delimiter next;
    public final int originalLength;
    public Delimiter previous;

    public Delimiter(ArrayList arrayList, char c2, boolean z2, boolean z3, Delimiter delimiter) {
        this.characters = arrayList;
        this.delimiterChar = c2;
        this.canOpen = z2;
        this.canClose = z3;
        this.previous = delimiter;
        this.originalLength = arrayList.size();
    }
}
