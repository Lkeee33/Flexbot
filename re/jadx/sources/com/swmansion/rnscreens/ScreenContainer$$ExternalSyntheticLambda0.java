package com.swmansion.rnscreens;

import com.facebook.react.devsupport.DevSupportManagerBase;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ScreenContainer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScreenContainer$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((ScreenContainer) obj).performUpdates();
                break;
            case 1:
                ((ScheduledFuture) obj).cancel(true);
                break;
            case 2:
                ((Function0) obj).invoke();
                break;
            default:
                ((DevSupportManagerBase) obj).handleReloadJS();
                break;
        }
    }
}
