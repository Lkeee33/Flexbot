package com.amazon.flex.scheduling.utils.timer;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Timer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\fJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/utils/timer/Timer;", "", "start", "", "cancel", "addTimerCallbackAsWeakReference", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/flex/scheduling/utils/timer/Timer$TimerCallback;", "calculateTimeRemaining", "", "resetCallbacks", "TimerCallback", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Timer {

    /* JADX INFO: compiled from: Timer.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/utils/timer/Timer$TimerCallback;", "", "<init>", "()V", "onTick", "", "millisUntilFinished", "", "onFinish", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class TimerCallback {
        public static final int $stable = 0;

        public void onFinish() {
        }

        public void onTick(long millisUntilFinished) {
        }
    }

    boolean addTimerCallbackAsWeakReference(TimerCallback callback);

    long calculateTimeRemaining();

    void cancel();

    void resetCallbacks();

    void start();
}
