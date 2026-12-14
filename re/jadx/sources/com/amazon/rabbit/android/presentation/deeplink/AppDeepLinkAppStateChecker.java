package com.amazon.rabbit.android.presentation.deeplink;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.RabbitApplication;
import com.amazon.rabbit.android.deeplink.activity.DeepLinkAppStateChecker;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppDeepLinkAppStateChecker.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/deeplink/AppDeepLinkAppStateChecker;", "Lcom/amazon/rabbit/android/deeplink/activity/DeepLinkAppStateChecker;", "<init>", "()V", "isAppAlreadyRunning", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppDeepLinkAppStateChecker implements DeepLinkAppStateChecker {
    public static final int $stable = 0;

    @Inject
    public AppDeepLinkAppStateChecker() {
    }

    @Override // com.amazon.rabbit.android.deeplink.activity.DeepLinkAppStateChecker
    public boolean isAppAlreadyRunning() {
        return RabbitApplication.isLaunchedCorrectly();
    }
}
