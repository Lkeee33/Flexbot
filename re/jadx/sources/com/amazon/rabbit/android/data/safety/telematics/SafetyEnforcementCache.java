package com.amazon.rabbit.android.data.safety.telematics;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: SafetyEnforcementCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH&J\b\u0010\r\u001a\u00020\u0005H&J\b\u0010\u000e\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH&J\b\u0010\u0010\u001a\u00020\u0005H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/safety/telematics/SafetyEnforcementCache;", "", "getDSPEnabled", "", "setDSPEnabled", "", "dspEnabled", "getDSPEnabledTimeCached", "", "removeDSPEnabled", "getSpeedFTUXLastSeenTimestamp", "setSpeedFTUXLastSeenTimestamp", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "removeSpeedFTUXLastSeenTimestamp", "getSummaryFTUXLastSeenTimestamp", "setSummaryFTUXLastSeenTimestamp", "removeSummaryFTUXLastSeenTimestamp", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafetyEnforcementCache {
    boolean getDSPEnabled();

    long getDSPEnabledTimeCached();

    long getSpeedFTUXLastSeenTimestamp();

    long getSummaryFTUXLastSeenTimestamp();

    void removeDSPEnabled();

    void removeSpeedFTUXLastSeenTimestamp();

    void removeSummaryFTUXLastSeenTimestamp();

    void setDSPEnabled(boolean dspEnabled);

    void setSpeedFTUXLastSeenTimestamp(long timestamp);

    void setSummaryFTUXLastSeenTimestamp(long timestamp);
}
