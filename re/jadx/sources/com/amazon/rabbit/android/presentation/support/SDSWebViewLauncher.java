package com.amazon.rabbit.android.presentation.support;

import android.content.Context;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.shared.SDSIngressPoint;
import com.amazon.rabbit.android.shared.callsupport.CallSupportActionSource;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SDSWebViewLauncher.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/SDSWebViewLauncher;", "", "attemptToLaunchSDSWebView", "", "context", "Landroid/content/Context;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "actionSource", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportActionSource;", "enableDrawer", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "additionalParams", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SDSWebViewLauncher {

    /* JADX INFO: compiled from: SDSWebViewLauncher.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean attemptToLaunchSDSWebView$default(SDSWebViewLauncher sDSWebViewLauncher, Context context, SDSIngressPoint sDSIngressPoint, CallSupportActionSource callSupportActionSource, boolean z2, String str, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attemptToLaunchSDSWebView");
        }
        if ((i2 & 16) != 0) {
            str = null;
        }
        if ((i2 & 32) != 0) {
            map = null;
        }
        return sDSWebViewLauncher.attemptToLaunchSDSWebView(context, sDSIngressPoint, callSupportActionSource, z2, str, map);
    }

    boolean attemptToLaunchSDSWebView(Context context, SDSIngressPoint ingressPoint, CallSupportActionSource actionSource, boolean enableDrawer, String path, Map<String, String> additionalParams);
}
