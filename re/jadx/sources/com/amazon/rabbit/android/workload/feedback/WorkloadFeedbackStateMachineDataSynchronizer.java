package com.amazon.rabbit.android.workload.feedback;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.AssetManager;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkloadFeedbackStateMachineDataSynchronizer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/WorkloadFeedbackStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getSyncData", "", "WorkloadFeedbackStateMachineDataSource", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkloadFeedbackStateMachineDataSynchronizer implements DataSyncSource<StateMachineDataSource> {

    @Inject
    public Context context;

    /* JADX INFO: compiled from: WorkloadFeedbackStateMachineDataSynchronizer.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/WorkloadFeedbackStateMachineDataSynchronizer$WorkloadFeedbackStateMachineDataSource;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getSyncData", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "getSyncData$RabbitWorkloadFeedback_Kotlin_release", "getStateMachineStreamAsync", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "stateMachineStreamName", "aspectsStream", "Ljava/io/InputStream;", "Companion", "RiseStateMachineBundle", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WorkloadFeedbackStateMachineDataSource {
        private static final List<RiseStateMachineBundle> stateMachineAssetNames = CollectionsKt__CollectionsJVMKt.listOf(new RiseStateMachineBundle("WorkloadFeedback", "WorkloadFeedbackAspects"));
        private static final String stateMachineDir = "statemachines";
        private final Context context;

        /* JADX INFO: compiled from: WorkloadFeedbackStateMachineDataSynchronizer.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/WorkloadFeedbackStateMachineDataSynchronizer$WorkloadFeedbackStateMachineDataSource$RiseStateMachineBundle;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "aspectDocumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStateMachineName", "()Ljava/lang/String;", "getAspectDocumentId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RiseStateMachineBundle {
            private final String aspectDocumentId;
            private final String stateMachineName;

            public RiseStateMachineBundle(String stateMachineName, String str) {
                Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
                this.stateMachineName = stateMachineName;
                this.aspectDocumentId = str;
            }

            public /* synthetic */ RiseStateMachineBundle(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? null : str2);
            }

            public static /* synthetic */ RiseStateMachineBundle copy$default(RiseStateMachineBundle riseStateMachineBundle, String str, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = riseStateMachineBundle.stateMachineName;
                }
                if ((i2 & 2) != 0) {
                    str2 = riseStateMachineBundle.aspectDocumentId;
                }
                return riseStateMachineBundle.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getStateMachineName() {
                return this.stateMachineName;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAspectDocumentId() {
                return this.aspectDocumentId;
            }

            public final RiseStateMachineBundle copy(String stateMachineName, String aspectDocumentId) {
                Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
                return new RiseStateMachineBundle(stateMachineName, aspectDocumentId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RiseStateMachineBundle)) {
                    return false;
                }
                RiseStateMachineBundle riseStateMachineBundle = (RiseStateMachineBundle) other;
                return Intrinsics.areEqual(this.stateMachineName, riseStateMachineBundle.stateMachineName) && Intrinsics.areEqual(this.aspectDocumentId, riseStateMachineBundle.aspectDocumentId);
            }

            public final String getAspectDocumentId() {
                return this.aspectDocumentId;
            }

            public final String getStateMachineName() {
                return this.stateMachineName;
            }

            public int hashCode() {
                int iHashCode = this.stateMachineName.hashCode() * 31;
                String str = this.aspectDocumentId;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return Q$$ExternalSyntheticOutline0.m("RiseStateMachineBundle(stateMachineName=", this.stateMachineName, ", aspectDocumentId=", this.aspectDocumentId, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        public WorkloadFeedbackStateMachineDataSource(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] getStateMachineStreamAsync(Context context, String stateMachineName, String stateMachineStreamName) {
            try {
                RLog.i(WorkloadFeedbackStateMachineDataSource.class.getSimpleName(), "Attempting to load up state " + stateMachineName + "/" + stateMachineStreamName, (Throwable) null);
                InputStream inputStreamOpen = context.getAssets().open("statemachines/" + stateMachineName + "/" + stateMachineStreamName + ".json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                return ByteStreamsKt.readBytes(inputStreamOpen);
            } catch (Throwable unused) {
                RLog.e(WorkloadFeedbackStateMachineDataSource.class.getSimpleName(), Camera2CameraImpl$$ExternalSyntheticOutline1.m("Failed to fetch ", stateMachineName, "/", stateMachineStreamName), (Throwable) null);
                return null;
            }
        }

        public final InputStream aspectsStream(String stateMachineName) {
            String strM = RoomMasterTable$$ExternalSyntheticOutline0.m(stateMachineName, DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "statemachines/", stateMachineName, "/aspects.json");
            try {
                AssetManager assets = this.context.getAssets();
                if (assets != null) {
                    return assets.open(strM);
                }
                return null;
            } catch (Exception e2) {
                RLog.e(WorkloadFeedbackStateMachineDataSource.class.getSimpleName(), "Exception processing aspects: " + strM + ". Error: " + e2, (Throwable) null);
                return null;
            }
        }

        public final Iterator<StateMachineDataSource> getSyncData$RabbitWorkloadFeedback_Kotlin_release() {
            return new WorkloadFeedbackStateMachineDataSynchronizer$WorkloadFeedbackStateMachineDataSource$getSyncData$1(this);
        }
    }

    public WorkloadFeedbackStateMachineDataSynchronizer() {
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
        return new WorkloadFeedbackStateMachineDataSource(getContext()).getSyncData$RabbitWorkloadFeedback_Kotlin_release();
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
