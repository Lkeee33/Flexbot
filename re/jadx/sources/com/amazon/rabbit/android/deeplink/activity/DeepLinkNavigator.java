package com.amazon.rabbit.android.deeplink.activity;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeepLinkNavigator.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/activity/DeepLinkNavigator;", "", "getLaunchActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "getHomescreenActivityClass", "getContainerLayoutId", "", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeepLinkNavigator {
    int getContainerLayoutId();

    Class<? extends Activity> getHomescreenActivityClass();

    Class<? extends Activity> getLaunchActivityClass();
}
