package com.amazon.majixplatform.util;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DefaultDispatcherProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/util/DispatcherProvider;", "", "main", "Lkotlinx/coroutines/CoroutineDispatcher;", "default", "io", "unconfined", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DispatcherProvider {

    /* JADX INFO: compiled from: DefaultDispatcherProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: default, reason: not valid java name */
        public static CoroutineDispatcher m13965default(DispatcherProvider dispatcherProvider) {
            return DispatcherProvider.super.mo13964default();
        }

        @Deprecated
        public static CoroutineDispatcher io(DispatcherProvider dispatcherProvider) {
            return DispatcherProvider.super.io();
        }

        @Deprecated
        public static CoroutineDispatcher main(DispatcherProvider dispatcherProvider) {
            return DispatcherProvider.super.main();
        }

        @Deprecated
        public static CoroutineDispatcher unconfined(DispatcherProvider dispatcherProvider) {
            return DispatcherProvider.super.unconfined();
        }
    }

    /* JADX INFO: renamed from: default */
    default CoroutineDispatcher mo13964default() {
        return Dispatchers.getDefault();
    }

    default CoroutineDispatcher io() {
        return Dispatchers.getIO();
    }

    default CoroutineDispatcher main() {
        return Dispatchers.getMain();
    }

    default CoroutineDispatcher unconfined() {
        return Dispatchers.getUnconfined();
    }
}
