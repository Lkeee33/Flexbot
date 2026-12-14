package com.amazon.lastmile.mobile.logging;

import kotlin.Metadata;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/logging/LogWriter;", "", "write", "", "severity", "Lcom/amazon/lastmile/mobile/logging/Severity;", "throwable", "", "tag", "", "message", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LogWriter {
    void write(Severity severity, Throwable throwable, String tag, String message);
}
