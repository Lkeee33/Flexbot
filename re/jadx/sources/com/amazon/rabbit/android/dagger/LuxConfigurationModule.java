package com.amazon.rabbit.android.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.lux.FSMinervaSchemaConfig;
import com.amazon.flex.scheduling.lux.FlexSchedulingBackendIdentifiers;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: LuxConfigurationModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dagger/LuxConfigurationModule;", "", "<init>", "()V", "providesFSLuxIdentifiers", "Lcom/amazon/flex/scheduling/lux/FlexSchedulingBackendIdentifiers;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class LuxConfigurationModule {
    public static final int $stable = 0;

    @Provides
    @Singleton
    public final FlexSchedulingBackendIdentifiers providesFSLuxIdentifiers() {
        return new FlexSchedulingBackendIdentifiers(new FSMinervaSchemaConfig("abcdprod", "abcd/39/abcdefab"), "arn:aws:remote-config:us-west-2:060695843982:appConfig:awe04y1o");
    }
}
