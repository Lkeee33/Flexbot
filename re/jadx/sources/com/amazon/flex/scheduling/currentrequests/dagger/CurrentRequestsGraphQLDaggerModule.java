package com.amazon.flex.scheduling.currentrequests.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.currentrequests.data.mapper.RequestHistoryQueryMapper;
import com.amazon.flex.scheduling.currentrequests.data.mapper.RequestHistoryQueryMapperImpl;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: compiled from: CurrentRequestsGraphQLDaggerModule.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/currentrequests/dagger/CurrentRequestsGraphQLDaggerModule;", "", "<init>", "()V", "provideRequestHistoryQueryMapper", "Lcom/amazon/flex/scheduling/currentrequests/data/mapper/RequestHistoryQueryMapper;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class CurrentRequestsGraphQLDaggerModule {
    public static final int $stable = 0;

    @Provides
    public final RequestHistoryQueryMapper provideRequestHistoryQueryMapper() {
        return new RequestHistoryQueryMapperImpl();
    }
}
