package com.amazon.rabbit.android.presentation.loadingscreen;

import android.os.CountDownTimer;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingScreenProgressHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenProgressHelper;", "Landroid/os/CountDownTimer;", "timeoutInMillis", "", "progressInterval", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "<init>", "(JJLcom/amazon/simplex/EventDispatcher;)V", "getDispatcher", "()Lcom/amazon/simplex/EventDispatcher;", "onTick", "", "millisUntilFinished", "onFinish", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoadingScreenProgressHelper extends CountDownTimer {
    public static final int $stable = 8;
    private final EventDispatcher<LoadingScreenEvent> dispatcher;
    private final long timeoutInMillis;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoadingScreenProgressHelper(long j2, long j3, EventDispatcher<? super LoadingScreenEvent> dispatcher) {
        super(j2, j3);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.timeoutInMillis = j2;
        this.dispatcher = dispatcher;
    }

    public final EventDispatcher<LoadingScreenEvent> getDispatcher() {
        return this.dispatcher;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.dispatcher.dispatchEvent(LoadingScreenEvent.TimeoutElapsed.INSTANCE);
    }

    @Override // android.os.CountDownTimer
    public void onTick(long millisUntilFinished) {
        long j2 = this.timeoutInMillis;
        if (j2 <= 0 || millisUntilFinished <= 0) {
            onFinish();
        } else {
            this.dispatcher.dispatchEvent(new LoadingScreenEvent.OnTick((int) (((j2 - millisUntilFinished) / j2) * ((double) 100))));
        }
    }
}
