package software.amazon.app.platform.scope.di;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.scope.Scope;

/* JADX INFO: compiled from: ComponentService.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class ComponentServiceKt$kotlinInjectComponent$diComponents$1 implements Function1<Scope, Object> {
    public static final ComponentServiceKt$kotlinInjectComponent$diComponents$1 INSTANCE = new ComponentServiceKt$kotlinInjectComponent$diComponents$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Scope scope) {
        Scope it = scope;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getService(ComponentServiceKt.DI_COMPONENT_KEY);
    }
}
