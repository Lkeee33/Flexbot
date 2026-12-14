package com.amazon.rabbitjj.jackjack;

import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbitjj.common.JJVersionTracker;
import com.amazon.rabbitjj.common.JJVersionUtils;
import com.amazon.rabbitjj.featureflags.RabbitJJWeblabs;
import com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesController;
import com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate;
import com.amazon.rabbitjjandroid.interfaces.HardwareStatus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectedDevicesGateImpl.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0016J\b\u0010 \u001a\u00020\u000eH\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010#\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectedDevicesGateImpl;", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "connectedDevicesController", "Lkotlin/Function0;", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesController;", "jjVersionTracker", "Lcom/amazon/rabbitjj/common/JJVersionTracker;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;Lkotlin/jvm/functions/Function0;Lcom/amazon/rabbitjj/common/JJVersionTracker;)V", "isEnabled", "", "isHardwareConnected", "isEnabledAndConnected", "isImAlreadyHereEnabled", "isGeofenceEnforcementEnabled", "isSimultaneousDeliveryEnabled", "isBunnyLocationSourceEnabled", "isHandoffProtocolEnabled", "isEmergencyCallEnabled", "isDeviceActiveStateEnabled", "hasConnectedDeviceSession", "isGeocodeReportingEnabled", "isPhoneLocationForwardingEnabled", "isVanUpMinimapEnabled", "isNavHintsEnabled", "isClearRecordEnabled", "isSeamlessSignatureEnabled", "isWhatsNewEnabled", "isRobotAssistDeliveryEnabled", "isTrainingGateEnabled", "isTrInstructionsConfigEnabled", "isHubStopActivationEnabled", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectedDevicesGateImpl implements ConnectedDevicesGate {
    private static final String TAG = "ConnectedDevicesGate";
    public static final String VAN_UP_MIN_JJ_VERSION = "2.0.4694.0";
    private final Function0<ConnectedDevicesController> connectedDevicesController;
    private final JJVersionTracker jjVersionTracker;
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectedDevicesGateImpl(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade, Function0<? extends ConnectedDevicesController> connectedDevicesController, JJVersionTracker jjVersionTracker) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        Intrinsics.checkNotNullParameter(connectedDevicesController, "connectedDevicesController");
        Intrinsics.checkNotNullParameter(jjVersionTracker, "jjVersionTracker");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
        this.connectedDevicesController = connectedDevicesController;
        this.jjVersionTracker = jjVersionTracker;
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean hasConnectedDeviceSession() {
        return isEnabled() && this.connectedDevicesController.invoke().getHardwareStatus().getValue() != HardwareStatus.NO_PAIRED_DEVICE;
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isBunnyLocationSourceEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_BUNNY_LOCATION_SOURCE, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isClearRecordEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.CLEAR_RECORD, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isDeviceActiveStateEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_DEVICE_ACTIVE_STATE, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isEmergencyCallEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_EMERGENCY_CALLING, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isEnabled() {
        return this.weblabManager.isTreatment(Weblab.JACKJACK_CONNECTED_WEARABLES, new String[0]) && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.JACKJACK_CONNECTED_WEARABLES);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isEnabledAndConnected() {
        return isEnabled() && isHardwareConnected();
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isGeocodeReportingEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_GEOCODE_REPORTING, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isGeofenceEnforcementEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_GEOFENCE_ENFORCEMENT, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isHandoffProtocolEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_HANDOFF_PROTOCOL_FEATURE, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isHardwareConnected() {
        return this.connectedDevicesController.invoke().getHardwareStatus().getValue() == HardwareStatus.CONNECTED;
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isHubStopActivationEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.HUB_STOP_ACTIVATION, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isImAlreadyHereEnabled() {
        return this.weblabManager.isTreatment(Weblab.JACKJACK_IM_ALREADY_HERE, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isNavHintsEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_NAV_HINTS, "T1");
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isPhoneLocationForwardingEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_PHONE_LOCATION_FORWARD, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isRobotAssistDeliveryEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.ROBOT_DELIVERY_ASSIST, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isSeamlessSignatureEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.SEAMLESS_SIGNATURE, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isSimultaneousDeliveryEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_SIMULTANEOUS_DELIVERY, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isTrInstructionsConfigEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.TR_INSTRUCTIONS_CONFIG, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isTrainingGateEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.TRAINING_GATE, new String[0]);
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isVanUpMinimapEnabled() {
        boolean z2 = isEnabled() && this.weblabManager.isTreatment(Weblab.JACKJACK_VAN_UP_MINIMAP, new String[0]);
        String value = this.jjVersionTracker.getJjAppVersionFlow().getValue();
        boolean zIsVersionAtLeast = JJVersionUtils.INSTANCE.isVersionAtLeast(value, VAN_UP_MIN_JJ_VERSION);
        boolean z3 = z2 && zIsVersionAtLeast;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("[VAN-UP] gate weblabOn=", " jjVersion=", value, " min=2.0.4694.0 versionOk=", z2);
        sbM.append(zIsVersionAtLeast);
        sbM.append(" -> enabled=");
        sbM.append(z3);
        Log.i(TAG, sbM.toString());
        return z3;
    }

    @Override // com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesGate
    public boolean isWhatsNewEnabled() {
        return isEnabled() && this.weblabManager.isTreatment(RabbitJJWeblabs.WHATS_NEW, new String[0]);
    }
}
