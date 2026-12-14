package com.google.zxing.oned.rss;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes15.dex */
public class DataCharacter {
    public final int checksumPortion;
    public final int value;

    public DataCharacter(int i2, int i3) {
        this.value = i2;
        this.checksumPortion = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataCharacter)) {
            return false;
        }
        DataCharacter dataCharacter = (DataCharacter) obj;
        return this.value == dataCharacter.value && this.checksumPortion == dataCharacter.checksumPortion;
    }

    public final int hashCode() {
        return this.checksumPortion ^ this.value;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.value);
        sb.append("(");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.checksumPortion, ')');
    }
}
