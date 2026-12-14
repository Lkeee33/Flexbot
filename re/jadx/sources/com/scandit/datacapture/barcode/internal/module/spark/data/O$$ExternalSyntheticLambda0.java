package com.scandit.datacapture.barcode.internal.module.spark.data;

import androidx.camera.video.internal.encoder.EncoderCallback;
import com.amazon.visualnav.internal.ui.tripsafety.safetycues.SafetyCueChipLabelView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class O$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ O$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ O$$ExternalSyntheticLambda0(Function0 function0) {
        this.$r8$classId = 0;
        this.f$0 = (Lambda) function0;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                O.c((Lambda) obj);
                break;
            case 1:
                ((EncoderCallback) obj).onEncodeStart();
                break;
            default:
                ((SafetyCueChipLabelView) obj).requestLayout();
                break;
        }
    }
}
