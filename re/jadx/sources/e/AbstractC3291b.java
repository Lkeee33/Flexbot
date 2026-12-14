package e;

import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;

/* JADX INFO: renamed from: e.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class AbstractC3291b {
    public static int a(Logger logger, Severity severity) {
        return logger.config.getMinSeverity().compareTo(severity);
    }
}
