package com.amazon.rabbit.android.presentation.support;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.SDSIngressPoint;
import com.amazon.rabbit.android.shared.callsupport.CallSupportActionSource;
import com.amazon.rabbit.android.shared.callsupport.SDSWebViewSupportHandler;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SDSWebViewSupportHandlerImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/SDSWebViewSupportHandlerImpl;", "Lcom/amazon/rabbit/android/shared/callsupport/SDSWebViewSupportHandler;", "sdsWebViewLauncher", "Lcom/amazon/rabbit/android/presentation/support/SDSWebViewLauncher;", "<init>", "(Lcom/amazon/rabbit/android/presentation/support/SDSWebViewLauncher;)V", "launchSdsWebViewSupport", "", "context", "Landroid/content/Context;", "sdsIngressPoint", "Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "actionSource", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportActionSource;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SDSWebViewSupportHandlerImpl implements SDSWebViewSupportHandler {
    public static final int $stable = 8;
    private final SDSWebViewLauncher sdsWebViewLauncher;

    @Inject
    public SDSWebViewSupportHandlerImpl(SDSWebViewLauncher sdsWebViewLauncher) {
        Intrinsics.checkNotNullParameter(sdsWebViewLauncher, "sdsWebViewLauncher");
        this.sdsWebViewLauncher = sdsWebViewLauncher;
    }

    @Override // com.amazon.rabbit.android.shared.callsupport.SDSWebViewSupportHandler
    public boolean launchSdsWebViewSupport(Context context, SDSIngressPoint sdsIngressPoint, CallSupportActionSource actionSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdsIngressPoint, "sdsIngressPoint");
        Intrinsics.checkNotNullParameter(actionSource, "actionSource");
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue("SDSWebViewSupportHandlerImpl", "getSimpleName(...)");
        platformLogger.i("SDSWebViewSupportHandlerImpl", "SDS WebView enabled, attempting to launch SDS webview for ingress: " + sdsIngressPoint, null);
        return SDSWebViewLauncher.attemptToLaunchSDSWebView$default(this.sdsWebViewLauncher, context, sdsIngressPoint, actionSource, true, null, null, 48, null);
    }
}
