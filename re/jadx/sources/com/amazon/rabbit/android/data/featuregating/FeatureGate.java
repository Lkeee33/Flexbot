package com.amazon.rabbit.android.data.featuregating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureGateTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/featuregating/FeatureGate;", "", "isEnabled", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureGate {

    /* JADX INFO: compiled from: FeatureGateTypes.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isEnabled(FeatureGate featureGate, RemoteConfigFacade remoteConfigFacade, WeblabManager weblabManager) {
            Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
            Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
            return FeatureGate.super.isEnabled(remoteConfigFacade, weblabManager);
        }
    }

    default boolean isEnabled(RemoteConfigFacade remoteConfigFacade, WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        return false;
    }
}
