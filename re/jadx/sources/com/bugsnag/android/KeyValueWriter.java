package com.bugsnag.android;

/* JADX INFO: compiled from: LastRunInfoStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/KeyValueWriter;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class KeyValueWriter {
    public final StringBuilder sb = new StringBuilder();

    public final void add(Object obj, String str) {
        StringBuilder sb = this.sb;
        sb.append(str + '=' + obj);
        sb.append("\n");
    }

    public final String toString() {
        return this.sb.toString();
    }
}
