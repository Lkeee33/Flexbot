package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FunctionJvmDescriptorLoaded {
    public final ArrayList parameters;
    public final Class<?> returnType;

    public FunctionJvmDescriptorLoaded(Class cls, ArrayList parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
        this.returnType = cls;
    }
}
