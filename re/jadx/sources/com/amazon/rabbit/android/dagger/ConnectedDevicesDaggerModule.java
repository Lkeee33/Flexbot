package com.amazon.rabbit.android.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.RabbitTravelActivityStateListener;
import com.amazon.rabbit.android.business.itinerary.StopExecutionDataManager;
import com.amazon.rabbit.android.business.navigation.NavigationEventManager;
import com.amazon.rabbit.android.business.stops.TransportRequests;
import com.amazon.rabbit.android.data.device.DeviceIdProvider;
import com.amazon.rabbit.android.data.manager.SessionRepository;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.dvic.business.DriverToVehicleLinkManager;
import com.amazon.rabbit.android.dvic.data.d2v.DriverToVehicleLinkStore;
import com.amazon.rabbit.android.lasthundredyards.shared.repository.LastHundredYardsRepository;
import com.amazon.rabbit.android.onroad.core.addressinfo.NotesGate;
import com.amazon.rabbit.android.onroad.core.substops.SubstopCompletionStatusHelper;
import com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStoreContext;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesActivity;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesDeliveryCompleteManager;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesDeliveryOptionsGenerator;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesEmergencyCallDelegateImpl;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesHandoffDeliveryActivity;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesHandoffIntentHandler;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesStopTransitionActivity;
import com.amazon.rabbit.android.presentation.connecteddevices.ConnectedDevicesSyncManager;
import com.amazon.rabbit.android.robot.RobotDeliveryGate;
import com.amazon.rabbit.platform.messagebus.MessageBusQueueService;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectedDevicesDaggerModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dagger/ConnectedDevicesDaggerModule;", "", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {ConnectedDevicesDeliveryCompleteManager.class, ConnectedDevicesDeliveryOptionsGenerator.class, ConnectedDevicesHandoffDeliveryActivity.class, ConnectedDevicesHandoffIntentHandler.class, ConnectedDevicesSyncManager.class, ConnectedDevicesActivity.class, ConnectedDevicesStopTransitionActivity.class, ConnectedDevicesEmergencyCallDelegateImpl.class, DeviceIdProvider.class, LastHundredYardsRepository.class, NavigationEventManager.class, NotesGate.class, RabbitTravelActivityStateListener.class, RobotDeliveryGate.class, StopExecutionDataManager.class, SessionRepository.class, SubstopCompletionStatusHelper.class, SubstopIndexerStoreContext.class, TransportRequests.class, TransporterAttributeStore.class, DriverToVehicleLinkStore.class, DriverToVehicleLinkManager.class, MessageBusQueueService.class}, library = true)
public final class ConnectedDevicesDaggerModule {
    public static final int $stable = 0;
}
