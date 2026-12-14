package com.amazon.safeguard.rabbit.ftux.impl;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amazon.safeguard.localstorage.api.SharedPreferenceProvider;
import com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache;
import com.amazon.safeguard.rabbit.ftux.wrapper.TransporterAttributeStoreProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtuxEnforcementCacheImpl.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/safeguard/rabbit/ftux/impl/FtuxEnforcementCacheImpl;", "Lcom/amazon/safeguard/rabbit/ftux/FtuxEnforcementCache;", "transporterAttributeStore", "Lcom/amazon/safeguard/rabbit/ftux/wrapper/TransporterAttributeStoreProvider;", "sharedPreferenceProvider", "Lcom/amazon/safeguard/localstorage/api/SharedPreferenceProvider;", "<init>", "(Lcom/amazon/safeguard/rabbit/ftux/wrapper/TransporterAttributeStoreProvider;Lcom/amazon/safeguard/localstorage/api/SharedPreferenceProvider;)V", "speedFtuxSharedPrefKey", "", "getSpeedFtuxSharedPrefKey", "()Ljava/lang/String;", "summaryFtuxSharedPrefKey", "getSummaryFtuxSharedPrefKey", "getSpeedFtuxLastSeenTimestamp", "", "setSpeedFtuxLastSeenTimestamp", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "removeSpeedFtuxLastSeenTimestamp", "getSummaryFtuxLastSeenTimestamp", "setSummaryFtuxLastSeenTimestamp", "removeSummaryFtuxLastSeenTimestamp", "Companion", "ftux_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FtuxEnforcementCacheImpl implements FtuxEnforcementCache {
    private static final String SPEED_FTUX_LAST_SEEN_TIMESTAMP_PREFIX = "speed_ftux_last_seen_timestamp_";
    private static final String SUMMARY_FTUX_LAST_SEEN_TIMESTAMP_PREFIX = "summary_ftux_last_seen_timestamp_";
    private final SharedPreferenceProvider sharedPreferenceProvider;
    private final TransporterAttributeStoreProvider transporterAttributeStore;
    public static final int $stable = 8;

    public FtuxEnforcementCacheImpl(TransporterAttributeStoreProvider transporterAttributeStore, SharedPreferenceProvider sharedPreferenceProvider) {
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "transporterAttributeStore");
        Intrinsics.checkNotNullParameter(sharedPreferenceProvider, "sharedPreferenceProvider");
        this.transporterAttributeStore = transporterAttributeStore;
        this.sharedPreferenceProvider = sharedPreferenceProvider;
    }

    private final String getSpeedFtuxSharedPrefKey() {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(SPEED_FTUX_LAST_SEEN_TIMESTAMP_PREFIX, this.transporterAttributeStore.getTransporterId());
    }

    private final String getSummaryFtuxSharedPrefKey() {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(SUMMARY_FTUX_LAST_SEEN_TIMESTAMP_PREFIX, this.transporterAttributeStore.getTransporterId());
    }

    @Override // com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache
    public long getSpeedFtuxLastSeenTimestamp() {
        return this.sharedPreferenceProvider.readLong(getSpeedFtuxSharedPrefKey());
    }

    @Override // com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache
    public long getSummaryFtuxLastSeenTimestamp() {
        return this.sharedPreferenceProvider.readLong(getSummaryFtuxSharedPrefKey());
    }

    @Override // com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache
    public void removeSpeedFtuxLastSeenTimestamp() {
        this.sharedPreferenceProvider.removeCachedValue(getSpeedFtuxSharedPrefKey());
    }

    @Override // com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache
    public void removeSummaryFtuxLastSeenTimestamp() {
        this.sharedPreferenceProvider.removeCachedValue(getSummaryFtuxSharedPrefKey());
    }

    @Override // com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache
    public void setSpeedFtuxLastSeenTimestamp(long timestamp) {
        this.sharedPreferenceProvider.writeLong(getSpeedFtuxSharedPrefKey(), timestamp);
    }

    @Override // com.amazon.safeguard.rabbit.ftux.FtuxEnforcementCache
    public void setSummaryFtuxLastSeenTimestamp(long timestamp) {
        this.sharedPreferenceProvider.writeLong(getSummaryFtuxSharedPrefKey(), timestamp);
    }
}
