package com.amazon.rabbit.android.presentation.support;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: DslpFallbackModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/DslpFallbackModule;", "", "<init>", "()V", "providesDslpFallbackWeblabs", "", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class DslpFallbackModule {
    public static final int $stable = 0;

    @Provides(type = Provides.Type.SET_VALUES)
    @ElementsIntoSet
    public final Set<WeblabId> providesDslpFallbackWeblabs() {
        return CollectionsKt___CollectionsKt.toSet(DslpWeblabs.getEntries());
    }
}
