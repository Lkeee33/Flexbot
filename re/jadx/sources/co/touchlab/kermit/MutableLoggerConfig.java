package co.touchlab.kermit;

import java.util.List;

/* JADX INFO: compiled from: MutableLoggerConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MutableLoggerConfig {
    List getLogWriterList();

    Severity getMinSeverity();

    void setLogWriterList(List<? extends LogWriter> list);
}
