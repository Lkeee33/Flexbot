package com.amazon.rabbit.android.polaroid.gate;

import kotlin.Metadata;

/* JADX INFO: compiled from: PolaroidDataSource.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/polaroid/gate/PolaroidDataSource;", "", "isPolaroidStateMachineEnabled", "", "isPolaroidEnabled", "isSiteMapPolaroidEnabled", "isTedpPolaroidEnabled", "RabbitAndroidPolaroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PolaroidDataSource {
    boolean isPolaroidEnabled();

    boolean isPolaroidStateMachineEnabled();

    boolean isSiteMapPolaroidEnabled();

    boolean isTedpPolaroidEnabled();
}
