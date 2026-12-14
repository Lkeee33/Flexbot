package com.amazon.lastmile.mobile.cache;

import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.io.Sink;

/* JADX INFO: compiled from: AssetFetcher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/AssetFetcher;", "", "fetch", "", "id", "", "sink", "Lkotlinx/io/Sink;", "(Ljava/lang/String;Lkotlinx/io/Sink;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupId", "metadata", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/io/Sink;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AssetFetcher {

    /* JADX INFO: compiled from: AssetFetcher.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object fetch(AssetFetcher assetFetcher, String str, String str2, String str3, Sink sink, Continuation<? super Unit> continuation) throws Throwable {
            return AssetFetcher.super.fetch(str, str2, str3, sink, continuation);
        }

        @Deprecated
        public static Object fetch(AssetFetcher assetFetcher, String str, Sink sink, Continuation<? super Unit> continuation) throws Throwable {
            return AssetFetcher.super.fetch(str, sink, continuation);
        }
    }

    static /* synthetic */ Object fetch$suspendImpl(AssetFetcher assetFetcher, String str, String str2, String str3, Sink sink, Continuation<? super Unit> continuation) throws Throwable {
        Object objFetch = assetFetcher.fetch(str, sink, continuation);
        return objFetch == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetch : Unit.INSTANCE;
    }

    static /* synthetic */ Object fetch$suspendImpl(AssetFetcher assetFetcher, String str, Sink sink, Continuation<? super Unit> continuation) throws Throwable {
        throw new NotImplementedError(0);
    }

    default Object fetch(String str, String str2, String str3, Sink sink, Continuation<? super Unit> continuation) throws Throwable {
        return fetch$suspendImpl(this, str, str2, str3, sink, continuation);
    }

    default Object fetch(String str, Sink sink, Continuation<? super Unit> continuation) throws Throwable {
        return fetch$suspendImpl(this, str, sink, continuation);
    }
}
