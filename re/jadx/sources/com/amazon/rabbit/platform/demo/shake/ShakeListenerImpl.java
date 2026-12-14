package com.amazon.rabbit.platform.demo.shake;

import android.content.Context;
import com.amazon.rabbit.platform.demo.activity.PairingCodeActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShakeListenerImpl.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/demo/shake/ShakeListenerImpl;", "Lcom/amazon/rabbit/platform/demo/shake/ShakeDetector$ShakeListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onShake", "", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShakeListenerImpl implements ShakeDetector.ShakeListener {
    private final Context context;

    public ShakeListenerImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.platform.demo.shake.ShakeDetector.ShakeListener
    public void onShake() {
        PairingCodeActivity.INSTANCE.show$RabbitPlatformDemoLib_Android_release(this.context);
    }
}
