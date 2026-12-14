package com.amazon.rabbit.android.deeplink.activity;

import android.net.Uri;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeepLinkBrowsableManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/activity/DeepLinkBrowsableManager;", "", "register", "", "activityClass", "Ljava/lang/Class;", "uri", "Landroid/net/Uri;", "unregister", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeepLinkBrowsableManager {
    void register(Class<?> activityClass, Uri uri);

    void unregister();
}
