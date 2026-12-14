package com.withpersona.sdk2.inquiry.shared.coroutines;

import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CoroutinesModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/coroutines/CoroutinesModule;", "", "<init>", "()V", "provideIoDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "provideDefaultDispatcher", "provideMainDispatcher", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScopeFactory", "Lcom/withpersona/sdk2/inquiry/shared/coroutines/CoroutineScopeFactory;", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module
public final class CoroutinesModule {
    @Provides
    public final CoroutineScope coroutineScope(CoroutineScopeFactory coroutineScopeFactory) {
        Intrinsics.checkNotNullParameter(coroutineScopeFactory, "coroutineScopeFactory");
        return DataStoreDelegateKt$$ExternalSyntheticOutline0.m(null, 1, null, coroutineScopeFactory.defaultDispatcher);
    }

    @Provides
    public final CoroutineDispatcher provideDefaultDispatcher() {
        return Dispatchers.getDefault();
    }

    @Provides
    public final CoroutineDispatcher provideIoDispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    public final CoroutineDispatcher provideMainDispatcher() {
        return Dispatchers.getMain();
    }
}
