package com.amazon.rabbit.android.polaroid.gate;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolaroidGate.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/polaroid/gate/PolaroidGate;", "", "dataSource", "Lcom/amazon/rabbit/android/polaroid/gate/PolaroidDataSource;", "<init>", "(Lcom/amazon/rabbit/android/polaroid/gate/PolaroidDataSource;)V", "isPolaroidStateMachineEnabled", "", "isPolaroidEnabled", "isSiteMapPolaroidEnabled", "isTedpPolaroidEnabled", "RabbitAndroidPolaroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PolaroidGate {
    private final PolaroidDataSource dataSource;

    @Inject
    public PolaroidGate(PolaroidDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
    }

    public boolean isPolaroidEnabled() {
        return this.dataSource.isPolaroidEnabled();
    }

    public boolean isPolaroidStateMachineEnabled() {
        return this.dataSource.isPolaroidStateMachineEnabled();
    }

    public boolean isSiteMapPolaroidEnabled() {
        return this.dataSource.isSiteMapPolaroidEnabled();
    }

    public boolean isTedpPolaroidEnabled() {
        return this.dataSource.isTedpPolaroidEnabled();
    }
}
