package l;

import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import co.touchlab.kermit.DefaultsJVMKt;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.amazon.geostudio.sdk.transport.WebSocketTransportKt;

/* JADX INFO: loaded from: classes20.dex */
public abstract class e {
    public static final d a(long j2) {
        if ((2000 <= j2 && j2 < 2100) || (3000 <= j2 && j2 < 3020)) {
            return d.f8943a;
        }
        if ((2100 <= j2 && j2 < 2201) || (3020 <= j2 && j2 < 3100)) {
            return d.f8944b;
        }
        if ((2201 <= j2 && j2 < 2301) || (3100 <= j2 && j2 < WebSocketTransportKt.HEAL_BACKOFF_MAX_MS)) {
            return d.f8946d;
        }
        Logger.Companion companion = Logger.Companion;
        companion.getClass();
        String defaultTag = DefaultsJVMKt.getDefaultTag();
        Severity severity = Severity.Error;
        if (companion.config.getMinSeverity().compareTo(severity) <= 0) {
            companion.processLog(severity, defaultTag, AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Lock SW version not recognized: "), null);
        }
        return d.f8947e;
    }
}
