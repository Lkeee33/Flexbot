package com.amazon.rabbit.nebulasdk.dao;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: NebulaLoggedInScopeCallback.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/NebulaLoggedInScopeCallback;", "Lsoftware/amazon/app/platform/scope/Scoped;", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NebulaLoggedInScopeCallback extends Scoped {

    /* JADX INFO: compiled from: NebulaLoggedInScopeCallback.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onEnterScope(NebulaLoggedInScopeCallback nebulaLoggedInScopeCallback, Scope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            NebulaLoggedInScopeCallback.super.onEnterScope(scope);
        }

        @Deprecated
        public static void onExitScope(NebulaLoggedInScopeCallback nebulaLoggedInScopeCallback) {
            NebulaLoggedInScopeCallback.super.onExitScope();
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
