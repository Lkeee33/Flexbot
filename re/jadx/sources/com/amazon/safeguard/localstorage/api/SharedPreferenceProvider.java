package com.amazon.safeguard.localstorage.api;

import kotlin.Metadata;

/* JADX INFO: compiled from: SharedPreferenceProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\nH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\rH&J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0012H&J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/localstorage/api/SharedPreferenceProvider;", "", "readLong", "", "key", "", "writeLong", "", "value", "readBoolean", "", "writeBoolean", "readInt", "", "writeInt", "readString", "writeString", "readFloat", "", "writeFloat", "removeCachedValue", "local-storage-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SharedPreferenceProvider {
    boolean readBoolean(String key);

    float readFloat(String key);

    int readInt(String key);

    long readLong(String key);

    String readString(String key);

    void removeCachedValue(String key);

    void writeBoolean(String key, boolean value);

    void writeFloat(String key, float value);

    void writeInt(String key, int value);

    void writeLong(String key, long value);

    void writeString(String key, String value);
}
