package com.amazon.rabbit.android.app.platform;

import android.os.Vibrator;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.auth.MAPAuthenticator;
import com.amazon.rabbit.android.data.device.DeviceIdProvider;
import com.amazon.rabbit.android.data.stops.StopsDao;
import com.amazon.rabbit.android.data.sync.SntpClient;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.presentation.alert.notification.NotificationTypeManager;
import com.amazon.rabbit.android.shared.resources.StringsProvider;
import com.amazon.rabbit.interfaces.IRouteAssignmentLauncherActivity;
import com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegate;
import com.amazon.rabbit.platform.messagebus.MessageBusQueueService;
import com.amazon.rabbit.quickcommerce.TezGatingManager;
import com.amazon.rabbit.routeassignment.notification.RabbitWorkOfferNotificationDelegate;
import com.amazon.rabbit.unifiedautoassign.presentoffer.PresentOfferLauncher;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReportingDaggerModule.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/ReportingDaggerModule;", "", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {MAPAuthenticator.class, DeviceIdProvider.class, TransporterAttributeStore.class, StopsDao.class, MessageBusQueueService.class, StringsProvider.class, NotificationTypeManager.class, RouteAssignmentMetricsDelegate.class, RabbitWorkOfferNotificationDelegate.class, PresentOfferLauncher.class, TezGatingManager.class, IRouteAssignmentLauncherActivity.class, SntpClient.class, Vibrator.class}, library = true)
public final class ReportingDaggerModule {
    public static final int $stable = 0;
}
