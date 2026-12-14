package com.amazon.rabbit.android.data.sync;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncIntervalFactory.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SyncIntervalFactory;", "", "remoteConfig", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "getSyncInterval", "Lcom/amazon/rabbit/android/data/sync/SyncInterval;", "syncIntervalType", "Lcom/amazon/rabbit/android/data/sync/SyncIntervalType;", "getPriorityInterval", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SyncIntervalFactory {
    public static final int $stable = 8;
    private final RemoteConfigFacade remoteConfig;

    /* JADX INFO: compiled from: SyncIntervalFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SyncIntervalType.values().length];
            try {
                iArr[SyncIntervalType.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SyncIntervalType.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SyncIntervalType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SyncIntervalType.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public SyncIntervalFactory(RemoteConfigFacade remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.remoteConfig = remoteConfig;
    }

    private final long getPriorityInterval() {
        Double doubleValue = this.remoteConfig.getDoubleValue(RemoteFeature.PRIORITY_SYNC_FREQUENCY);
        return TimeUnit.SECONDS.toMillis(doubleValue != null ? (long) doubleValue.doubleValue() : 30L);
    }

    public final SyncInterval getSyncInterval(SyncIntervalType syncIntervalType) {
        Intrinsics.checkNotNullParameter(syncIntervalType, "syncIntervalType");
        int i2 = WhenMappings.$EnumSwitchMapping$0[syncIntervalType.ordinal()];
        if (i2 == 1) {
            TimeUnit timeUnit = TimeUnit.MINUTES;
            return new SyncInterval(timeUnit.toMillis(1L), timeUnit.toMillis(10L), timeUnit.toMillis(2L));
        }
        if (i2 == 2) {
            return new SyncInterval(TimeUnit.SECONDS.toMillis(5L), TimeUnit.MINUTES.toMillis(15L), 0L);
        }
        if (i2 == 3) {
            TimeUnit timeUnit2 = TimeUnit.MINUTES;
            return new SyncInterval(timeUnit2.toMillis(2L), timeUnit2.toMillis(5L), getPriorityInterval());
        }
        if (i2 == 4) {
            return new SyncInterval(500L, TimeUnit.MINUTES.toMillis(2L), getPriorityInterval());
        }
        throw new NoWhenBranchMatchedException();
    }
}
