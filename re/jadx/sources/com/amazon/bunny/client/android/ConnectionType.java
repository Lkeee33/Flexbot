package com.amazon.bunny.client.android;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.security.PublicKey;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionParams.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/bunny/client/android/ConnectionType;", "", "<init>", "()V", "AutoConnect", "AutoConnectWithDitto", "ManualConnect", "AutoConnectWithPublicKey", "Lcom/amazon/bunny/client/android/ConnectionType$AutoConnect;", "Lcom/amazon/bunny/client/android/ConnectionType$AutoConnectWithDitto;", "Lcom/amazon/bunny/client/android/ConnectionType$AutoConnectWithPublicKey;", "Lcom/amazon/bunny/client/android/ConnectionType$ManualConnect;", "BunnyClientLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConnectionType {

    /* JADX INFO: compiled from: ConnectionParams.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/bunny/client/android/ConnectionType$AutoConnect;", "Lcom/amazon/bunny/client/android/ConnectionType;", "vehicleId", "", "<init>", "(Ljava/lang/String;)V", "getVehicleId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "BunnyClientLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AutoConnect extends ConnectionType {
        private final String vehicleId;

        /* JADX WARN: Multi-variable type inference failed */
        public AutoConnect() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public AutoConnect(String str) {
            super(null);
            this.vehicleId = str;
        }

        public /* synthetic */ AutoConnect(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str);
        }

        public static /* synthetic */ AutoConnect copy$default(AutoConnect autoConnect, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = autoConnect.vehicleId;
            }
            return autoConnect.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVehicleId() {
            return this.vehicleId;
        }

        public final AutoConnect copy(String vehicleId) {
            return new AutoConnect(vehicleId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AutoConnect) && Intrinsics.areEqual(this.vehicleId, ((AutoConnect) other).vehicleId);
        }

        public final String getVehicleId() {
            return this.vehicleId;
        }

        public int hashCode() {
            String str = this.vehicleId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AutoConnect(vehicleId=", this.vehicleId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ConnectionParams.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/bunny/client/android/ConnectionType$AutoConnectWithDitto;", "Lcom/amazon/bunny/client/android/ConnectionType;", "dittoSyncGroup", "Lkotlin/UInt;", "vehicleId", "", "<init>", "(ILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDittoSyncGroup-pVg5ArA", "()I", "I", "getVehicleId", "()Ljava/lang/String;", "component1", "component1-pVg5ArA", "component2", "copy", "copy-qim9Vi0", "(ILjava/lang/String;)Lcom/amazon/bunny/client/android/ConnectionType$AutoConnectWithDitto;", "equals", "", "other", "", "hashCode", "", "toString", "BunnyClientLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AutoConnectWithDitto extends ConnectionType {
        private final int dittoSyncGroup;
        private final String vehicleId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AutoConnectWithDitto(int i2, String vehicleId) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
            this.dittoSyncGroup = i2;
            this.vehicleId = vehicleId;
        }

        public /* synthetic */ AutoConnectWithDitto(int i2, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, str);
        }

        /* JADX INFO: renamed from: copy-qim9Vi0$default, reason: not valid java name */
        public static /* synthetic */ AutoConnectWithDitto m10764copyqim9Vi0$default(AutoConnectWithDitto autoConnectWithDitto, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = autoConnectWithDitto.dittoSyncGroup;
            }
            if ((i3 & 2) != 0) {
                str = autoConnectWithDitto.vehicleId;
            }
            return autoConnectWithDitto.m10766copyqim9Vi0(i2, str);
        }

        /* JADX INFO: renamed from: component1-pVg5ArA, reason: not valid java name and from getter */
        public final int getDittoSyncGroup() {
            return this.dittoSyncGroup;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVehicleId() {
            return this.vehicleId;
        }

        /* JADX INFO: renamed from: copy-qim9Vi0, reason: not valid java name */
        public final AutoConnectWithDitto m10766copyqim9Vi0(int dittoSyncGroup, String vehicleId) {
            Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
            return new AutoConnectWithDitto(dittoSyncGroup, vehicleId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoConnectWithDitto)) {
                return false;
            }
            AutoConnectWithDitto autoConnectWithDitto = (AutoConnectWithDitto) other;
            return this.dittoSyncGroup == autoConnectWithDitto.dittoSyncGroup && Intrinsics.areEqual(this.vehicleId, autoConnectWithDitto.vehicleId);
        }

        /* JADX INFO: renamed from: getDittoSyncGroup-pVg5ArA, reason: not valid java name */
        public final int m10767getDittoSyncGrouppVg5ArA() {
            return this.dittoSyncGroup;
        }

        public final String getVehicleId() {
            return this.vehicleId;
        }

        public int hashCode() {
            return this.vehicleId.hashCode() + (UInt.m21636hashCodeimpl(this.dittoSyncGroup) * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("AutoConnectWithDitto(dittoSyncGroup=", UInt.m21670toStringimpl(this.dittoSyncGroup), ", vehicleId=", this.vehicleId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ConnectionParams.kt */
    @Deprecated
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/bunny/client/android/ConnectionType$AutoConnectWithPublicKey;", "Lcom/amazon/bunny/client/android/ConnectionType;", "vehicleId", "", "publicKey", "Ljava/security/PublicKey;", "<init>", "(Ljava/lang/String;Ljava/security/PublicKey;)V", "getVehicleId", "()Ljava/lang/String;", "getPublicKey", "()Ljava/security/PublicKey;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "BunnyClientLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AutoConnectWithPublicKey extends ConnectionType {
        private final PublicKey publicKey;
        private final String vehicleId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AutoConnectWithPublicKey(String str, PublicKey publicKey) {
            super(null);
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            this.vehicleId = str;
            this.publicKey = publicKey;
        }

        public /* synthetic */ AutoConnectWithPublicKey(String str, PublicKey publicKey, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, publicKey);
        }

        public static /* synthetic */ AutoConnectWithPublicKey copy$default(AutoConnectWithPublicKey autoConnectWithPublicKey, String str, PublicKey publicKey, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = autoConnectWithPublicKey.vehicleId;
            }
            if ((i2 & 2) != 0) {
                publicKey = autoConnectWithPublicKey.publicKey;
            }
            return autoConnectWithPublicKey.copy(str, publicKey);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVehicleId() {
            return this.vehicleId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PublicKey getPublicKey() {
            return this.publicKey;
        }

        public final AutoConnectWithPublicKey copy(String vehicleId, PublicKey publicKey) {
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            return new AutoConnectWithPublicKey(vehicleId, publicKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoConnectWithPublicKey)) {
                return false;
            }
            AutoConnectWithPublicKey autoConnectWithPublicKey = (AutoConnectWithPublicKey) other;
            return Intrinsics.areEqual(this.vehicleId, autoConnectWithPublicKey.vehicleId) && Intrinsics.areEqual(this.publicKey, autoConnectWithPublicKey.publicKey);
        }

        public final PublicKey getPublicKey() {
            return this.publicKey;
        }

        public final String getVehicleId() {
            return this.vehicleId;
        }

        public int hashCode() {
            String str = this.vehicleId;
            return this.publicKey.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "AutoConnectWithPublicKey(vehicleId=" + this.vehicleId + ", publicKey=" + this.publicKey + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ConnectionParams.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/bunny/client/android/ConnectionType$ManualConnect;", "Lcom/amazon/bunny/client/android/ConnectionType;", "deviceId", "Landroid/os/Parcelable;", "<init>", "(Landroid/os/Parcelable;)V", "getDeviceId", "()Landroid/os/Parcelable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "BunnyClientLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ManualConnect extends ConnectionType {
        private final Parcelable deviceId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManualConnect(Parcelable deviceId) {
            super(null);
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            this.deviceId = deviceId;
        }

        public static /* synthetic */ ManualConnect copy$default(ManualConnect manualConnect, Parcelable parcelable, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelable = manualConnect.deviceId;
            }
            return manualConnect.copy(parcelable);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Parcelable getDeviceId() {
            return this.deviceId;
        }

        public final ManualConnect copy(Parcelable deviceId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            return new ManualConnect(deviceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ManualConnect) && Intrinsics.areEqual(this.deviceId, ((ManualConnect) other).deviceId);
        }

        public final Parcelable getDeviceId() {
            return this.deviceId;
        }

        public int hashCode() {
            return this.deviceId.hashCode();
        }

        public String toString() {
            return "ManualConnect(deviceId=" + this.deviceId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ConnectionType() {
    }

    public /* synthetic */ ConnectionType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
