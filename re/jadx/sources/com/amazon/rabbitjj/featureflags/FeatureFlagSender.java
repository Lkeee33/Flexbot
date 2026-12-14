package com.amazon.rabbitjj.featureflags;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: FeatureFlagSender.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/featureflags/FeatureFlagSender;", "Lsoftware/amazon/app/platform/scope/Scoped;", "resolveAndSendIfStale", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureFlagSender extends Scoped {

    /* JADX INFO: compiled from: FeatureFlagSender.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onEnterScope(FeatureFlagSender featureFlagSender, Scope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            FeatureFlagSender.super.onEnterScope(scope);
        }

        @Deprecated
        public static void onExitScope(FeatureFlagSender featureFlagSender) {
            FeatureFlagSender.super.onExitScope();
        }
    }

    @Override // software.amazon.app.platform.scope.Scoped
    /* bridge */ /* synthetic */ default void onEnterScope(Scope scope) {
        super.onEnterScope(scope);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    /* bridge */ /* synthetic */ default void onExitScope() {
    }

    Object resolveAndSendIfStale(Continuation<? super Unit> continuation);
}
