package com.amazon.geospatial.offline.elcamino;

import android.os.SystemClock;
import com.amazon.geo.client.navigation.TimerCallback;
import com.amazon.geo.client.navigation.TimerClockType;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ECTimer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/ECTimerTask;", "Ljava/lang/Runnable;", "", "timerId", "Lcom/amazon/geo/client/navigation/TimerCallback;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "<init>", "(ILcom/amazon/geo/client/navigation/TimerCallback;)V", "", "run", "()V", "I", "getTimerId", "()I", "Lcom/amazon/geo/client/navigation/TimerCallback;", "getCallback", "()Lcom/amazon/geo/client/navigation/TimerCallback;", "Lcom/amazon/geo/client/navigation/TimerClockType;", "clockType", "Lcom/amazon/geo/client/navigation/TimerClockType;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ECTimerTask implements Runnable {
    private final TimerCallback callback;
    private final TimerClockType clockType;
    private final int timerId;

    /* JADX INFO: compiled from: ECTimer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimerClockType.values().length];
            try {
                iArr[TimerClockType.WALL_CLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimerClockType.STEADY_CLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ECTimerTask(int i2, TimerCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.timerId = i2;
        this.callback = callback;
        TimerClockType clockType = callback.getClockType();
        Intrinsics.checkNotNullExpressionValue(clockType, "getClockType(...)");
        this.clockType = clockType;
    }

    public final TimerCallback getCallback() {
        return this.callback;
    }

    public final int getTimerId() {
        return this.timerId;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.clockType.ordinal()];
        if (i2 == 1) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            jCurrentTimeMillis = SystemClock.elapsedRealtime();
        }
        this.callback.onTick(jCurrentTimeMillis);
    }
}
