package com.amazon.rabbit.android.presentation.maps.feedback.contextual;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsEngagementStateMachineDataSynchronizer.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/maps/feedback/contextual/MapsEngagementStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getSyncData", "", "MapsEngagementStateMachineDataSource", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsEngagementStateMachineDataSynchronizer implements DataSyncSource<StateMachineDataSource> {
    public static final int $stable = 8;

    @Inject
    public Context context;

    /* JADX INFO: compiled from: MapsEngagementStateMachineDataSynchronizer.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b\tJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/maps/feedback/contextual/MapsEngagementStateMachineDataSynchronizer$MapsEngagementStateMachineDataSource;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getSyncData", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "getSyncData$app_StandaloneDefaultPermProdRelease", "loadAsset", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "streamName", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MapsEngagementStateMachineDataSource {
        private static final String STATE_MACHINE_DIR = "statemachines";
        private static final String STATE_MACHINE_NAME = "ContextualMapsFeedback";
        private final Context context;
        public static final int $stable = 8;

        public MapsEngagementStateMachineDataSource(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        private final byte[] loadAsset(String stateMachineName, String streamName) {
            String strM = Q$$ExternalSyntheticOutline0.m("statemachines/", stateMachineName, "/", streamName, ".json");
            try {
                InputStream inputStreamOpen = this.context.getAssets().open(strM);
                try {
                    Intrinsics.checkNotNull(inputStreamOpen);
                    byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return bytes;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                RLog.e(MapsEngagementStateMachineDataSource.class.getSimpleName(), "Failed to load state machine asset: " + strM, e2);
                return null;
            }
        }

        public final Iterator<StateMachineDataSource> getSyncData$app_StandaloneDefaultPermProdRelease() {
            byte[] bArrLoadAsset = loadAsset(STATE_MACHINE_NAME, "statemachine");
            ByteArrayInputStream byteArrayInputStream = bArrLoadAsset != null ? new ByteArrayInputStream(bArrLoadAsset) : null;
            byte[] bArrLoadAsset2 = loadAsset(STATE_MACHINE_NAME, "aspects");
            return CollectionsKt__CollectionsJVMKt.listOf(new StateMachineDataSource(STATE_MACHINE_NAME, byteArrayInputStream, bArrLoadAsset2 != null ? new ByteArrayInputStream(bArrLoadAsset2) : null, null, 8, null)).iterator();
        }
    }

    public MapsEngagementStateMachineDataSynchronizer() {
        DaggerAndroid.inject(this);
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        return new MapsEngagementStateMachineDataSource(getContext()).getSyncData$app_StandaloneDefaultPermProdRelease();
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
