package com.amplifyframework.ui.liveness.ui;

import androidx.compose.runtime.Composer;
import com.amazon.lastmile.mobile.workflow.ScreenProgressOverlayKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class RecordingIndicatorKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ RecordingIndicatorKt$$ExternalSyntheticLambda2(int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i3 = this.f$0;
        switch (i2) {
            case 0:
                return RecordingIndicatorKt.RecordingIndicatorPreview$lambda$3(i3, composer, iIntValue);
            default:
                return ScreenProgressOverlayKt.ScreenProgressOverlay$lambda$2(i3, composer, iIntValue);
        }
    }
}
