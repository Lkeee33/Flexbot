package androidx.compose.ui.graphics.colorspace;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Rgb$Companion$$ExternalSyntheticLambda4 implements DoubleFunction, SynchronizationGuard.CriticalSection {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Rgb$Companion$$ExternalSyntheticLambda4(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return Integer.valueOf(((EventStore) this.f$0).cleanUp());
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return Rgb.Companion.generateOetf$lambda$0((TransferParameters) this.f$0, d2);
    }
}
