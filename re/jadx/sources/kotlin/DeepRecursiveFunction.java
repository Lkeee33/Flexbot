package kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1;

/* JADX INFO: compiled from: DeepRecursive.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DeepRecursiveFunction<T, R> {
    public final JsonTreeReader$readDeepRecursive$1 block;

    public DeepRecursiveFunction(JsonTreeReader$readDeepRecursive$1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.block = block;
    }
}
