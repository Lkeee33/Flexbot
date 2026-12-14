package com.amazon.rabbit.android.accessinformation.citibox;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.amazon.rabbit.android.RabbitFlavor;
import com.amazon.rabbit.android.flavor.AppFlavor;
import com.citibox.courier.sdk.core.CitiboxSDKCarriers;
import com.citibox.devices.data.datasources.ApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CitiboxSDKCarriersFactory.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxSDKCarriersFactory;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "appFlavor", "Lcom/amazon/rabbit/android/flavor/AppFlavor;", "<init>", "(Landroid/app/Application;Lcom/amazon/rabbit/android/flavor/AppFlavor;)V", "create", "Lcom/citibox/courier/sdk/core/CitiboxSDKCarriers;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CitiboxSDKCarriersFactory {
    public static final int $stable = 8;
    private final AppFlavor appFlavor;
    private final Application application;

    @Inject
    public CitiboxSDKCarriersFactory(Application application, AppFlavor appFlavor) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appFlavor, "appFlavor");
        this.application = application;
        this.appFlavor = appFlavor;
    }

    public final CitiboxSDKCarriers create() {
        return new CitiboxSDKCarriers(this.application, new ApiClient.Configuration(this.appFlavor.getCurrentFlavor() != RabbitFlavor.PROD));
    }
}
