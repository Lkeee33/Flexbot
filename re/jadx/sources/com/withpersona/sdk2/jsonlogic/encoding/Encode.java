package com.withpersona.sdk2.jsonlogic.encoding;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import com.withpersona.sdk2.jsonlogic.string.StringUnwrapStrategy;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Encode.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/encoding/Encode;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "Lcom/withpersona/sdk2/jsonlogic/string/StringUnwrapStrategy;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Encode implements StandardLogicOperation, StringUnwrapStrategy {
    public static final Encode INSTANCE = new Encode();

    private Encode() {
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        String strUnwrapValueAsString = super.unwrapValueAsString(obj);
        if (strUnwrapValueAsString != null) {
            return URLEncoder.encode(strUnwrapValueAsString, Charsets.UTF_8.name());
        }
        return null;
    }
}
