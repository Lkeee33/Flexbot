package com.amazon.rabbit.android.deeplink.impl;

import android.net.Uri;
import com.amazon.rabbit.android.deeplink.activity.DeepLinkBrowsableManager;
import com.amazon.rabbit.android.shared.browsable.BrowsableDestination;
import com.amazon.rabbit.android.shared.browsable.BrowsableManager;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkBrowsableManagerImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/impl/DeepLinkBrowsableManagerImpl;", "Lcom/amazon/rabbit/android/deeplink/activity/DeepLinkBrowsableManager;", "browsableManager", "Lcom/amazon/rabbit/android/shared/browsable/BrowsableManager;", "<init>", "(Lcom/amazon/rabbit/android/shared/browsable/BrowsableManager;)V", "register", "", "activityClass", "Ljava/lang/Class;", "uri", "Landroid/net/Uri;", "unregister", "RabbitDeepLinking-Android-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeepLinkBrowsableManagerImpl implements DeepLinkBrowsableManager {
    private final BrowsableManager browsableManager;

    @Inject
    public DeepLinkBrowsableManagerImpl(@Named("DeepLinkingBrowsableManager") BrowsableManager browsableManager) {
        Intrinsics.checkNotNullParameter(browsableManager, "browsableManager");
        this.browsableManager = browsableManager;
    }

    @Override // com.amazon.rabbit.android.deeplink.activity.DeepLinkBrowsableManager
    public void register(Class<?> activityClass, Uri uri) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.browsableManager.register(new BrowsableDestination(activityClass, uri));
    }

    @Override // com.amazon.rabbit.android.deeplink.activity.DeepLinkBrowsableManager
    public void unregister() {
        this.browsableManager.unregister();
    }
}
