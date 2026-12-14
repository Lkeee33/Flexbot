package kotlin.reflect.jvm.internal;

import java.lang.reflect.Executable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectKParameter.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class JavaParameter {
    public final Executable callable;
    public final int index;

    public JavaParameter(Executable callable, int i2) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        this.callable = callable;
        this.index = i2;
    }
}
