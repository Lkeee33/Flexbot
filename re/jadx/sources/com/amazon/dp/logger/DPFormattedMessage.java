package com.amazon.dp.logger;

import defpackage.MetricSchema$$ExternalSyntheticOutline3;

/* JADX INFO: loaded from: classes23.dex */
public class DPFormattedMessage {
    private final String mFormattedString;
    private Throwable mThrowable;

    public DPFormattedMessage(String str, String str2, Object... objArr) {
        this.mFormattedString = toDPFormat(str, str2, objArr);
        if (objArr.length <= 0 || !(objArr[objArr.length - 1] instanceof Throwable)) {
            return;
        }
        setThrowable((Throwable) objArr[objArr.length - 1]);
    }

    public static String toDPFormat(String str, String str2, Object... objArr) {
        int length = objArr.length;
        if (str == null) {
            str = "<null>";
        }
        if (str2 == null) {
            str2 = "<null>";
        }
        StringBuilder sb = new StringBuilder((length * 40) + str2.length() + str.length());
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, " - ", str2, ";");
        if (length > 0 && (objArr[length - 1] instanceof Throwable)) {
            length--;
        }
        for (int i2 = 0; i2 < length; i2 += 2) {
            if (i2 > 0) {
                sb.append(",");
            }
            sb.append(" ");
            sb.append(objArr[i2]);
            int i3 = i2 + 1;
            if (i3 < length) {
                sb.append(": ");
                sb.append(objArr[i3]);
            }
        }
        return sb.toString();
    }

    public Throwable getThrowable() {
        return this.mThrowable;
    }

    public void setThrowable(Throwable th) {
        this.mThrowable = th;
    }

    public String toString() {
        return this.mFormattedString;
    }
}
