package com.scandit.datacapture.core.internal.sdk.engine;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativePropertyDataString {
    final String defaultValue;
    final ArrayList<String> supportedValues;

    public NativePropertyDataString(String str, ArrayList<String> arrayList) {
        this.defaultValue = str;
        this.supportedValues = arrayList;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public ArrayList<String> getSupportedValues() {
        return this.supportedValues;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativePropertyDataString{defaultValue=");
        sb.append(this.defaultValue);
        sb.append(",supportedValues=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.supportedValues, VectorFormat.DEFAULT_SUFFIX);
    }
}
