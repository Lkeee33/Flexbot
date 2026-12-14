package com.scandit.datacapture.core.internal.sdk.engine;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativePropertyDataBool {
    final boolean defaultValue;

    public NativePropertyDataBool(boolean z2) {
        this.defaultValue = z2;
    }

    public boolean getDefaultValue() {
        return this.defaultValue;
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(new StringBuilder("NativePropertyDataBool{defaultValue="), this.defaultValue, VectorFormat.DEFAULT_SUFFIX);
    }
}
