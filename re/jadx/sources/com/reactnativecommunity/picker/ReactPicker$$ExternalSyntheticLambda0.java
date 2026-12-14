package com.reactnativecommunity.picker;

import com.amazon.rabbit.android.data.phoneNumber.PhoneNumberStore;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class ReactPicker$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ReactPicker$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ReactPicker.$r8$lambda$z0URvVk_Cwx2qZ4Nt_boVcaPaUM((ReactPicker) obj);
                break;
            default:
                ((PhoneNumberStore) obj).migrateFromPlaintextIfNeeded();
                break;
        }
    }
}
