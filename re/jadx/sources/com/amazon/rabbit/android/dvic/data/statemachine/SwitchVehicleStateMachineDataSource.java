package com.amazon.rabbit.android.dvic.data.statemachine;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.StateMachineBundleConstants;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwitchVehicleStateMachineDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0011\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/data/statemachine/SwitchVehicleStateMachineDataSource;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getSyncData", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "getSyncData$RabbitDriverToVehicle_Android_release", "getStateMachineStream", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "stateMachineStreamName", "Companion", "RiseStateMachineBundle", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SwitchVehicleStateMachineDataSource {
    private static final List<RiseStateMachineBundle> stateMachineAssetNames;
    private final Context context;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SwitchVehicleStateMachineDataSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/data/statemachine/SwitchVehicleStateMachineDataSource$RiseStateMachineBundle;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "aspectDocumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStateMachineName", "()Ljava/lang/String;", "getAspectDocumentId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i2 = 2;
        stateMachineAssetNames = CollectionsKt__CollectionsKt.listOf((Object[]) new RiseStateMachineBundle[]{new RiseStateMachineBundle(StateMachineBundleConstants.SWITCH_VEHICLE_STATE_MACHINE_NAME, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new RiseStateMachineBundle(StateMachineBundleConstants.SWITCH_VEHICLE_STATE_MACHINE_NAME_V2, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new RiseStateMachineBundle(StateMachineBundleConstants.VEHICLE_INSPECTION_STATE_MACHINE_NAME, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new RiseStateMachineBundle(StateMachineBundleConstants.PRE_TRIP_DVIC_STATE_MACHINE_NAME, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new RiseStateMachineBundle(StateMachineBundleConstants.PRE_TRIP_DVIC_STATE_MACHINE_NAME_V2, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new RiseStateMachineBundle(StateMachineBundleConstants.CERTIFY_REPAIRS_STATE_MACHINE_NAME, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new RiseStateMachineBundle(StateMachineBundleConstants.SCAN_VIN_STATE_MACHINE_NAME, StateMachineBundleConstants.SCAN_VIN_STATE_MACHINE_ASPECTS), new RiseStateMachineBundle(StateMachineBundleConstants.MANUALLY_ENTER_VIN_STATE_MACHINE_NAME, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)});
    }

    public SwitchVehicleStateMachineDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] getStateMachineStream(Context context, String stateMachineName, String stateMachineStreamName) throws IOException {
        try {
            RLog.i("SwitchVehicleStateMachineDataSource", "Load " + stateMachineName, (Throwable) null);
            InputStream inputStreamOpen = context.getAssets().open(stateMachineName + "/bundle/" + stateMachineStreamName + ".json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return ByteStreamsKt.readBytes(inputStreamOpen);
        } catch (RuntimeException e2) {
            RLog.e("SwitchVehicleStateMachineDataSource", Camera2CameraImpl$$ExternalSyntheticOutline1.m("Failed to fetch ", stateMachineName, "/bundle/", stateMachineStreamName), e2);
            return null;
        }
    }

    public final Iterator<StateMachineDataSource> getSyncData$RabbitDriverToVehicle_Android_release() {
        return new SwitchVehicleStateMachineDataSource$getSyncData$1(this);
    }
}
