package com.facebook.react.devsupport;

import com.amazon.rabbitjj.jackjack.rabbit.JackJackConnectionFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class LogBoxModule$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LogBoxModule$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LogBoxModule.show$lambda$0((LogBoxModule) obj);
                break;
            default:
                JackJackConnectionFragment.onViewCreated$lambda$0((JackJackConnectionFragment) obj);
                break;
        }
    }
}
