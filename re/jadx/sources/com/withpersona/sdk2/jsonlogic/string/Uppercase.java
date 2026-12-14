package com.withpersona.sdk2.jsonlogic.string;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Uppercase.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/string/Uppercase;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "Lcom/withpersona/sdk2/jsonlogic/string/StringUnwrapStrategy;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Uppercase implements StandardLogicOperation, StringUnwrapStrategy {
    public static final Uppercase INSTANCE = new Uppercase();

    private Uppercase() {
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        String strUnwrapValueAsString = super.unwrapValueAsString(obj);
        if (strUnwrapValueAsString == null) {
            return null;
        }
        String upperCase = strUnwrapValueAsString.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
