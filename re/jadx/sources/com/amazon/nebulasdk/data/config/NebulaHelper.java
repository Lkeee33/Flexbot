package com.amazon.nebulasdk.data.config;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/nebulasdk/data/config/NebulaHelper;", "", "<init>", "()V", "getAssetDirectory", "", "flavor", "Lcom/amazon/nebulasdk/data/config/NebulaFlavor;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NebulaHelper {
    public static final NebulaHelper INSTANCE = new NebulaHelper();

    private NebulaHelper() {
    }

    public final String getAssetDirectory(NebulaFlavor flavor) {
        Intrinsics.checkNotNullParameter(flavor, "flavor");
        String lowerCase = flavor.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
