package com.microblink.core;

import com.microblink.core.resources.ResourceCheckResult;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/microblink/core/ErrorDescriber;", "", "<init>", "()V", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ErrorDescriber {
    public static final ErrorDescriber INSTANCE = new ErrorDescriber();

    private ErrorDescriber() {
    }

    public static String describeCorruptedAssets$blinkid_core_distribute(List corruptedAssets) {
        Intrinsics.checkNotNullParameter(corruptedAssets, "corruptedAssets");
        StringBuilder sb = new StringBuilder();
        Iterator it = corruptedAssets.iterator();
        while (it.hasNext()) {
            ResourceCheckResult resourceCheckResult = (ResourceCheckResult) it.next();
            sb.append(resourceCheckResult.fileName);
            sb.append(" expected hash is '");
            sb.append(resourceCheckResult.expectedHash);
            sb.append("', but actual is '");
            sb.append(resourceCheckResult.actualHash);
            sb.append("'\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
