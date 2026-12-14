package com.amazon.rabbit.android.app.platform;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes27.dex */
public final class ReportingDaggerModule$$ModuleAdapter extends ModuleAdapter<ReportingDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.auth.MAPAuthenticator", "members/com.amazon.rabbit.android.data.device.DeviceIdProvider", "members/com.amazon.rabbit.android.data.transporter.TransporterAttributeStore", "com.amazon.rabbit.android.data.stops.StopsDao", "com.amazon.rabbit.platform.messagebus.MessageBusQueueService", "members/com.amazon.rabbit.android.shared.resources.StringsProvider", "com.amazon.rabbit.android.presentation.alert.notification.NotificationTypeManager", "com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegate", "com.amazon.rabbit.routeassignment.notification.RabbitWorkOfferNotificationDelegate", "com.amazon.rabbit.unifiedautoassign.presentoffer.PresentOfferLauncher", "com.amazon.rabbit.quickcommerce.TezGatingManager", "com.amazon.rabbit.interfaces.IRouteAssignmentLauncherActivity", "members/com.amazon.rabbit.android.data.sync.SntpClient", "members/android.os.Vibrator"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public ReportingDaggerModule$$ModuleAdapter() {
        super(ReportingDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public ReportingDaggerModule newModule() {
        return new ReportingDaggerModule();
    }
}
