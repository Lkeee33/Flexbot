package com.amazon.rabbit.android.shared.deeplinking;

import android.content.Intent;
import android.net.Uri;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkingManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\b\u001a\u00020\tH&J4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\n\u001a\u00020\u000eH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/deeplinking/LinkingManager;", "", "setLaunchUrlAndNotify", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "Landroid/net/Uri;", "register", "", "deeplinkParams", "Lcom/amazon/rabbit/android/shared/deeplinking/DeeplinkParams;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/shared/deeplinking/DeeplinkCallback;", "deeplinkPublisher", "Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "Lcom/amazon/rabbit/android/shared/deeplinking/Deeplink;", "constructIntentWithCallbackUrl", "Landroid/content/Intent;", "scheme", "", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST, "args", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LinkingManager {
    Intent constructIntentWithCallbackUrl(String scheme, String host, Map<String, String> args, Deeplink callback);

    BehaviorSubject<Deeplink> deeplinkPublisher(DeeplinkParams deeplinkParams);

    void register(DeeplinkParams deeplinkParams, DeeplinkCallback callback);

    boolean setLaunchUrlAndNotify(Uri path);
}
