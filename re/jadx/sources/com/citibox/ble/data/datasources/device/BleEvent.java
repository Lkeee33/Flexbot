package com.citibox.ble.data.datasources.device;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.Q$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.citibox.ble.log.LogLevel;
import com.citibox.ble.models.WriteType;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: BleEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u001d\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u001c3456789:;<=>?@ABCDEFGHIJKLMN¨\u0006O"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent;", "", "<init>", "()V", "", "render", "()Ljava/lang/String;", "getMac", "mac", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "minLevel", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "severity", "", "throwable", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "AlreadyConnected", "CharacteristicChanged", "CharacteristicNotFoundForOperation", "CharacteristicReadFailed", "CharacteristicReadSuccess", "CharacteristicWriteFailed", "CharacteristicWriteSuccess", "Connected", "Connecting", "Connection133Retrying", "ConnectionFailed", "ConnectionRequiredForOperation", "DescriptorWriteFailed", "DescriptorWriteSuccess", "Disconnected", "MtuChangeFailed", "MtuChanged", "RequestingMtu", "RequestingMtuResult", "RssiReadFailed", "RssiReadSuccess", "ServiceDiscoveryFailed", "ServiceNotFoundForOperation", "ServicesDiscovered", "Severity", "TryingToConnect", "WaitingForLockDuration", "WaitingForLockDurationTimeout", "WritingCharacteristic", "Lcom/citibox/ble/data/datasources/device/BleEvent$AlreadyConnected;", "Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicChanged;", "Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicNotFoundForOperation;", "Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicReadFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicReadSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicWriteFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicWriteSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent$Connected;", "Lcom/citibox/ble/data/datasources/device/BleEvent$Connecting;", "Lcom/citibox/ble/data/datasources/device/BleEvent$Connection133Retrying;", "Lcom/citibox/ble/data/datasources/device/BleEvent$ConnectionFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$ConnectionRequiredForOperation;", "Lcom/citibox/ble/data/datasources/device/BleEvent$DescriptorWriteFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$DescriptorWriteSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent$Disconnected;", "Lcom/citibox/ble/data/datasources/device/BleEvent$MtuChangeFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$MtuChanged;", "Lcom/citibox/ble/data/datasources/device/BleEvent$RequestingMtu;", "Lcom/citibox/ble/data/datasources/device/BleEvent$RequestingMtuResult;", "Lcom/citibox/ble/data/datasources/device/BleEvent$RssiReadFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$RssiReadSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent$ServiceDiscoveryFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent$ServiceNotFoundForOperation;", "Lcom/citibox/ble/data/datasources/device/BleEvent$ServicesDiscovered;", "Lcom/citibox/ble/data/datasources/device/BleEvent$TryingToConnect;", "Lcom/citibox/ble/data/datasources/device/BleEvent$WaitingForLockDuration;", "Lcom/citibox/ble/data/datasources/device/BleEvent$WaitingForLockDurationTimeout;", "Lcom/citibox/ble/data/datasources/device/BleEvent$WritingCharacteristic;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class BleEvent {

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$AlreadyConnected;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "(Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AlreadyConnected extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlreadyConnected(String mac) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Warn;
        }

        public static /* synthetic */ AlreadyConnected copy$default(AlreadyConnected alreadyConnected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = alreadyConnected.mac;
            }
            return alreadyConnected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public final AlreadyConnected copy(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new AlreadyConnected(mac);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AlreadyConnected) && Intrinsics.areEqual(this.mac, ((AlreadyConnected) other).mac);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return this.mac.hashCode();
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Already connected to the device");
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AlreadyConnected(mac=", this.mac, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0003H\u0016J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicChanged;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "uuid", "Ljava/util/UUID;", "value", "", "(Ljava/lang/String;Ljava/util/UUID;[B)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getUuid", "()Ljava/util/UUID;", "getValue", "()[B", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CharacteristicChanged extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final UUID uuid;
        public final byte[] value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CharacteristicChanged(String mac, UUID uuid, byte[] value) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(value, "value");
            this.mac = mac;
            this.uuid = uuid;
            this.value = value;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ CharacteristicChanged copy$default(CharacteristicChanged characteristicChanged, String str, UUID uuid, byte[] bArr, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = characteristicChanged.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = characteristicChanged.uuid;
            }
            if ((i2 & 4) != 0) {
                bArr = characteristicChanged.value;
            }
            return characteristicChanged.copy(str, uuid, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getUuid() {
            return this.uuid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getValue() {
            return this.value;
        }

        public final CharacteristicChanged copy(String mac, UUID uuid, byte[] value) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(value, "value");
            return new CharacteristicChanged(mac, uuid, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharacteristicChanged)) {
                return false;
            }
            CharacteristicChanged characteristicChanged = (CharacteristicChanged) other;
            return Intrinsics.areEqual(getMac(), characteristicChanged.getMac()) && Intrinsics.areEqual(this.uuid, characteristicChanged.uuid) && Arrays.equals(this.value, characteristicChanged.value);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final UUID getUuid() {
            return this.uuid;
        }

        public final byte[] getValue() {
            return this.value;
        }

        public int hashCode() {
            return Arrays.hashCode(this.value) + ((this.uuid.hashCode() + (getMac().hashCode() * 31)) * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Characteristic changed, uuid: " + this.uuid + ", value: " + StringsKt__StringsJVMKt.decodeToString(this.value);
        }

        public String toString() {
            String string = Arrays.toString(this.value);
            StringBuilder sb = new StringBuilder("CharacteristicChanged(mac=");
            sb.append(this.mac);
            sb.append(", uuid=");
            sb.append(this.uuid);
            sb.append(", value=");
            return G$$ExternalSyntheticOutline0.m(sb, string, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\b\u0010$\u001a\u00020\u0003H\u0016J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicNotFoundForOperation;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "service", "Ljava/util/UUID;", "characteristic", "throwable", "", "(Ljava/lang/String;Ljava/util/UUID;Ljava/util/UUID;Ljava/lang/Throwable;)V", "getCharacteristic", "()Ljava/util/UUID;", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getService", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CharacteristicNotFoundForOperation extends BleEvent {
        public final UUID characteristic;
        public final String mac;
        public final LogLevel minLevel;
        public final UUID service;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CharacteristicNotFoundForOperation(String mac, UUID service, UUID characteristic, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.service = service;
            this.characteristic = characteristic;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ CharacteristicNotFoundForOperation copy$default(CharacteristicNotFoundForOperation characteristicNotFoundForOperation, String str, UUID uuid, UUID uuid2, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = characteristicNotFoundForOperation.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = characteristicNotFoundForOperation.service;
            }
            if ((i2 & 4) != 0) {
                uuid2 = characteristicNotFoundForOperation.characteristic;
            }
            if ((i2 & 8) != 0) {
                th = characteristicNotFoundForOperation.throwable;
            }
            return characteristicNotFoundForOperation.copy(str, uuid, uuid2, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final CharacteristicNotFoundForOperation copy(String mac, UUID service, UUID characteristic, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new CharacteristicNotFoundForOperation(mac, service, characteristic, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharacteristicNotFoundForOperation)) {
                return false;
            }
            CharacteristicNotFoundForOperation characteristicNotFoundForOperation = (CharacteristicNotFoundForOperation) other;
            return Intrinsics.areEqual(this.mac, characteristicNotFoundForOperation.mac) && Intrinsics.areEqual(this.service, characteristicNotFoundForOperation.service) && Intrinsics.areEqual(this.characteristic, characteristicNotFoundForOperation.characteristic) && Intrinsics.areEqual(this.throwable, characteristicNotFoundForOperation.throwable);
        }

        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final UUID getService() {
            return this.service;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + ((this.characteristic.hashCode() + ((this.service.hashCode() + (this.mac.hashCode() * 31)) * 31)) * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Characteristic not found for operation, service: " + this.service + ", characteristic: " + this.characteristic;
        }

        public String toString() {
            return "CharacteristicNotFoundForOperation(mac=" + this.mac + ", service=" + this.service + ", characteristic=" + this.characteristic + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicReadFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CharacteristicReadFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CharacteristicReadFailed(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ CharacteristicReadFailed copy$default(CharacteristicReadFailed characteristicReadFailed, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = characteristicReadFailed.mac;
            }
            if ((i2 & 2) != 0) {
                th = characteristicReadFailed.throwable;
            }
            return characteristicReadFailed.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final CharacteristicReadFailed copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new CharacteristicReadFailed(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharacteristicReadFailed)) {
                return false;
            }
            CharacteristicReadFailed characteristicReadFailed = (CharacteristicReadFailed) other;
            return Intrinsics.areEqual(this.mac, characteristicReadFailed.mac) && Intrinsics.areEqual(this.throwable, characteristicReadFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Failed to read characteristic");
        }

        public String toString() {
            return "CharacteristicReadFailed(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicReadSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "value", "", "(Ljava/lang/String;[B)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getValue", "()[B", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CharacteristicReadSuccess extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final byte[] value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CharacteristicReadSuccess(String mac, byte[] value) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(value, "value");
            this.mac = mac;
            this.value = value;
            this.minLevel = LogLevel.Data;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ CharacteristicReadSuccess copy$default(CharacteristicReadSuccess characteristicReadSuccess, String str, byte[] bArr, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = characteristicReadSuccess.mac;
            }
            if ((i2 & 2) != 0) {
                bArr = characteristicReadSuccess.value;
            }
            return characteristicReadSuccess.copy(str, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getValue() {
            return this.value;
        }

        public final CharacteristicReadSuccess copy(String mac, byte[] value) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(value, "value");
            return new CharacteristicReadSuccess(mac, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharacteristicReadSuccess)) {
                return false;
            }
            CharacteristicReadSuccess characteristicReadSuccess = (CharacteristicReadSuccess) other;
            return Intrinsics.areEqual(getMac(), characteristicReadSuccess.getMac()) && Arrays.equals(this.value, characteristicReadSuccess.value);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final byte[] getValue() {
            return this.value;
        }

        public int hashCode() {
            return Arrays.hashCode(this.value) + (getMac().hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return Camera2CameraImpl$$ExternalSyntheticOutline1.m("[", getMac(), "] read value: ", StringsKt__StringsJVMKt.decodeToString(this.value));
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("CharacteristicReadSuccess(mac=", this.mac, ", value=", Arrays.toString(this.value), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicWriteFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CharacteristicWriteFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CharacteristicWriteFailed(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ CharacteristicWriteFailed copy$default(CharacteristicWriteFailed characteristicWriteFailed, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = characteristicWriteFailed.mac;
            }
            if ((i2 & 2) != 0) {
                th = characteristicWriteFailed.throwable;
            }
            return characteristicWriteFailed.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final CharacteristicWriteFailed copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new CharacteristicWriteFailed(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharacteristicWriteFailed)) {
                return false;
            }
            CharacteristicWriteFailed characteristicWriteFailed = (CharacteristicWriteFailed) other;
            return Intrinsics.areEqual(this.mac, characteristicWriteFailed.mac) && Intrinsics.areEqual(this.throwable, characteristicWriteFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Failed to write characteristic");
        }

        public String toString() {
            return "CharacteristicWriteFailed(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$CharacteristicWriteSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "(Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CharacteristicWriteSuccess extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CharacteristicWriteSuccess(String mac) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ CharacteristicWriteSuccess copy$default(CharacteristicWriteSuccess characteristicWriteSuccess, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = characteristicWriteSuccess.mac;
            }
            return characteristicWriteSuccess.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public final CharacteristicWriteSuccess copy(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new CharacteristicWriteSuccess(mac);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CharacteristicWriteSuccess) && Intrinsics.areEqual(this.mac, ((CharacteristicWriteSuccess) other).mac);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return this.mac.hashCode();
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Characteristic write success");
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CharacteristicWriteSuccess(mac=", this.mac, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$Connected;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "(Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Connected extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(String mac) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ Connected copy$default(Connected connected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = connected.mac;
            }
            return connected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public final Connected copy(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new Connected(mac);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connected) && Intrinsics.areEqual(this.mac, ((Connected) other).mac);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return this.mac.hashCode();
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Connected to the device");
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Connected(mac=", this.mac, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$Connecting;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "(Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Connecting extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connecting(String mac) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ Connecting copy$default(Connecting connecting, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = connecting.mac;
            }
            return connecting.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public final Connecting copy(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new Connecting(mac);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connecting) && Intrinsics.areEqual(this.mac, ((Connecting) other).mac);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return this.mac.hashCode();
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Connecting to the device");
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Connecting(mac=", this.mac, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\b\u0010 \u001a\u00020\u0003H\u0016J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$Connection133Retrying;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "attempt", "", "delayMs", "", "(Ljava/lang/String;IJ)V", "getAttempt", "()I", "getDelayMs", "()J", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Connection133Retrying extends BleEvent {
        public final int attempt;
        public final long delayMs;
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connection133Retrying(String mac, int i2, long j2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.attempt = i2;
            this.delayMs = j2;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Warn;
        }

        public static /* synthetic */ Connection133Retrying copy$default(Connection133Retrying connection133Retrying, String str, int i2, long j2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = connection133Retrying.mac;
            }
            if ((i3 & 2) != 0) {
                i2 = connection133Retrying.attempt;
            }
            if ((i3 & 4) != 0) {
                j2 = connection133Retrying.delayMs;
            }
            return connection133Retrying.copy(str, i2, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttempt() {
            return this.attempt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public final Connection133Retrying copy(String mac, int attempt, long delayMs) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new Connection133Retrying(mac, attempt, delayMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connection133Retrying)) {
                return false;
            }
            Connection133Retrying connection133Retrying = (Connection133Retrying) other;
            return Intrinsics.areEqual(this.mac, connection133Retrying.mac) && this.attempt == connection133Retrying.attempt && this.delayMs == connection133Retrying.delayMs;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return Long.hashCode(this.delayMs) + F$$ExternalSyntheticOutline0.m(this.attempt, this.mac.hashCode() * 31, 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return PendingValue$$ExternalSyntheticOutline0.m(this.delayMs, "ms", AudioConfigUtil$$ExternalSyntheticOutline1.m(this.attempt, "[", getMac(), "] GATT error 133, retrying (attempt ", ") in "));
        }

        public String toString() {
            return PendingValue$$ExternalSyntheticOutline0.m(this.delayMs, CrashDetailKeys.CLOSED_PARENTHESIS, AudioConfigUtil$$ExternalSyntheticOutline1.m(this.attempt, "Connection133Retrying(mac=", this.mac, ", attempt=", ", delayMs="));
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$ConnectionFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ConnectionFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionFailed(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ ConnectionFailed copy$default(ConnectionFailed connectionFailed, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = connectionFailed.mac;
            }
            if ((i2 & 2) != 0) {
                th = connectionFailed.throwable;
            }
            return connectionFailed.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final ConnectionFailed copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new ConnectionFailed(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionFailed)) {
                return false;
            }
            ConnectionFailed connectionFailed = (ConnectionFailed) other;
            return Intrinsics.areEqual(this.mac, connectionFailed.mac) && Intrinsics.areEqual(this.throwable, connectionFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Failed to connect to the device");
        }

        public String toString() {
            return "ConnectionFailed(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\b\u0010$\u001a\u00020\u0003H\u0016J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$ConnectionRequiredForOperation;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "service", "Ljava/util/UUID;", "characteristic", "throwable", "", "(Ljava/lang/String;Ljava/util/UUID;Ljava/util/UUID;Ljava/lang/Throwable;)V", "getCharacteristic", "()Ljava/util/UUID;", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getService", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ConnectionRequiredForOperation extends BleEvent {
        public final UUID characteristic;
        public final String mac;
        public final LogLevel minLevel;
        public final UUID service;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionRequiredForOperation(String mac, UUID service, UUID characteristic, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.service = service;
            this.characteristic = characteristic;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ ConnectionRequiredForOperation copy$default(ConnectionRequiredForOperation connectionRequiredForOperation, String str, UUID uuid, UUID uuid2, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = connectionRequiredForOperation.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = connectionRequiredForOperation.service;
            }
            if ((i2 & 4) != 0) {
                uuid2 = connectionRequiredForOperation.characteristic;
            }
            if ((i2 & 8) != 0) {
                th = connectionRequiredForOperation.throwable;
            }
            return connectionRequiredForOperation.copy(str, uuid, uuid2, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final ConnectionRequiredForOperation copy(String mac, UUID service, UUID characteristic, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new ConnectionRequiredForOperation(mac, service, characteristic, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionRequiredForOperation)) {
                return false;
            }
            ConnectionRequiredForOperation connectionRequiredForOperation = (ConnectionRequiredForOperation) other;
            return Intrinsics.areEqual(this.mac, connectionRequiredForOperation.mac) && Intrinsics.areEqual(this.service, connectionRequiredForOperation.service) && Intrinsics.areEqual(this.characteristic, connectionRequiredForOperation.characteristic) && Intrinsics.areEqual(this.throwable, connectionRequiredForOperation.throwable);
        }

        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final UUID getService() {
            return this.service;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + ((this.characteristic.hashCode() + ((this.service.hashCode() + (this.mac.hashCode() * 31)) * 31)) * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Connection required for operation, service: " + this.service + ", characteristic: " + this.characteristic;
        }

        public String toString() {
            return "ConnectionRequiredForOperation(mac=" + this.mac + ", service=" + this.service + ", characteristic=" + this.characteristic + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\b\u0010!\u001a\u00020\u0003H\u0016J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$DescriptorWriteFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "uuid", "Ljava/util/UUID;", "throwable", "", "(Ljava/lang/String;Ljava/util/UUID;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "getUuid", "()Ljava/util/UUID;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DescriptorWriteFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;
        public final UUID uuid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DescriptorWriteFailed(String mac, UUID uuid, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.uuid = uuid;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ DescriptorWriteFailed copy$default(DescriptorWriteFailed descriptorWriteFailed, String str, UUID uuid, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = descriptorWriteFailed.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = descriptorWriteFailed.uuid;
            }
            if ((i2 & 4) != 0) {
                th = descriptorWriteFailed.throwable;
            }
            return descriptorWriteFailed.copy(str, uuid, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getUuid() {
            return this.uuid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final DescriptorWriteFailed copy(String mac, UUID uuid, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new DescriptorWriteFailed(mac, uuid, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptorWriteFailed)) {
                return false;
            }
            DescriptorWriteFailed descriptorWriteFailed = (DescriptorWriteFailed) other;
            return Intrinsics.areEqual(this.mac, descriptorWriteFailed.mac) && Intrinsics.areEqual(this.uuid, descriptorWriteFailed.uuid) && Intrinsics.areEqual(this.throwable, descriptorWriteFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public final UUID getUuid() {
            return this.uuid;
        }

        public int hashCode() {
            return this.throwable.hashCode() + ((this.uuid.hashCode() + (this.mac.hashCode() * 31)) * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Failed to write descriptor, uuid: " + this.uuid;
        }

        public String toString() {
            return "DescriptorWriteFailed(mac=" + this.mac + ", uuid=" + this.uuid + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$DescriptorWriteSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "uuid", "Ljava/util/UUID;", "(Ljava/lang/String;Ljava/util/UUID;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getUuid", "()Ljava/util/UUID;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DescriptorWriteSuccess extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final UUID uuid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DescriptorWriteSuccess(String mac, UUID uuid) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            this.mac = mac;
            this.uuid = uuid;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ DescriptorWriteSuccess copy$default(DescriptorWriteSuccess descriptorWriteSuccess, String str, UUID uuid, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = descriptorWriteSuccess.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = descriptorWriteSuccess.uuid;
            }
            return descriptorWriteSuccess.copy(str, uuid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getUuid() {
            return this.uuid;
        }

        public final DescriptorWriteSuccess copy(String mac, UUID uuid) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            return new DescriptorWriteSuccess(mac, uuid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptorWriteSuccess)) {
                return false;
            }
            DescriptorWriteSuccess descriptorWriteSuccess = (DescriptorWriteSuccess) other;
            return Intrinsics.areEqual(this.mac, descriptorWriteSuccess.mac) && Intrinsics.areEqual(this.uuid, descriptorWriteSuccess.uuid);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final UUID getUuid() {
            return this.uuid;
        }

        public int hashCode() {
            return this.uuid.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Descriptor write success, uuid: " + this.uuid;
        }

        public String toString() {
            return "DescriptorWriteSuccess(mac=" + this.mac + ", uuid=" + this.uuid + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$Disconnected;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Disconnected extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disconnected(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Warn;
        }

        public static /* synthetic */ Disconnected copy$default(Disconnected disconnected, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = disconnected.mac;
            }
            if ((i2 & 2) != 0) {
                th = disconnected.throwable;
            }
            return disconnected.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Disconnected copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new Disconnected(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disconnected)) {
                return false;
            }
            Disconnected disconnected = (Disconnected) other;
            return Intrinsics.areEqual(this.mac, disconnected.mac) && Intrinsics.areEqual(this.throwable, disconnected.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Disconnected from the device");
        }

        public String toString() {
            return "Disconnected(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$MtuChangeFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MtuChangeFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MtuChangeFailed(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ MtuChangeFailed copy$default(MtuChangeFailed mtuChangeFailed, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = mtuChangeFailed.mac;
            }
            if ((i2 & 2) != 0) {
                th = mtuChangeFailed.throwable;
            }
            return mtuChangeFailed.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final MtuChangeFailed copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new MtuChangeFailed(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MtuChangeFailed)) {
                return false;
            }
            MtuChangeFailed mtuChangeFailed = (MtuChangeFailed) other;
            return Intrinsics.areEqual(this.mac, mtuChangeFailed.mac) && Intrinsics.areEqual(this.throwable, mtuChangeFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Failed to change MTU");
        }

        public String toString() {
            return "MtuChangeFailed(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$MtuChanged;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "mtu", "", "(Ljava/lang/String;I)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getMtu", "()I", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MtuChanged extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final int mtu;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MtuChanged(String mac, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.mtu = i2;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ MtuChanged copy$default(MtuChanged mtuChanged, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = mtuChanged.mac;
            }
            if ((i3 & 2) != 0) {
                i2 = mtuChanged.mtu;
            }
            return mtuChanged.copy(str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMtu() {
            return this.mtu;
        }

        public final MtuChanged copy(String mac, int mtu) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new MtuChanged(mac, mtu);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MtuChanged)) {
                return false;
            }
            MtuChanged mtuChanged = (MtuChanged) other;
            return Intrinsics.areEqual(this.mac, mtuChanged.mac) && this.mtu == mtuChanged.mtu;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final int getMtu() {
            return this.mtu;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return Integer.hashCode(this.mtu) + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.mtu, "[", getMac(), "] MTU changed, mtu: ");
        }

        public String toString() {
            return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.mtu, "MtuChanged(mac=", this.mac, ", mtu=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$RequestingMtu;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "targetMtu", "", "(Ljava/lang/String;I)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getTargetMtu", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RequestingMtu extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final int targetMtu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestingMtu(String mac, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.targetMtu = i2;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ RequestingMtu copy$default(RequestingMtu requestingMtu, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = requestingMtu.mac;
            }
            if ((i3 & 2) != 0) {
                i2 = requestingMtu.targetMtu;
            }
            return requestingMtu.copy(str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTargetMtu() {
            return this.targetMtu;
        }

        public final RequestingMtu copy(String mac, int targetMtu) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new RequestingMtu(mac, targetMtu);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestingMtu)) {
                return false;
            }
            RequestingMtu requestingMtu = (RequestingMtu) other;
            return Intrinsics.areEqual(this.mac, requestingMtu.mac) && this.targetMtu == requestingMtu.targetMtu;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final int getTargetMtu() {
            return this.targetMtu;
        }

        public int hashCode() {
            return Integer.hashCode(this.targetMtu) + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.targetMtu, "[", getMac(), "] Requesting MTU of ");
        }

        public String toString() {
            return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.targetMtu, "RequestingMtu(mac=", this.mac, ", targetMtu=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$RequestingMtuResult;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "success", "", "(Ljava/lang/String;Z)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RequestingMtuResult extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final boolean success;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestingMtuResult(String mac, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.success = z2;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ RequestingMtuResult copy$default(RequestingMtuResult requestingMtuResult, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = requestingMtuResult.mac;
            }
            if ((i2 & 2) != 0) {
                z2 = requestingMtuResult.success;
            }
            return requestingMtuResult.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final RequestingMtuResult copy(String mac, boolean success) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new RequestingMtuResult(mac, success);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestingMtuResult)) {
                return false;
            }
            RequestingMtuResult requestingMtuResult = (RequestingMtuResult) other;
            return Intrinsics.areEqual(this.mac, requestingMtuResult.mac) && this.success == requestingMtuResult.success;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success) + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return L$$ExternalSyntheticOutline0.m("[", getMac(), "] Requesting MTU result for the device, success: ", this.success);
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("RequestingMtuResult(mac=", this.mac, ", success=", CrashDetailKeys.CLOSED_PARENTHESIS, this.success);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$RssiReadFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RssiReadFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RssiReadFailed(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ RssiReadFailed copy$default(RssiReadFailed rssiReadFailed, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = rssiReadFailed.mac;
            }
            if ((i2 & 2) != 0) {
                th = rssiReadFailed.throwable;
            }
            return rssiReadFailed.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final RssiReadFailed copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new RssiReadFailed(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RssiReadFailed)) {
                return false;
            }
            RssiReadFailed rssiReadFailed = (RssiReadFailed) other;
            return Intrinsics.areEqual(this.mac, rssiReadFailed.mac) && Intrinsics.areEqual(this.throwable, rssiReadFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Failed to read RSSI");
        }

        public String toString() {
            return "RssiReadFailed(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$RssiReadSuccess;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "rssi", "", "(Ljava/lang/String;I)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getRssi", "()I", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RssiReadSuccess extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final int rssi;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RssiReadSuccess(String mac, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.rssi = i2;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ RssiReadSuccess copy$default(RssiReadSuccess rssiReadSuccess, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = rssiReadSuccess.mac;
            }
            if ((i3 & 2) != 0) {
                i2 = rssiReadSuccess.rssi;
            }
            return rssiReadSuccess.copy(str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRssi() {
            return this.rssi;
        }

        public final RssiReadSuccess copy(String mac, int rssi) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new RssiReadSuccess(mac, rssi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RssiReadSuccess)) {
                return false;
            }
            RssiReadSuccess rssiReadSuccess = (RssiReadSuccess) other;
            return Intrinsics.areEqual(this.mac, rssiReadSuccess.mac) && this.rssi == rssiReadSuccess.rssi;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final int getRssi() {
            return this.rssi;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return Integer.hashCode(this.rssi) + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.rssi, "[", getMac(), "] RSSI read success, rssi: ");
        }

        public String toString() {
            return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.rssi, "RssiReadSuccess(mac=", this.mac, ", rssi=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$ServiceDiscoveryFailed;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ServiceDiscoveryFailed extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceDiscoveryFailed(String mac, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ ServiceDiscoveryFailed copy$default(ServiceDiscoveryFailed serviceDiscoveryFailed, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = serviceDiscoveryFailed.mac;
            }
            if ((i2 & 2) != 0) {
                th = serviceDiscoveryFailed.throwable;
            }
            return serviceDiscoveryFailed.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final ServiceDiscoveryFailed copy(String mac, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new ServiceDiscoveryFailed(mac, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServiceDiscoveryFailed)) {
                return false;
            }
            ServiceDiscoveryFailed serviceDiscoveryFailed = (ServiceDiscoveryFailed) other;
            return Intrinsics.areEqual(this.mac, serviceDiscoveryFailed.mac) && Intrinsics.areEqual(this.throwable, serviceDiscoveryFailed.throwable);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Service discovery failed");
        }

        public String toString() {
            return "ServiceDiscoveryFailed(mac=" + this.mac + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\b\u0010$\u001a\u00020\u0003H\u0016J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$ServiceNotFoundForOperation;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "service", "Ljava/util/UUID;", "characteristic", "throwable", "", "(Ljava/lang/String;Ljava/util/UUID;Ljava/util/UUID;Ljava/lang/Throwable;)V", "getCharacteristic", "()Ljava/util/UUID;", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getService", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ServiceNotFoundForOperation extends BleEvent {
        public final UUID characteristic;
        public final String mac;
        public final LogLevel minLevel;
        public final UUID service;
        public final Severity severity;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceNotFoundForOperation(String mac, UUID service, UUID characteristic, Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.mac = mac;
            this.service = service;
            this.characteristic = characteristic;
            this.throwable = throwable;
            this.minLevel = LogLevel.Warnings;
            this.severity = Severity.Error;
        }

        public static /* synthetic */ ServiceNotFoundForOperation copy$default(ServiceNotFoundForOperation serviceNotFoundForOperation, String str, UUID uuid, UUID uuid2, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = serviceNotFoundForOperation.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = serviceNotFoundForOperation.service;
            }
            if ((i2 & 4) != 0) {
                uuid2 = serviceNotFoundForOperation.characteristic;
            }
            if ((i2 & 8) != 0) {
                th = serviceNotFoundForOperation.throwable;
            }
            return serviceNotFoundForOperation.copy(str, uuid, uuid2, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final ServiceNotFoundForOperation copy(String mac, UUID service, UUID characteristic, Throwable throwable) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new ServiceNotFoundForOperation(mac, service, characteristic, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServiceNotFoundForOperation)) {
                return false;
            }
            ServiceNotFoundForOperation serviceNotFoundForOperation = (ServiceNotFoundForOperation) other;
            return Intrinsics.areEqual(this.mac, serviceNotFoundForOperation.mac) && Intrinsics.areEqual(this.service, serviceNotFoundForOperation.service) && Intrinsics.areEqual(this.characteristic, serviceNotFoundForOperation.characteristic) && Intrinsics.areEqual(this.throwable, serviceNotFoundForOperation.throwable);
        }

        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final UUID getService() {
            return this.service;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode() + ((this.characteristic.hashCode() + ((this.service.hashCode() + (this.mac.hashCode() * 31)) * 31)) * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Service not found for operation, service: " + this.service + ", characteristic: " + this.characteristic;
        }

        public String toString() {
            return "ServiceNotFoundForOperation(mac=" + this.mac + ", service=" + this.service + ", characteristic=" + this.characteristic + ", throwable=" + this.throwable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$ServicesDiscovered;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "services", "", "Ljava/util/UUID;", "(Ljava/lang/String;Ljava/util/List;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getServices", "()Ljava/util/List;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ServicesDiscovered extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final List<UUID> services;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServicesDiscovered(String mac, List<UUID> services) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(services, "services");
            this.mac = mac;
            this.services = services;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ServicesDiscovered copy$default(ServicesDiscovered servicesDiscovered, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = servicesDiscovered.mac;
            }
            if ((i2 & 2) != 0) {
                list = servicesDiscovered.services;
            }
            return servicesDiscovered.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public final List<UUID> component2() {
            return this.services;
        }

        public final ServicesDiscovered copy(String mac, List<UUID> services) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(services, "services");
            return new ServicesDiscovered(mac, services);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServicesDiscovered)) {
                return false;
            }
            ServicesDiscovered servicesDiscovered = (ServicesDiscovered) other;
            return Intrinsics.areEqual(this.mac, servicesDiscovered.mac) && Intrinsics.areEqual(this.services, servicesDiscovered.services);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final List<UUID> getServices() {
            return this.services;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return this.services.hashCode() + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Services discovered: " + this.services;
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("ServicesDiscovered(mac=", this.mac, ", services=", CrashDetailKeys.CLOSED_PARENTHESIS, this.services);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "", "(Ljava/lang/String;I)V", "Info", "Warn", "Error", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Severity {
        Info,
        Warn,
        Error;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Severity> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$TryingToConnect;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "(Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class TryingToConnect extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TryingToConnect(String mac) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ TryingToConnect copy$default(TryingToConnect tryingToConnect, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = tryingToConnect.mac;
            }
            return tryingToConnect.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public final TryingToConnect copy(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new TryingToConnect(mac);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TryingToConnect) && Intrinsics.areEqual(this.mac, ((TryingToConnect) other).mac);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return this.mac.hashCode();
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", getMac(), "] Trying to connect to the device");
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TryingToConnect(mac=", this.mac, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$WaitingForLockDuration;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "duration", "", "(Ljava/lang/String;J)V", "getDuration", "()J", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class WaitingForLockDuration extends BleEvent {
        public final long duration;
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaitingForLockDuration(String mac, long j2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.duration = j2;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ WaitingForLockDuration copy$default(WaitingForLockDuration waitingForLockDuration, String str, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = waitingForLockDuration.mac;
            }
            if ((i2 & 2) != 0) {
                j2 = waitingForLockDuration.duration;
            }
            return waitingForLockDuration.copy(str, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        public final WaitingForLockDuration copy(String mac, long duration) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new WaitingForLockDuration(mac, duration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitingForLockDuration)) {
                return false;
            }
            WaitingForLockDuration waitingForLockDuration = (WaitingForLockDuration) other;
            return Intrinsics.areEqual(this.mac, waitingForLockDuration.mac) && this.duration == waitingForLockDuration.duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public int hashCode() {
            return Long.hashCode(this.duration) + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.duration, "[", getMac(), "] Waiting for lock duration, duration: ");
            sbM.append(" ms");
            return sbM.toString();
        }

        public String toString() {
            StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.duration, "WaitingForLockDuration(mac=", this.mac, ", duration=");
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$WaitingForLockDurationTimeout;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "timeout", "", "(Ljava/lang/String;J)V", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getTimeout", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class WaitingForLockDurationTimeout extends BleEvent {
        public final String mac;
        public final LogLevel minLevel;
        public final Severity severity;
        public final long timeout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaitingForLockDurationTimeout(String mac, long j2) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            this.timeout = j2;
            this.minLevel = LogLevel.Events;
            this.severity = Severity.Warn;
        }

        public static /* synthetic */ WaitingForLockDurationTimeout copy$default(WaitingForLockDurationTimeout waitingForLockDurationTimeout, String str, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = waitingForLockDurationTimeout.mac;
            }
            if ((i2 & 2) != 0) {
                j2 = waitingForLockDurationTimeout.timeout;
            }
            return waitingForLockDurationTimeout.copy(str, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimeout() {
            return this.timeout;
        }

        public final WaitingForLockDurationTimeout copy(String mac, long timeout) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            return new WaitingForLockDurationTimeout(mac, timeout);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitingForLockDurationTimeout)) {
                return false;
            }
            WaitingForLockDurationTimeout waitingForLockDurationTimeout = (WaitingForLockDurationTimeout) other;
            return Intrinsics.areEqual(this.mac, waitingForLockDurationTimeout.mac) && this.timeout == waitingForLockDurationTimeout.timeout;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final long getTimeout() {
            return this.timeout;
        }

        public int hashCode() {
            return Long.hashCode(this.timeout) + (this.mac.hashCode() * 31);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.timeout, "[", getMac(), "] Waiting for lock duration timeout of ");
            sbM.append(" ms");
            return sbM.toString();
        }

        public String toString() {
            StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.timeout, "WaitingForLockDurationTimeout(mac=", this.mac, ", timeout=");
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: BleEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0096\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0003H\u0016J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/citibox/ble/data/datasources/device/BleEvent$WritingCharacteristic;", "Lcom/citibox/ble/data/datasources/device/BleEvent;", "mac", "", "service", "Ljava/util/UUID;", "characteristic", "data", "", "writeType", "Lcom/citibox/ble/models/WriteType;", "(Ljava/lang/String;Ljava/util/UUID;Ljava/util/UUID;[BLcom/citibox/ble/models/WriteType;)V", "getCharacteristic", "()Ljava/util/UUID;", "getData", "()[B", "getMac", "()Ljava/lang/String;", "minLevel", "Lcom/citibox/ble/log/LogLevel;", "getMinLevel", "()Lcom/citibox/ble/log/LogLevel;", "getService", "severity", "Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getSeverity", "()Lcom/citibox/ble/data/datasources/device/BleEvent$Severity;", "getWriteType", "()Lcom/citibox/ble/models/WriteType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "render", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class WritingCharacteristic extends BleEvent {
        public final UUID characteristic;
        public final byte[] data;
        public final String mac;
        public final LogLevel minLevel;
        public final UUID service;
        public final Severity severity;
        public final WriteType writeType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WritingCharacteristic(String mac, UUID service, UUID characteristic, byte[] data, WriteType writeType) {
            super(null);
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(writeType, "writeType");
            this.mac = mac;
            this.service = service;
            this.characteristic = characteristic;
            this.data = data;
            this.writeType = writeType;
            this.minLevel = LogLevel.Data;
            this.severity = Severity.Info;
        }

        public static /* synthetic */ WritingCharacteristic copy$default(WritingCharacteristic writingCharacteristic, String str, UUID uuid, UUID uuid2, byte[] bArr, WriteType writeType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = writingCharacteristic.mac;
            }
            if ((i2 & 2) != 0) {
                uuid = writingCharacteristic.service;
            }
            if ((i2 & 4) != 0) {
                uuid2 = writingCharacteristic.characteristic;
            }
            if ((i2 & 8) != 0) {
                bArr = writingCharacteristic.data;
            }
            if ((i2 & 16) != 0) {
                writeType = writingCharacteristic.writeType;
            }
            WriteType writeType2 = writeType;
            UUID uuid3 = uuid2;
            return writingCharacteristic.copy(str, uuid, uuid3, bArr, writeType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UUID getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final WriteType getWriteType() {
            return this.writeType;
        }

        public final WritingCharacteristic copy(String mac, UUID service, UUID characteristic, byte[] data, WriteType writeType) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(writeType, "writeType");
            return new WritingCharacteristic(mac, service, characteristic, data, writeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WritingCharacteristic)) {
                return false;
            }
            WritingCharacteristic writingCharacteristic = (WritingCharacteristic) other;
            return Intrinsics.areEqual(getMac(), writingCharacteristic.getMac()) && Intrinsics.areEqual(this.service, writingCharacteristic.service) && Intrinsics.areEqual(this.characteristic, writingCharacteristic.characteristic) && Arrays.equals(this.data, writingCharacteristic.data) && this.writeType == writingCharacteristic.writeType;
        }

        public final UUID getCharacteristic() {
            return this.characteristic;
        }

        public final byte[] getData() {
            return this.data;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String getMac() {
            return this.mac;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public LogLevel getMinLevel() {
            return this.minLevel;
        }

        public final UUID getService() {
            return this.service;
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public Severity getSeverity() {
            return this.severity;
        }

        public final WriteType getWriteType() {
            return this.writeType;
        }

        public int hashCode() {
            return this.writeType.hashCode() + FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m((this.characteristic.hashCode() + ((this.service.hashCode() + (getMac().hashCode() * 31)) * 31)) * 31, 31, this.data);
        }

        @Override // com.citibox.ble.data.datasources.device.BleEvent
        public String render() {
            return "[" + getMac() + "] Writing characteristic, service: " + this.service + ", characteristic: " + this.characteristic + ", data: " + StringsKt__StringsJVMKt.decodeToString(this.data) + ", writeType: " + this.writeType;
        }

        public String toString() {
            return "WritingCharacteristic(mac=" + this.mac + ", service=" + this.service + ", characteristic=" + this.characteristic + ", data=" + Arrays.toString(this.data) + ", writeType=" + this.writeType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private BleEvent() {
    }

    public /* synthetic */ BleEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getMac();

    public abstract LogLevel getMinLevel();

    public abstract Severity getSeverity();

    public Throwable getThrowable() {
        return null;
    }

    public abstract String render();
}
