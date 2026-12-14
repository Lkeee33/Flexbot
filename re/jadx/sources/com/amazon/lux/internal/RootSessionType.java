package com.amazon.lux.internal;

import com.amazon.lux.api.model.LuxSessionType;
import kotlin.Metadata;

/* JADX INFO: compiled from: RootSessionType.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lux/internal/RootSessionType;", "Lcom/amazon/lux/api/model/LuxSessionType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RootSessionType implements LuxSessionType {
    public static final RootSessionType INSTANCE = new RootSessionType();
    private static final String value = "root";

    private RootSessionType() {
    }

    @Override // com.amazon.lux.api.model.LuxSessionType
    public String getValue() {
        return value;
    }
}
