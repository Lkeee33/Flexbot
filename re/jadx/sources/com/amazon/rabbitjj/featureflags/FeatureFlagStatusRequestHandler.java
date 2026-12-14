package com.amazon.rabbitjj.featureflags;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: FeatureFlagStatusRequestHandler.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/featureflags/FeatureFlagStatusRequestHandler;", "Lsoftware/amazon/app/platform/scope/Scoped;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureFlagStatusRequestHandler extends Scoped {

    /* JADX INFO: compiled from: FeatureFlagStatusRequestHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onEnterScope(FeatureFlagStatusRequestHandler featureFlagStatusRequestHandler, Scope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            FeatureFlagStatusRequestHandler.super.onEnterScope(scope);
        }

        @Deprecated
        public static void onExitScope(FeatureFlagStatusRequestHandler featureFlagStatusRequestHandler) {
            FeatureFlagStatusRequestHandler.super.onExitScope();
        }
    }

    @Override // software.amazon.app.platform.scope.Scoped
    /* bridge */ /* synthetic */ default void onEnterScope(Scope scope) {
        super.onEnterScope(scope);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    /* bridge */ /* synthetic */ default void onExitScope() {
    }
}
