package com.amazon.nebulasdk.operationmanagers;

import com.amazon.rabbit.android.accessinformation.sync.SecureAccessSynchronizerImpl;
import com.amazon.rabbit.android.data.cosmos.SecureDeliverySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointOperationModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;", "getInput", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;", MadsConstants.JSON_DEVICE_ATTRIBUTES, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes;", "getDeviceAttributes", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes;", SecureAccessSynchronizerImpl.SECURE_ACCESS_SYNC, SecureDeliverySyncManager.SECURE_DELIVERY_SYNC, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureAccess;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureDelivery;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessPointOperationData {

    /* JADX INFO: compiled from: AccessPointOperationModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureAccess;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", MadsConstants.JSON_DEVICE_ATTRIBUTES, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureAccess;", "<init>", "(Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureAccess;)V", "getInput", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", "getDeviceAttributes", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureAccess;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecureAccess implements AccessPointOperationData {
        private final AccessPointOperationDeviceAttributes.SecureAccess deviceAttributes;
        private final AccessPointOperationInput.SecureAccess input;

        public SecureAccess(AccessPointOperationInput.SecureAccess input, AccessPointOperationDeviceAttributes.SecureAccess secureAccess) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
            this.deviceAttributes = secureAccess;
        }

        public static /* synthetic */ SecureAccess copy$default(SecureAccess secureAccess, AccessPointOperationInput.SecureAccess secureAccess2, AccessPointOperationDeviceAttributes.SecureAccess secureAccess3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                secureAccess2 = secureAccess.input;
            }
            if ((i2 & 2) != 0) {
                secureAccess3 = secureAccess.deviceAttributes;
            }
            return secureAccess.copy(secureAccess2, secureAccess3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessPointOperationInput.SecureAccess getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccessPointOperationDeviceAttributes.SecureAccess getDeviceAttributes() {
            return this.deviceAttributes;
        }

        public final SecureAccess copy(AccessPointOperationInput.SecureAccess input, AccessPointOperationDeviceAttributes.SecureAccess deviceAttributes) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new SecureAccess(input, deviceAttributes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecureAccess)) {
                return false;
            }
            SecureAccess secureAccess = (SecureAccess) other;
            return Intrinsics.areEqual(this.input, secureAccess.input) && Intrinsics.areEqual(this.deviceAttributes, secureAccess.deviceAttributes);
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationData
        public AccessPointOperationDeviceAttributes.SecureAccess getDeviceAttributes() {
            return this.deviceAttributes;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationData
        public AccessPointOperationInput.SecureAccess getInput() {
            return this.input;
        }

        public int hashCode() {
            int iHashCode = this.input.hashCode() * 31;
            AccessPointOperationDeviceAttributes.SecureAccess secureAccess = this.deviceAttributes;
            return iHashCode + (secureAccess == null ? 0 : secureAccess.hashCode());
        }

        public String toString() {
            return "SecureAccess(input=" + this.input + ", deviceAttributes=" + this.deviceAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AccessPointOperationModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData$SecureDelivery;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureDelivery;", MadsConstants.JSON_DEVICE_ATTRIBUTES, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureDelivery;", "<init>", "(Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureDelivery;Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureDelivery;)V", "getInput", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureDelivery;", "getDeviceAttributes", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureDelivery;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecureDelivery implements AccessPointOperationData {
        private final AccessPointOperationDeviceAttributes.SecureDelivery deviceAttributes;
        private final AccessPointOperationInput.SecureDelivery input;

        public SecureDelivery(AccessPointOperationInput.SecureDelivery input, AccessPointOperationDeviceAttributes.SecureDelivery deviceAttributes) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(deviceAttributes, "deviceAttributes");
            this.input = input;
            this.deviceAttributes = deviceAttributes;
        }

        public static /* synthetic */ SecureDelivery copy$default(SecureDelivery secureDelivery, AccessPointOperationInput.SecureDelivery secureDelivery2, AccessPointOperationDeviceAttributes.SecureDelivery secureDelivery3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                secureDelivery2 = secureDelivery.input;
            }
            if ((i2 & 2) != 0) {
                secureDelivery3 = secureDelivery.deviceAttributes;
            }
            return secureDelivery.copy(secureDelivery2, secureDelivery3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessPointOperationInput.SecureDelivery getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccessPointOperationDeviceAttributes.SecureDelivery getDeviceAttributes() {
            return this.deviceAttributes;
        }

        public final SecureDelivery copy(AccessPointOperationInput.SecureDelivery input, AccessPointOperationDeviceAttributes.SecureDelivery deviceAttributes) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(deviceAttributes, "deviceAttributes");
            return new SecureDelivery(input, deviceAttributes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecureDelivery)) {
                return false;
            }
            SecureDelivery secureDelivery = (SecureDelivery) other;
            return Intrinsics.areEqual(this.input, secureDelivery.input) && Intrinsics.areEqual(this.deviceAttributes, secureDelivery.deviceAttributes);
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationData
        public AccessPointOperationDeviceAttributes.SecureDelivery getDeviceAttributes() {
            return this.deviceAttributes;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationData
        public AccessPointOperationInput.SecureDelivery getInput() {
            return this.input;
        }

        public int hashCode() {
            return this.deviceAttributes.hashCode() + (this.input.hashCode() * 31);
        }

        public String toString() {
            return "SecureDelivery(input=" + this.input + ", deviceAttributes=" + this.deviceAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    AccessPointOperationDeviceAttributes getDeviceAttributes();

    AccessPointOperationInput getInput();
}
