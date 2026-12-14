package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RemoveUtteranceEnhancement {
    final long mPointIndex;
    final String mText;

    public RemoveUtteranceEnhancement(long j2, String str) {
        this.mPointIndex = j2;
        this.mText = str;
    }

    public long getPointIndex() {
        return this.mPointIndex;
    }

    public String getText() {
        return this.mText;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RemoveUtteranceEnhancement{mPointIndex=");
        sb.append(this.mPointIndex);
        sb.append(",mText=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mText, VectorFormat.DEFAULT_SUFFIX);
    }
}
