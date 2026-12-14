package com.facebook.react.modules.debug;

import com.amazon.rabbit.android.shared.takephoto.TakePhotoCameraXView;
import com.google.firebase.messaging.FirebaseMessaging;
import com.swmansion.rnscreens.gamma.tabs.container.TabsContainer;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DevMenuModule$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DevMenuModule$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DevMenuModule.reload$lambda$0((DevMenuModule) obj);
                break;
            case 1:
                TakePhotoCameraXView.setupCameraX$lambda$0((TakePhotoCameraXView) obj);
                break;
            case 2:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) obj;
                if (firebaseMessaging.autoInit.isEnabled()) {
                    firebaseMessaging.startSyncIfNecessary();
                }
                break;
            default:
                ((TabsContainer) obj).flushPendingUpdates();
                break;
        }
    }
}
