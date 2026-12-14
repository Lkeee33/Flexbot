package app.cash.sqldelight.driver.android;

import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSqliteDriver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AndroidSqliteDriver$statements$1 extends LruCache<Integer, AndroidStatement> {
    @Override // android.util.LruCache
    public final void entryRemoved(boolean z2, Integer num, AndroidStatement androidStatement, AndroidStatement androidStatement2) {
        num.intValue();
        AndroidStatement oldValue = androidStatement;
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        if (z2) {
            oldValue.close();
        }
    }
}
