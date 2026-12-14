package com.amazon.lux.api.model.attributes;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxAttributeEntry.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lux/api/model/attributes/LuxAttributeEntry;", "", "luxAttribute", "Lcom/amazon/lux/api/model/attributes/LuxAttribute;", "luxValue", "", "<init>", "(Lcom/amazon/lux/api/model/attributes/LuxAttribute;Ljava/lang/String;)V", "getLuxAttribute", "()Lcom/amazon/lux/api/model/attributes/LuxAttribute;", "getLuxValue", "()Ljava/lang/String;", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LuxAttributeEntry {
    private final LuxAttribute luxAttribute;
    private final String luxValue;

    public LuxAttributeEntry(LuxAttribute luxAttribute, String luxValue) {
        Intrinsics.checkNotNullParameter(luxAttribute, "luxAttribute");
        Intrinsics.checkNotNullParameter(luxValue, "luxValue");
        this.luxAttribute = luxAttribute;
        this.luxValue = luxValue;
    }

    public final LuxAttribute getLuxAttribute() {
        return this.luxAttribute;
    }

    public final String getLuxValue() {
        return this.luxValue;
    }
}
