package j;

import app.cash.sqldelight.db.AfterVersion;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* JADX INFO: loaded from: classes20.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ((AfterVersion) obj).getClass();
        ((AfterVersion) obj2).getClass();
        return ComparisonsKt__ComparisonsKt.compareValues(0L, 0L);
    }
}
