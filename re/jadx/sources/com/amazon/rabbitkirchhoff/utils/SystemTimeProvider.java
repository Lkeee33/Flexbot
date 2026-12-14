package com.amazon.rabbitkirchhoff.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: KirchhoffTimeProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbitkirchhoff/utils/SystemTimeProvider;", "Lcom/amazon/rabbitkirchhoff/utils/KirchhoffTimeProvider;", "<init>", "()V", "currentTimeMillis", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SystemTimeProvider implements KirchhoffTimeProvider {
    @Override // com.amazon.rabbitkirchhoff.utils.KirchhoffTimeProvider
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
