package com.facebook.react.animated;

import com.facebook.react.uimanager.events.Event;
import com.scandit.datacapture.core.capture.DataCaptureContext;
import com.scandit.datacapture.core.capture.DataCaptureMode;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NativeAnimatedNodesManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ NativeAnimatedNodesManager$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((NativeAnimatedNodesManager) this.f$0).handleEvent((Event) this.f$1);
                break;
            case 1:
                super/*com.squareup.otto.Bus*/.unregister(this.f$1);
                break;
            default:
                DataCaptureContext.c((DataCaptureContext) this.f$0, (DataCaptureMode) this.f$1);
                break;
        }
    }
}
