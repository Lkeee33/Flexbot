package com.amazon.rabbit.android.onroad.core.securedelivery;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.nebulasdk.gateways.model.ActionStatus;
import com.amazon.nebulasdk.gateways.model.LockAction;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CosmosDeviceLockState.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0016\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0013J\u0006\u0010\u001c\u001a\u00020\u0003J\u0006\u0010\u001d\u001a\u00020\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState;", "Landroid/os/Parcelable;", "isForceLockEnabled", "", "deviceState", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState$DeviceState;", "<init>", "(ZLcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState$DeviceState;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()Z", "setForceLockEnabled", "(Z)V", "getDeviceState", "()Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState$DeviceState;", "setDeviceState", "(Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState$DeviceState;)V", "writeToParcel", "", "flags", "", "describeContents", "actionStatus", "Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "lockAction", "Lcom/amazon/nebulasdk/gateways/model/LockAction;", "assessForceLock", "isDeviceUnlocked", "isDeviceLocked", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "DeviceState", "CREATOR", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CosmosDeviceLockState implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DeviceState deviceState;
    private boolean isForceLockEnabled;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.onroad.core.securedelivery.CosmosDeviceLockState$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CosmosDeviceLockState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CosmosDeviceLockState> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CosmosDeviceLockState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CosmosDeviceLockState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CosmosDeviceLockState[] newArray(int size) {
            return new CosmosDeviceLockState[size];
        }
    }

    /* JADX INFO: compiled from: CosmosDeviceLockState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/securedelivery/CosmosDeviceLockState$DeviceState;", "", "<init>", "(Ljava/lang/String;I)V", "LOCKED", "UNLOCKED", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DeviceState {
        LOCKED,
        UNLOCKED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DeviceState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CosmosDeviceLockState() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CosmosDeviceLockState(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        boolean z2 = parcel.readByte() != 0;
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.amazon.rabbit.android.onroad.core.securedelivery.CosmosDeviceLockState.DeviceState");
        this(z2, (DeviceState) serializable);
    }

    public CosmosDeviceLockState(boolean z2, DeviceState deviceState) {
        Intrinsics.checkNotNullParameter(deviceState, "deviceState");
        this.isForceLockEnabled = z2;
        this.deviceState = deviceState;
    }

    public /* synthetic */ CosmosDeviceLockState(boolean z2, DeviceState deviceState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? DeviceState.LOCKED : deviceState);
    }

    public static /* synthetic */ CosmosDeviceLockState copy$default(CosmosDeviceLockState cosmosDeviceLockState, boolean z2, DeviceState deviceState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = cosmosDeviceLockState.isForceLockEnabled;
        }
        if ((i2 & 2) != 0) {
            deviceState = cosmosDeviceLockState.deviceState;
        }
        return cosmosDeviceLockState.copy(z2, deviceState);
    }

    public final void assessForceLock() {
        this.isForceLockEnabled = isDeviceUnlocked();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsForceLockEnabled() {
        return this.isForceLockEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceState getDeviceState() {
        return this.deviceState;
    }

    public final CosmosDeviceLockState copy(boolean isForceLockEnabled, DeviceState deviceState) {
        Intrinsics.checkNotNullParameter(deviceState, "deviceState");
        return new CosmosDeviceLockState(isForceLockEnabled, deviceState);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CosmosDeviceLockState)) {
            return false;
        }
        CosmosDeviceLockState cosmosDeviceLockState = (CosmosDeviceLockState) other;
        return this.isForceLockEnabled == cosmosDeviceLockState.isForceLockEnabled && this.deviceState == cosmosDeviceLockState.deviceState;
    }

    public final DeviceState getDeviceState() {
        return this.deviceState;
    }

    public int hashCode() {
        return this.deviceState.hashCode() + (Boolean.hashCode(this.isForceLockEnabled) * 31);
    }

    public final boolean isDeviceLocked() {
        return this.deviceState == DeviceState.LOCKED;
    }

    public final boolean isDeviceUnlocked() {
        return this.deviceState == DeviceState.UNLOCKED;
    }

    public final boolean isForceLockEnabled() {
        return this.isForceLockEnabled;
    }

    public final void setDeviceState(ActionStatus actionStatus, LockAction lockAction) {
        Intrinsics.checkNotNullParameter(actionStatus, "actionStatus");
        Intrinsics.checkNotNullParameter(lockAction, "lockAction");
        if (actionStatus == ActionStatus.SUCCESS) {
            if (lockAction == LockAction.UNLOCK) {
                this.deviceState = DeviceState.UNLOCKED;
            } else if (lockAction == LockAction.LOCK || lockAction == LockAction.END_ACCESS) {
                this.deviceState = DeviceState.LOCKED;
            }
        }
    }

    public final void setDeviceState(DeviceState deviceState) {
        Intrinsics.checkNotNullParameter(deviceState, "<set-?>");
        this.deviceState = deviceState;
    }

    public final void setForceLockEnabled(boolean z2) {
        this.isForceLockEnabled = z2;
    }

    public String toString() {
        return "CosmosDeviceLockState(isForceLockEnabled=" + this.isForceLockEnabled + ", deviceState=" + this.deviceState + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.isForceLockEnabled ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.deviceState);
    }
}
