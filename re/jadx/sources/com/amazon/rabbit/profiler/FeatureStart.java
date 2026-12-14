package com.amazon.rabbit.profiler;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureSwitch.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/profiler/FeatureStart;", "Lcom/amazon/rabbit/profiler/FeatureSwitch;", "context", "Landroid/content/Context;", "listener", "Lcom/amazon/rabbit/profiler/FeatureSwitchListener;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/profiler/FeatureSwitchListener;)V", "processAction", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeatureStart extends FeatureSwitch {
    public static final int $stable = 8;
    private final Context context;
    private final FeatureSwitchListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureStart(Context context, FeatureSwitchListener listener) {
        super(context, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.listener = listener;
    }

    @Override // com.amazon.rabbit.profiler.FeatureSwitch
    public void processAction() {
        this.listener.startFeature(this.context);
    }
}
