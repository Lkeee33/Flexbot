package com.google.common.util.concurrent;

import androidx.camera.video.internal.BufferProvider;
import androidx.camera.video.internal.audio.AudioSource;
import com.amazon.rabbit.android.guidance.RabbitGuidanceType;
import com.amazon.rabbit.android.presentation.scan.PickupScanFragmentWithRecyclerView;
import com.google.common.base.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class Callables$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Callables$$ExternalSyntheticLambda3(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Callables.lambda$threadRenaming$3((Supplier) this.f$0, (Runnable) this.f$1);
                break;
            case 1:
                ((AudioSource) this.f$0).lambda$setBufferProvider$0((BufferProvider) this.f$1);
                break;
            default:
                PickupScanFragmentWithRecyclerView.showLoadingVehicleGuidance$lambda$2((PickupScanFragmentWithRecyclerView) this.f$0, (RabbitGuidanceType) this.f$1);
                break;
        }
    }
}
