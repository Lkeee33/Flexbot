package com.amazon.geo.mapsv2.internal.mapbox;

import androidx.dynamicanimation.animation.AnimationHandler;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import com.amplifyframework.predictions.aws.operation.AWSIdentifyOperation;
import com.google.androidbrowserhelper.trusted.QualityEnforcer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MarkerManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MarkerManager$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MarkerManager.updateMarkers$lambda$0((MarkerManager) obj);
                break;
            case 1:
                ((AnimationHandler) obj).lambda$new$0();
                break;
            case 2:
                ((DeliveryActivity) obj).lambda$complete$16();
                break;
            case 3:
                ((AWSIdentifyOperation) obj).lambda$startCelebritiesDetection$0();
                break;
            default:
                QualityEnforcer.lambda$new$0((String) obj);
                break;
        }
    }
}
