package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzam implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (zzw.zza(getKey(), entry.getKey()) && zzw.zza(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return Exif$$ExternalSyntheticOutline0.m(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }
}
