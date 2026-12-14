package kotlin.reflect.jvm.internal;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectKFunction.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DescriptorPatchingResult {
    public final Set<Integer> boxedIndices;
    public final String newDescriptor;

    public DescriptorPatchingResult(String newDescriptor, Set<Integer> boxedIndices) {
        Intrinsics.checkNotNullParameter(newDescriptor, "newDescriptor");
        Intrinsics.checkNotNullParameter(boxedIndices, "boxedIndices");
        this.newDescriptor = newDescriptor;
        this.boxedIndices = boxedIndices;
    }
}
