package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FunctionJvmDescriptor {
    public final ArrayList parameters;
    public final String returnType;

    public FunctionJvmDescriptor(ArrayList parameters, String returnType) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        this.parameters = parameters;
        this.returnType = returnType;
    }
}
