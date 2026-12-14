package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public final class zzee {
    public final String info;
    public int position = 0;

    public zzee(String str) {
        this.info = str;
    }

    public final int next() {
        int i2 = this.position;
        this.position = i2 + 1;
        String str = this.info;
        char cCharAt = str.charAt(i2);
        if (cCharAt < 55296) {
            return cCharAt;
        }
        int i3 = cCharAt & 8191;
        int i4 = 13;
        while (true) {
            int i5 = this.position;
            this.position = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                return (cCharAt2 << i4) | i3;
            }
            i3 |= (cCharAt2 & 8191) << i4;
            i4 += 13;
        }
    }
}
