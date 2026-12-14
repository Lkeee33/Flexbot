package com.bugsnag.android;

import android.view.View;
import com.amazon.safeguard.rabbit.atstopsummary.AtStopSummaryLoader;
import com.facebook.react.uimanager.events.FabricEventDispatcher;
import com.withpersona.sdk2.inquiry.steps.ui.UiStepUtils;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class AnrPlugin$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AnrPlugin$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AnrPlugin) obj).initNativePlugin();
                break;
            case 1:
                AtStopSummaryLoader.timeoutRunnable$lambda$0((AtStopSummaryLoader) obj);
                break;
            case 2:
                ((FabricEventDispatcher) obj).cancelDispatchOfBatchedEvents();
                break;
            default:
                UiStepUtils.applyFocus$lambda$10$lambda$9((View) obj);
                break;
        }
    }
}
