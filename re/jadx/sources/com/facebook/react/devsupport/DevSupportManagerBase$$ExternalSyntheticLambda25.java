package com.facebook.react.devsupport;

import com.swmansion.reanimated.keyboard.WindowsInsetsManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DevSupportManagerBase$$ExternalSyntheticLambda25 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ DevSupportManagerBase$$ExternalSyntheticLambda25(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DevSupportManagerBase.setHotModuleReplacementEnabled$lambda$34((DevSupportManagerBase) this.f$0, this.f$1);
                break;
            default:
                ((WindowsInsetsManager) this.f$0).lambda$updateWindowDecor$0(this.f$1);
                break;
        }
    }
}
