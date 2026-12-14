package com.amazon.rabbit.android.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class ConnectedDevicesDaggerModule$$ModuleAdapter extends ModuleAdapter<ConnectedDevicesDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesDeliveryCompleteManager", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesDeliveryOptionsGenerator", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesHandoffDeliveryActivity", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesHandoffIntentHandler", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesSyncManager", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesActivity", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesStopTransitionActivity", "members/com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesEmergencyCallDelegateImpl", "members/com.amazon.rabbit.android.data.device.DeviceIdProvider", "com.amazon.rabbit.android.lasthundredyards.shared.repository.LastHundredYardsRepository", "com.amazon.rabbit.android.business.navigation.NavigationEventManager", "members/com.amazon.rabbit.android.onroad.core.addressinfo.NotesGate", "com.amazon.rabbit.android.bunny.RabbitTravelActivityStateListener", "members/com.amazon.rabbit.android.robot.RobotDeliveryGate", "com.amazon.rabbit.android.business.itinerary.StopExecutionDataManager", "members/com.amazon.rabbit.android.data.manager.SessionRepository", "members/com.amazon.rabbit.android.onroad.core.substops.SubstopCompletionStatusHelper", "members/com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStoreContext", "members/com.amazon.rabbit.android.business.stops.TransportRequests", "members/com.amazon.rabbit.android.data.transporter.TransporterAttributeStore", "members/com.amazon.rabbit.android.dvic.data.d2v.DriverToVehicleLinkStore", "members/com.amazon.rabbit.android.dvic.business.DriverToVehicleLinkManager", "com.amazon.rabbit.platform.messagebus.MessageBusQueueService"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public ConnectedDevicesDaggerModule$$ModuleAdapter() {
        super(ConnectedDevicesDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public ConnectedDevicesDaggerModule newModule() {
        return new ConnectedDevicesDaggerModule();
    }
}
