package com.amazon.rabbit.platform.demo.activity;

import androidx.lifecycle.Observer;
import com.amazon.rabbit.android.data.config.GatewayConfigManagerImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class PairingCodeActivity$$ExternalSyntheticLambda2 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PairingCodeActivity$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                ((PairingCodeActivity) obj2).launchService();
                break;
            default:
                ((GatewayConfigManagerImpl) obj2).lambda$new$2((String) obj);
                break;
        }
    }
}
