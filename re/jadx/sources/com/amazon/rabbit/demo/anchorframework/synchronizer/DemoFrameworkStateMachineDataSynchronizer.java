package com.amazon.rabbit.demo.anchorframework.synchronizer;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: DemoFrameworkStateMachineDataSynchronizer.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/demo/anchorframework/synchronizer/DemoFrameworkStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "getSyncData", "", "Companion", "RabbitAnchorDemosFramework-Android_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DemoFrameworkStateMachineDataSynchronizer implements DataSyncSource<StateMachineDataSource> {
    public static final String DATA_SYNC_RES = "FATAL_ERROR_DEMO_ONLY_SHOULD_NOT_BE_USED_IN_PROD";

    public DemoFrameworkStateMachineDataSynchronizer() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        return CollectionsKt__CollectionsKt.emptyList().iterator();
    }
}
