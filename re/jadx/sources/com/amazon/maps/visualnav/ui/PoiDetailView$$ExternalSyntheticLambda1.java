package com.amazon.maps.visualnav.ui;

import androidx.camera.core.SafeCloseImageReaderProxy;
import com.amazon.rabbit.android.react.NativeToolbarModuleModule;
import com.facebook.react.modules.core.ReactChoreographer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PoiDetailView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PoiDetailView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                PoiDetailView.showView$lambda$1$0((Function0) obj);
                break;
            case 1:
                ((SafeCloseImageReaderProxy) obj).safeClose();
                break;
            case 2:
                NativeToolbarModuleModule.showHelpOptions$lambda$0((NativeToolbarModuleModule) obj);
                break;
            default:
                ReactChoreographer.postFrameCallbackOnChoreographer$lambda$6((ReactChoreographer) obj);
                break;
        }
    }
}
