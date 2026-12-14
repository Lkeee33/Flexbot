package aws.smithy.kotlin.runtime.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DslFactory.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface DslFactory<Builder, Built> {
    Built invoke(Function1<? super Builder, Unit> function1);
}
