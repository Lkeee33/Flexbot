package com.amazon.rabbit.android.data.deg;

import kotlin.Metadata;

/* JADX INFO: compiled from: DatabaseExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0001¨\u0006\u0005"}, d2 = {"toBool", "", "", "toLong", "", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DatabaseExtensionsKt {
    public static final boolean toBool(int i2) {
        return i2 == 1;
    }

    public static final long toLong(boolean z2) {
        return z2 ? 1L : 0L;
    }
}
