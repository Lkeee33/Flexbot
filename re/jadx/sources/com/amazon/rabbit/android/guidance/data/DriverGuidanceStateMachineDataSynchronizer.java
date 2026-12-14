package com.amazon.rabbit.android.guidance.data;

import a.G$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import java.io.InputStream;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverGuidanceStateMachineDataSynchronizer.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/guidance/data/DriverGuidanceStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getSyncData", "", "getStateMachineStream", "Ljava/io/InputStream;", "guidanceWorkflowType", "", "getAspectsStream", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DriverGuidanceStateMachineDataSynchronizer implements DataSyncSource<StateMachineDataSource> {
    public static final String DRIVER_GUIDANCE_DATA_RESOURCE = "rabbit:guidance:DriverGuidanceStateMachineDataSynchronizer";
    public static final String DRIVER_GUIDANCE_STATE_MACHINE_PATH = "guidance";
    public static final String REQUEST_DRIVER_GUIDANCE_WORKFLOW_STATE_MACHINE_NAME = "RequestDriverGuidance";

    @Inject
    public Context context;
    public static final int $stable = 8;

    public DriverGuidanceStateMachineDataSynchronizer() {
        DaggerAndroid.inject(this);
    }

    public final InputStream getAspectsStream(String guidanceWorkflowType) {
        Intrinsics.checkNotNullParameter(guidanceWorkflowType, "guidanceWorkflowType");
        StringBuilder sb = new StringBuilder("guidance/");
        sb.append(guidanceWorkflowType);
        sb.append("/");
        try {
            return getContext().getAssets().open(G$$ExternalSyntheticOutline0.m(sb, guidanceWorkflowType, "Aspects.json"));
        } catch (Exception unused) {
            return null;
        }
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final InputStream getStateMachineStream(String guidanceWorkflowType) throws Exception {
        Intrinsics.checkNotNullParameter(guidanceWorkflowType, "guidanceWorkflowType");
        StringBuilder sb = new StringBuilder("guidance/");
        sb.append(guidanceWorkflowType);
        sb.append("/");
        String strM = G$$ExternalSyntheticOutline0.m(sb, guidanceWorkflowType, "StateMachine.json");
        try {
            InputStream inputStreamOpen = getContext().getAssets().open(strM);
            Intrinsics.checkNotNull(inputStreamOpen);
            return inputStreamOpen;
        } catch (Exception e2) {
            FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m(e2, "Exception processing StateMachine file: ", strM, "DriverGuidanceStateMachineDataSynchronizer");
            throw e2;
        }
    }

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        return CollectionsKt__CollectionsJVMKt.listOf(new StateMachineDataSource(REQUEST_DRIVER_GUIDANCE_WORKFLOW_STATE_MACHINE_NAME, getStateMachineStream(REQUEST_DRIVER_GUIDANCE_WORKFLOW_STATE_MACHINE_NAME), getAspectsStream(REQUEST_DRIVER_GUIDANCE_WORKFLOW_STATE_MACHINE_NAME), null, 8, null)).iterator();
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
