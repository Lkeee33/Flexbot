package com.amazon.rabbit.platform.location.integrity.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.di.ComponentServiceKt;

/* JADX INFO: compiled from: ComponentService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
public final class LocationIntegrityDialogFragmentKt$loggedInScopeComponent$lambda$0$$inlined$kotlinInjectComponent$1 implements Function1<Scope, Object> {
    public static final LocationIntegrityDialogFragmentKt$loggedInScopeComponent$lambda$0$$inlined$kotlinInjectComponent$1 INSTANCE = new LocationIntegrityDialogFragmentKt$loggedInScopeComponent$lambda$0$$inlined$kotlinInjectComponent$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Scope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getService(ComponentServiceKt.DI_COMPONENT_KEY);
    }
}
