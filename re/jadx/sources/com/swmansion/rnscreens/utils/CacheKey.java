package com.swmansion.rnscreens.utils;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: ScreenDummyLayoutHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CacheKey {
    public final int fontSize;
    public final boolean isTitleEmpty;

    public CacheKey(int i2, boolean z2) {
        this.fontSize = i2;
        this.isTitleEmpty = z2;
    }

    public static CacheKey copy$default(CacheKey cacheKey, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = cacheKey.fontSize;
        }
        if ((i3 & 2) != 0) {
            z2 = cacheKey.isTitleEmpty;
        }
        cacheKey.getClass();
        return new CacheKey(i2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheKey)) {
            return false;
        }
        CacheKey cacheKey = (CacheKey) obj;
        return this.fontSize == cacheKey.fontSize && this.isTitleEmpty == cacheKey.isTitleEmpty;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isTitleEmpty) + (Integer.hashCode(this.fontSize) * 31);
    }

    public final String toString() {
        return "CacheKey(fontSize=" + this.fontSize + ", isTitleEmpty=" + this.isTitleEmpty + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
