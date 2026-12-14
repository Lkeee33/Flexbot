package com.google.firebase.messaging;

import com.facebook.react.modules.debug.DevSettingsModule;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class FirebaseMessaging$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FirebaseMessaging$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ProxyNotificationInitializer.initialize(((FirebaseMessaging) obj).context);
                break;
            default:
                DevSettingsModule.reload$lambda$0((DevSettingsModule) obj);
                break;
        }
    }
}
