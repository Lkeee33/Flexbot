package com.amazon.bivis.middleware.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MiddlewareWeblabProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/bivis/middleware/utils/AlwaysCWeblabProvider;", "Lcom/amazon/bivis/middleware/utils/MiddlewareWeblabProvider;", "<init>", "()V", "getValue", "", "weblabName", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AlwaysCWeblabProvider implements MiddlewareWeblabProvider {
    @Override // com.amazon.bivis.middleware.utils.MiddlewareWeblabProvider
    public String getValue(String weblabName) {
        Intrinsics.checkNotNullParameter(weblabName, "weblabName");
        return WeblabTreatment.C.getValue();
    }
}
