package com.amazon.rabbitjj.featureconfigs.deviceeligibility;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: DeviceEligibilityConfigManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002$%B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/deviceeligibility/DeviceEligibilityConfig;", "", "deviceAccessAllowed", "", "pollFrequencyMinutes", "", "<init>", "(ZJ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDeviceAccessAllowed$annotations", "()V", "getDeviceAccessAllowed", "()Z", "getPollFrequencyMinutes$annotations", "getPollFrequencyMinutes", "()J", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$public_release", "Companion", "$serializer", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class DeviceEligibilityConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DEFAULT_POLL_FREQUENCY_MINUTES = 60;
    public static final long MIN_POLL_FREQUENCY_MINUTES = 15;
    private final boolean deviceAccessAllowed;
    private final long pollFrequencyMinutes;

    /* JADX INFO: compiled from: DeviceEligibilityConfigManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/deviceeligibility/DeviceEligibilityConfig$Companion;", "", "<init>", "()V", "DEFAULT_POLL_FREQUENCY_MINUTES", "", "MIN_POLL_FREQUENCY_MINUTES", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbitjj/featureconfigs/deviceeligibility/DeviceEligibilityConfig;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<DeviceEligibilityConfig> serializer() {
            return DeviceEligibilityConfig$$serializer.INSTANCE;
        }
    }

    public DeviceEligibilityConfig() {
        this(false, 0L, 3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ DeviceEligibilityConfig(int i2, boolean z2, long j2, SerializationConstructorMarker serializationConstructorMarker) {
        this.deviceAccessAllowed = (i2 & 1) == 0 ? true : z2;
        if ((i2 & 2) == 0) {
            this.pollFrequencyMinutes = 60L;
        } else {
            this.pollFrequencyMinutes = j2;
        }
    }

    public DeviceEligibilityConfig(boolean z2, long j2) {
        this.deviceAccessAllowed = z2;
        this.pollFrequencyMinutes = j2;
    }

    public /* synthetic */ DeviceEligibilityConfig(boolean z2, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? 60L : j2);
    }

    public static /* synthetic */ DeviceEligibilityConfig copy$default(DeviceEligibilityConfig deviceEligibilityConfig, boolean z2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = deviceEligibilityConfig.deviceAccessAllowed;
        }
        if ((i2 & 2) != 0) {
            j2 = deviceEligibilityConfig.pollFrequencyMinutes;
        }
        return deviceEligibilityConfig.copy(z2, j2);
    }

    public static /* synthetic */ void getDeviceAccessAllowed$annotations() {
    }

    public static /* synthetic */ void getPollFrequencyMinutes$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$public_release(DeviceEligibilityConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !self.deviceAccessAllowed) {
            output.encodeBooleanElement(serialDesc, 0, self.deviceAccessAllowed);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.pollFrequencyMinutes == 60) {
            return;
        }
        output.encodeLongElement(serialDesc, 1, self.pollFrequencyMinutes);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDeviceAccessAllowed() {
        return this.deviceAccessAllowed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPollFrequencyMinutes() {
        return this.pollFrequencyMinutes;
    }

    public final DeviceEligibilityConfig copy(boolean deviceAccessAllowed, long pollFrequencyMinutes) {
        return new DeviceEligibilityConfig(deviceAccessAllowed, pollFrequencyMinutes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceEligibilityConfig)) {
            return false;
        }
        DeviceEligibilityConfig deviceEligibilityConfig = (DeviceEligibilityConfig) other;
        return this.deviceAccessAllowed == deviceEligibilityConfig.deviceAccessAllowed && this.pollFrequencyMinutes == deviceEligibilityConfig.pollFrequencyMinutes;
    }

    public final boolean getDeviceAccessAllowed() {
        return this.deviceAccessAllowed;
    }

    public final long getPollFrequencyMinutes() {
        return this.pollFrequencyMinutes;
    }

    public int hashCode() {
        return Long.hashCode(this.pollFrequencyMinutes) + (Boolean.hashCode(this.deviceAccessAllowed) * 31);
    }

    public String toString() {
        return "DeviceEligibilityConfig(deviceAccessAllowed=" + this.deviceAccessAllowed + ", pollFrequencyMinutes=" + this.pollFrequencyMinutes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
