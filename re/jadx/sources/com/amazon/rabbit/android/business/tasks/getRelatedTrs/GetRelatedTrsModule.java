package com.amazon.rabbit.android.business.tasks.getRelatedTrs;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.control.RabbitFeatureLocalStore;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetRelatedTrsModule.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0001¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/GetRelatedTrsModule;", "", "<init>", "()V", "provideTRandItemsProvider", "Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/TrAndItemsProvider;", "rabbitFeatureLocalStore", "Lcom/amazon/rabbit/android/data/control/RabbitFeatureLocalStore;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "ptrsTrAndItemsProviderProvider", "Ljavax/inject/Provider;", "Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/PtrsTrAndItemsProvider;", "fipsTrAndItemsProviderProvider", "Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/FipsTrAndItemsProvider;", "provideTRandItemsProvider$app_StandaloneDefaultPermProdRelease", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class GetRelatedTrsModule {
    public static final int $stable = 0;

    @Provides
    @Singleton
    public final TrAndItemsProvider provideTRandItemsProvider$app_StandaloneDefaultPermProdRelease(RabbitFeatureLocalStore rabbitFeatureLocalStore, WeblabManager weblabManager, Provider<PtrsTrAndItemsProvider> ptrsTrAndItemsProviderProvider, Provider<FipsTrAndItemsProvider> fipsTrAndItemsProviderProvider) {
        Intrinsics.checkNotNullParameter(rabbitFeatureLocalStore, "rabbitFeatureLocalStore");
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(ptrsTrAndItemsProviderProvider, "ptrsTrAndItemsProviderProvider");
        Intrinsics.checkNotNullParameter(fipsTrAndItemsProviderProvider, "fipsTrAndItemsProviderProvider");
        return new WeblabGatedTrAndItemsProvider(weblabManager, rabbitFeatureLocalStore, ptrsTrAndItemsProviderProvider, fipsTrAndItemsProviderProvider);
    }
}
