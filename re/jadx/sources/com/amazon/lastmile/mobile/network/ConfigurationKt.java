package com.amazon.lastmile.mobile.network;

import com.amazon.lastmile.mobile.logging.Severity;
import kotlin.Metadata;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LOG_LEVEL", "Lcom/amazon/lastmile/mobile/logging/Severity;", "getLOG_LEVEL", "()Lcom/amazon/lastmile/mobile/logging/Severity;", "impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ConfigurationKt {
    private static final Severity LOG_LEVEL = Severity.Info;

    public static final Severity getLOG_LEVEL() {
        return LOG_LEVEL;
    }
}
