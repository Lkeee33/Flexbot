package com.amazon.safeguard.enforcementprovider.api;

import kotlin.Metadata;

/* JADX INFO: compiled from: EnforcementFetcherMetricProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcementprovider/api/EnforcementFetcherMetricProvider;", "", "success", "", "waitDuration", "", "fail", "errorReason", "", "enforcement-provider-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnforcementFetcherMetricProvider {
    void fail(long waitDuration, String errorReason);

    void success(long waitDuration);
}
