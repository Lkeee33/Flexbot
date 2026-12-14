package com.facebook.react.modules.appearance;

import com.amazon.rabbitjj.whatsnew.WhatsNewModal;
import com.scandit.datacapture.barcode.count.capture.map.BarcodeSpatialGridEditorView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class AppearanceModule$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AppearanceModule$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                AppearanceModule.setColorScheme$lambda$1((String) obj);
                break;
            case 1:
                WhatsNewModal.access$fitPagerHeightToCurrentPage((WhatsNewModal) obj);
                break;
            default:
                BarcodeSpatialGridEditorView.a((BarcodeSpatialGridEditorView) obj);
                break;
        }
    }
}
