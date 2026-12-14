package com.amazon.rabbit.android.accessinformation.api.accessdialog;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.integration.presentation.core.InitializeMposInterstitialActivity;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessInformationIntentProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JN\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J>\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AccessInformationIntentProvider;", "", "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "substopKeys", "", "", "primaryStopKey", "accessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/DropPointAccessConfig;", "amazonAccessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", InitializeMposInterstitialActivity.NEXT_INTENT, "nextIntentRequestCode", "", "isAwarenessFlow", "", "wrapWithAccessInformation", "intent", "requestCode", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessInformationIntentProvider {
    Intent getIntent(Context context, List<String> substopKeys, String primaryStopKey, DropPointAccessConfig accessConfig, AmazonAccessConfig amazonAccessConfig, Intent nextIntent, int nextIntentRequestCode, boolean isAwarenessFlow);

    Intent wrapWithAccessInformation(Context context, Intent intent, List<String> substopKeys, String primaryStopKey, int requestCode, AmazonAccessIngressPoint.OneClickAccessAwareness ingressPoint);
}
