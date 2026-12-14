package com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview;

import android.content.Context;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.module.spark.data.SparkScanStateManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class t extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f5424a;

    public t(F container, SparkScanStateManager stateManager) {
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        w touchListener = new w(context, stateManager, container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        Intrinsics.checkNotNullParameter(touchListener, "touchListener");
        super(container.getContext());
        this.f5424a = touchListener;
        setBackgroundColor(0);
        s sVar = new s(this);
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        touchListener.f5428c = sVar;
        setOnTouchListener(touchListener);
    }
}
