package com.google.common.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class LineBuffer {
    public StringBuilder line = new StringBuilder();
    public boolean sawReturn;

    public final void finishLine(boolean z2) throws IOException {
        handleLine(this.line.toString());
        this.line = new StringBuilder();
        this.sawReturn = false;
    }

    public abstract void handleLine(String str) throws IOException;
}
