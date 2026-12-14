package com.amazon.rabbit.android.keyforbusiness.lockbox.common;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.common.di.TimeSourceQualifier;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: LockboxUnlockTimeStore.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxUnlockTimeStore;", "", "timeSource", "Lkotlin/time/TimeSource;", "<init>", "(Lkotlin/time/TimeSource;)V", "unlockTimeMark", "Lkotlin/time/TimeMark;", "recordUnlockTime", "", "getUnlockTimeMark", "clear", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LockboxUnlockTimeStore {
    public static final int $stable = 8;
    private final TimeSource timeSource;
    private volatile TimeMark unlockTimeMark;

    @Inject
    public LockboxUnlockTimeStore(@TimeSourceQualifier TimeSource timeSource) {
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        this.timeSource = timeSource;
    }

    public final void clear() {
        this.unlockTimeMark = null;
    }

    public final TimeMark getUnlockTimeMark() {
        return this.unlockTimeMark;
    }

    public final void recordUnlockTime() {
        this.unlockTimeMark = this.timeSource.markNow();
    }
}
