package com.amazon.rabbit.android.presentation.newsfeed;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomescreenActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0000¨\u0006\n"}, d2 = {"handleBlockPlusDeepLinkIntent", "", "intent", "Landroid/content/Intent;", "store", "Lcom/amazon/rabbit/android/presentation/newsfeed/PendingBlockPlusDeepLinkStore;", "shouldEmitReactEvent", "Lkotlin/Function0;", "", "emitReactEvent", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HomescreenActivityKt {
    public static final void handleBlockPlusDeepLinkIntent(Intent intent, PendingBlockPlusDeepLinkStore store, Function0<Boolean> shouldEmitReactEvent, Function0<Unit> emitReactEvent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(shouldEmitReactEvent, "shouldEmitReactEvent");
        Intrinsics.checkNotNullParameter(emitReactEvent, "emitReactEvent");
        if (store.record$app_StandaloneDefaultPermProdRelease(intent) && shouldEmitReactEvent.invoke().booleanValue()) {
            emitReactEvent.invoke();
        }
    }
}
