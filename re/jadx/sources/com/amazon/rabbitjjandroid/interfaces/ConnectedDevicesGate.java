package com.amazon.rabbitjjandroid.interfaces;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectedDevicesGate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesGate;", "", "isEnabled", "", "isEnabledAndConnected", "isHardwareConnected", "isImAlreadyHereEnabled", "isGeofenceEnforcementEnabled", "isSimultaneousDeliveryEnabled", "isBunnyLocationSourceEnabled", "isPhoneLocationForwardingEnabled", "isHandoffProtocolEnabled", "isEmergencyCallEnabled", "isDeviceActiveStateEnabled", "hasConnectedDeviceSession", "isVanUpMinimapEnabled", "isGeocodeReportingEnabled", "isNavHintsEnabled", "isClearRecordEnabled", "isSeamlessSignatureEnabled", "isWhatsNewEnabled", "isRobotAssistDeliveryEnabled", "isTrainingGateEnabled", "isTrInstructionsConfigEnabled", "isHubStopActivationEnabled", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesGate {

    /* JADX INFO: compiled from: ConnectedDevicesGate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isHubStopActivationEnabled(ConnectedDevicesGate connectedDevicesGate) {
            return ConnectedDevicesGate.super.isHubStopActivationEnabled();
        }

        @Deprecated
        public static boolean isTrInstructionsConfigEnabled(ConnectedDevicesGate connectedDevicesGate) {
            return ConnectedDevicesGate.super.isTrInstructionsConfigEnabled();
        }

        @Deprecated
        public static boolean isTrainingGateEnabled(ConnectedDevicesGate connectedDevicesGate) {
            return ConnectedDevicesGate.super.isTrainingGateEnabled();
        }
    }

    boolean hasConnectedDeviceSession();

    boolean isBunnyLocationSourceEnabled();

    boolean isClearRecordEnabled();

    boolean isDeviceActiveStateEnabled();

    boolean isEmergencyCallEnabled();

    boolean isEnabled();

    boolean isEnabledAndConnected();

    boolean isGeocodeReportingEnabled();

    boolean isGeofenceEnforcementEnabled();

    boolean isHandoffProtocolEnabled();

    boolean isHardwareConnected();

    default boolean isHubStopActivationEnabled() {
        return false;
    }

    boolean isImAlreadyHereEnabled();

    boolean isNavHintsEnabled();

    boolean isPhoneLocationForwardingEnabled();

    boolean isRobotAssistDeliveryEnabled();

    boolean isSeamlessSignatureEnabled();

    boolean isSimultaneousDeliveryEnabled();

    default boolean isTrInstructionsConfigEnabled() {
        return false;
    }

    default boolean isTrainingGateEnabled() {
        return false;
    }

    boolean isVanUpMinimapEnabled();

    boolean isWhatsNewEnabled();
}
