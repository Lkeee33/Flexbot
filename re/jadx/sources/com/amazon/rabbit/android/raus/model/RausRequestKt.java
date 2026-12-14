package com.amazon.rabbit.android.raus.model;

import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.raus.Specifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RausRequest.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toRausRequest", "Lcom/amazon/rabbit/android/raus/model/RausRequest;", "Lcom/amazon/rabbit/android/raus/Specifier;", "RabbitAssetsUpdateService-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RausRequestKt {
    public static final RausRequest toRausRequest(Specifier specifier) {
        Intrinsics.checkNotNullParameter(specifier, "<this>");
        return new RausRequest(specifier.getName(), LocusIdCompat$$ExternalSyntheticOutline0.m(specifier.getVersion().getMajor(), ".x"), null, 4, null);
    }
}
