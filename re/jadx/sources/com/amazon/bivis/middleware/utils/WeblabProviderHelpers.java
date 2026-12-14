package com.amazon.bivis.middleware.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MiddlewareWeblabProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0011\u0010\t\u001a\u00020\u0005*\u00020\bH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/bivis/middleware/utils/WeblabProviderHelpers;", "", "<init>", "()V", "getTreatment", "Lcom/amazon/bivis/middleware/utils/WeblabTreatment;", "Lcom/amazon/bivis/middleware/utils/MiddlewareWeblabProvider;", "weblabName", "", "toMiddlewareWeblabTreatment", "toMiddlewareWeblabTreatment$BivisAndroidMiddleware_release", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WeblabProviderHelpers {
    public static final WeblabProviderHelpers INSTANCE = new WeblabProviderHelpers();

    private WeblabProviderHelpers() {
    }

    public final WeblabTreatment getTreatment(MiddlewareWeblabProvider middlewareWeblabProvider, String weblabName) {
        Intrinsics.checkNotNullParameter(middlewareWeblabProvider, "<this>");
        Intrinsics.checkNotNullParameter(weblabName, "weblabName");
        return toMiddlewareWeblabTreatment$BivisAndroidMiddleware_release(middlewareWeblabProvider.getValue(weblabName));
    }

    public final WeblabTreatment toMiddlewareWeblabTreatment$BivisAndroidMiddleware_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        WeblabTreatment weblabTreatment = WeblabTreatment.C;
        if (Intrinsics.areEqual(str, weblabTreatment.getValue())) {
            return weblabTreatment;
        }
        WeblabTreatment weblabTreatment2 = WeblabTreatment.T1;
        if (Intrinsics.areEqual(str, weblabTreatment2.getValue())) {
            return weblabTreatment2;
        }
        WeblabTreatment weblabTreatment3 = WeblabTreatment.T2;
        if (Intrinsics.areEqual(str, weblabTreatment3.getValue())) {
            return weblabTreatment3;
        }
        WeblabTreatment weblabTreatment4 = WeblabTreatment.T3;
        if (Intrinsics.areEqual(str, weblabTreatment4.getValue())) {
            return weblabTreatment4;
        }
        WeblabTreatment weblabTreatment5 = WeblabTreatment.T4;
        if (Intrinsics.areEqual(str, weblabTreatment5.getValue())) {
            return weblabTreatment5;
        }
        WeblabTreatment weblabTreatment6 = WeblabTreatment.T5;
        return Intrinsics.areEqual(str, weblabTreatment6.getValue()) ? weblabTreatment6 : WeblabTreatment.UNKNOWN;
    }
}
