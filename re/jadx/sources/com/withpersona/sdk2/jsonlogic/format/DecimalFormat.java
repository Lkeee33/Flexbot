package com.withpersona.sdk2.jsonlogic.format;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecimalFormat.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/format/DecimalFormat;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "Lcom/withpersona/sdk2/jsonlogic/format/DecimalFormatter;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DecimalFormat implements StandardLogicOperation, DecimalFormatter {
    public static final DecimalFormat INSTANCE = new DecimalFormat();

    private DecimalFormat() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String evaluateLogic$lambda$0(String formatSequence, double d2) {
        Intrinsics.checkNotNullParameter(formatSequence, "formatSequence");
        String str = String.format(formatSequence, Double.valueOf(d2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        return super.formatDecimal(obj, new DecimalFormat$$ExternalSyntheticLambda0(0));
    }
}
