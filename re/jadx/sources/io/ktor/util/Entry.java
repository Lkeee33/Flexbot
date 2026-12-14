package io.ktor.util;

import com.amazon.rabbit.android.error.ErrorCode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: CaseInsensitiveMap.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Entry<Key, Value> implements Map.Entry<Key, Value>, KMutableMap.Entry {
    public final Key key;
    public Value value;

    public Entry(Key key, Value value) {
        this.key = key;
        this.value = value;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Map.Entry)) {
            Map.Entry entry = (Map.Entry) obj;
            if (Intrinsics.areEqual(entry.getKey(), this.key) && Intrinsics.areEqual(entry.getValue(), this.value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Key getKey() {
        return this.key;
    }

    @Override // java.util.Map.Entry
    public final Value getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Key key = this.key;
        Intrinsics.checkNotNull(key);
        int iHashCode = key.hashCode() + ErrorCode.SYNC_EES;
        Value value = this.value;
        Intrinsics.checkNotNull(value);
        return value.hashCode() + iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Value setValue(Value value) {
        this.value = value;
        return value;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.key);
        sb.append('=');
        sb.append(this.value);
        return sb.toString();
    }
}
