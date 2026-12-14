package aws.smithy.kotlin.runtime.util;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: CoroutineUtils.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CoroutineUtilsKt {
    public static final CoroutineName derivedName(CoroutineContext coroutineContext, String name) {
        String str;
        Intrinsics.checkNotNullParameter(coroutineContext, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        CoroutineName coroutineName = (CoroutineName) coroutineContext.get(CoroutineName.Key);
        return (coroutineName == null || (str = coroutineName.name) == null) ? new CoroutineName(name) : new CoroutineName(MinervaWrapper$$ExternalSyntheticLambda3.m(str, AbstractJsonLexerKt.COLON, name));
    }
}
