package com.amazon.rabbit.android.securedelivery.data;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import com.amazon.rabbit.android.onroad.getnextfulfillmentstatemachine.GetNextFulfillmentStateMachineInteractorKt;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryStateMachineAsset.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/SecureDeliveryStateMachineAsset;", "", "dataSynchronizer", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineInputFile", "stateMachinePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDataSynchronizer", "()Ljava/lang/String;", "getStateMachineName", "getStateMachineInputFile", "getStateMachinePath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureDeliveryStateMachineAsset {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SecureDeliveryStateMachineAsset GARAGE_ASSET = new SecureDeliveryStateMachineAsset("rabbit:securedelivery:GarageSecureDeliveryWorkflowStateMachineDataSynchronizer", GetNextFulfillmentStateMachineInteractorKt.SECURE_DELIVERY_STATE_MACHINE_NAME, null, "statemachines/secureDelivery");
    private final String dataSynchronizer;
    private final String stateMachineInputFile;
    private final String stateMachineName;
    private final String stateMachinePath;

    /* JADX INFO: compiled from: SecureDeliveryStateMachineAsset.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/SecureDeliveryStateMachineAsset$Companion;", "", "<init>", "()V", "GARAGE_ASSET", "Lcom/amazon/rabbit/android/securedelivery/data/SecureDeliveryStateMachineAsset;", "getGARAGE_ASSET", "()Lcom/amazon/rabbit/android/securedelivery/data/SecureDeliveryStateMachineAsset;", "getAsset", "deliveryMethod", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: SecureDeliveryStateMachineAsset.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DeliveryMethod.values().length];
                try {
                    iArr[DeliveryMethod.IN_BOX.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DeliveryMethod.GARAGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SecureDeliveryStateMachineAsset getAsset(DeliveryMethod deliveryMethod) {
            Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
            int i2 = WhenMappings.$EnumSwitchMapping$0[deliveryMethod.ordinal()];
            if (i2 == 1) {
                return new SecureDeliveryStateMachineAsset("rabbit:securedelivery:InBoxSecureDeliveryWorkflowStateMachineDataSynchronizer", "InBoxSecureDeliveryWorkflowStateMachine", "statemachines/inbox/InBoxSecureDeliveryWorkflowStateMachineInput.json", "statemachines/inbox");
            }
            if (i2 != 2) {
                return null;
            }
            return getGARAGE_ASSET();
        }

        public final SecureDeliveryStateMachineAsset getGARAGE_ASSET() {
            return SecureDeliveryStateMachineAsset.GARAGE_ASSET;
        }
    }

    public SecureDeliveryStateMachineAsset(String dataSynchronizer, String stateMachineName, String str, String stateMachinePath) {
        Intrinsics.checkNotNullParameter(dataSynchronizer, "dataSynchronizer");
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachinePath, "stateMachinePath");
        this.dataSynchronizer = dataSynchronizer;
        this.stateMachineName = stateMachineName;
        this.stateMachineInputFile = str;
        this.stateMachinePath = stateMachinePath;
    }

    public static /* synthetic */ SecureDeliveryStateMachineAsset copy$default(SecureDeliveryStateMachineAsset secureDeliveryStateMachineAsset, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = secureDeliveryStateMachineAsset.dataSynchronizer;
        }
        if ((i2 & 2) != 0) {
            str2 = secureDeliveryStateMachineAsset.stateMachineName;
        }
        if ((i2 & 4) != 0) {
            str3 = secureDeliveryStateMachineAsset.stateMachineInputFile;
        }
        if ((i2 & 8) != 0) {
            str4 = secureDeliveryStateMachineAsset.stateMachinePath;
        }
        return secureDeliveryStateMachineAsset.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDataSynchronizer() {
        return this.dataSynchronizer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStateMachineInputFile() {
        return this.stateMachineInputFile;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStateMachinePath() {
        return this.stateMachinePath;
    }

    public final SecureDeliveryStateMachineAsset copy(String dataSynchronizer, String stateMachineName, String stateMachineInputFile, String stateMachinePath) {
        Intrinsics.checkNotNullParameter(dataSynchronizer, "dataSynchronizer");
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachinePath, "stateMachinePath");
        return new SecureDeliveryStateMachineAsset(dataSynchronizer, stateMachineName, stateMachineInputFile, stateMachinePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureDeliveryStateMachineAsset)) {
            return false;
        }
        SecureDeliveryStateMachineAsset secureDeliveryStateMachineAsset = (SecureDeliveryStateMachineAsset) other;
        return Intrinsics.areEqual(this.dataSynchronizer, secureDeliveryStateMachineAsset.dataSynchronizer) && Intrinsics.areEqual(this.stateMachineName, secureDeliveryStateMachineAsset.stateMachineName) && Intrinsics.areEqual(this.stateMachineInputFile, secureDeliveryStateMachineAsset.stateMachineInputFile) && Intrinsics.areEqual(this.stateMachinePath, secureDeliveryStateMachineAsset.stateMachinePath);
    }

    public final String getDataSynchronizer() {
        return this.dataSynchronizer;
    }

    public final String getStateMachineInputFile() {
        return this.stateMachineInputFile;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public final String getStateMachinePath() {
        return this.stateMachinePath;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.dataSynchronizer.hashCode() * 31, 31, this.stateMachineName);
        String str = this.stateMachineInputFile;
        return this.stateMachinePath.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.dataSynchronizer;
        String str2 = this.stateMachineName;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SecureDeliveryStateMachineAsset(dataSynchronizer=", str, ", stateMachineName=", str2, ", stateMachineInputFile="), this.stateMachineInputFile, ", stateMachinePath=", this.stateMachinePath, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
