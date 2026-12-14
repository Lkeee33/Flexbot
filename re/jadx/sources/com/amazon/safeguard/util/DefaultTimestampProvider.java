package com.amazon.safeguard.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlinx.datetime.Clock;
import kotlinx.datetime.TimeZone;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/safeguard/util/DefaultTimestampProvider;", "Lcom/amazon/safeguard/util/TimestampProvider;", "<init>", "()V", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "currentTimeZoneCode", "", "util-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultTimestampProvider implements TimestampProvider {
    public static final int $stable = 0;

    @Override // com.amazon.safeguard.util.TimestampProvider
    public String currentTimeZoneCode() {
        TimeZone.INSTANCE.getClass();
        return TimeZone.Companion.currentSystemDefault().getId();
    }

    @Override // com.amazon.safeguard.util.TimestampProvider
    public long timestamp() {
        return Clock.System.INSTANCE.now().toEpochMilliseconds();
    }
}
