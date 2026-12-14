package com.amazon.rabbit.android.reporting;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.amazon.switchyard.sdk.core.device.identification.AppInstanceIdentificationProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppInstanceProvider.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/reporting/AppInstanceProviderImpl;", "Lcom/amazon/rabbit/android/reporting/AppInstanceProvider;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "appInstanceId", "", "getAppInstanceId", "()Ljava/lang/String;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppInstanceProviderImpl implements AppInstanceProvider {
    public static final int $stable = 0;
    private final String appInstanceId;

    public AppInstanceProviderImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        String appInstanceId = AppInstanceIdentificationProvider.getAppInstanceId(application);
        this.appInstanceId = appInstanceId == null ? "NO_INSTANCE_ID" : appInstanceId;
    }

    @Override // com.amazon.rabbit.android.reporting.AppInstanceProvider
    public String getAppInstanceId() {
        return this.appInstanceId;
    }
}
