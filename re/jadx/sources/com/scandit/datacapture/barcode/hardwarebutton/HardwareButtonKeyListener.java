package com.scandit.datacapture.barcode.hardwarebutton;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.data.safety.telematics.TelematicsManager$$ExternalSyntheticLambda3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@TargetApi(28)
@VisibleForTesting
public final class HardwareButtonKeyListener implements View.OnUnhandledKeyEventListener {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f4011i = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f4013b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f4015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TelematicsManager$$ExternalSyntheticLambda3 f4018h;

    @VisibleForTesting
    public static final class Companion {
    }

    public HardwareButtonKeyListener(int i2, Function1<? super HardwareKeyEvent, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Handler handler = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f4012a = i2;
        this.f4013b = onEvent;
        this.f4014d = 1;
        this.f4015e = handler;
        this.f4018h = new TelematicsManager$$ExternalSyntheticLambda3(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(HardwareButtonKeyListener this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4017g = true;
        this$0.f4013b.invoke(HardwareKeyEvent.LONG_PRESS_START);
    }

    @Override // android.view.View.OnUnhandledKeyEventListener
    public final boolean onUnhandledKeyEvent(View v2, KeyEvent event) {
        Intrinsics.checkNotNullParameter(v2, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int keyCode = event.getKeyCode();
        Handler handler = this.f4015e;
        int i2 = this.f4012a;
        if (keyCode == i2 && event.getAction() == 0 && !this.f4016f) {
            this.f4016f = true;
            this.f4017g = false;
            event.getEventTime();
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(this.f4018h, f4011i);
            return true;
        }
        if (event.getKeyCode() != i2 || event.getAction() != this.f4014d || !this.f4016f) {
            return false;
        }
        boolean z2 = this.f4017g;
        Function1 function1 = this.f4013b;
        if (z2) {
            function1.invoke(HardwareKeyEvent.LONG_PRESS_END);
        } else {
            handler.removeCallbacksAndMessages(null);
            function1.invoke(HardwareKeyEvent.CLICK);
        }
        this.f4016f = false;
        return true;
    }
}
