package com.amazon.rabbit.smartpackage.api.qr;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.integration.presentation.core.InitializeMposInterstitialActivity;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartPackageQrIntentProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrIntentProvider;", "", "wrapWithSmartPackageQrWorkflow", "Landroid/content/Intent;", "context", "Landroid/content/Context;", InitializeMposInterstitialActivity.NEXT_INTENT, "nextIntentRequestCode", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "substopKeys", "", "", "RabbitAndroidSmartPackageApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartPackageQrIntentProvider {
    Intent wrapWithSmartPackageQrWorkflow(Context context, Intent nextIntent, int nextIntentRequestCode, Stop stop, List<String> substopKeys);
}
