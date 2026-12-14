package com.amazon.rabbit.android.shared.callsupport;

import android.content.Context;
import com.amazon.rabbit.android.shared.SDSIngressPoint;
import kotlin.Metadata;

/* JADX INFO: compiled from: SDSWebViewSupportHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/SDSWebViewSupportHandler;", "", "launchSdsWebViewSupport", "", "context", "Landroid/content/Context;", "sdsIngressPoint", "Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "actionSource", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportActionSource;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SDSWebViewSupportHandler {
    boolean launchSdsWebViewSupport(Context context, SDSIngressPoint sdsIngressPoint, CallSupportActionSource actionSource);
}
