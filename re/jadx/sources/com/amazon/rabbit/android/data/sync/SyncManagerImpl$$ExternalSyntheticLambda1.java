package com.amazon.rabbit.android.data.sync;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.accessinformation.ftux.navi.viewaccessinformation.bridge.ViewAccessInformationActivityBridgeRouter;
import kotlin.properties.NotNullVar;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class SyncManagerImpl$$ExternalSyntheticLambda1 implements ActivityResultCallback, SyncStepCompat {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SyncManagerImpl$$ExternalSyntheticLambda1(Object obj, Object obj2) {
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ViewAccessInformationActivityBridgeRouter.onBind$lambda$2((ViewAccessInformationActivityBridgeRouter) this.f$0, (NotNullVar) this.f$1, (ActivityResult) obj);
    }

    @Override // com.amazon.rabbit.android.data.sync.SyncStepCompat
    public void run() throws Exception {
        ((SyncManagerImpl) this.f$0).lambda$uploadData$1((MetricEvent) this.f$1);
    }
}
