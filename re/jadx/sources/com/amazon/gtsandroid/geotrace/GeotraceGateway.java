package com.amazon.gtsandroid.geotrace;

import com.amazon.gtsandroid.model.GeotraceHistoryRecord;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes24.dex */
public interface GeotraceGateway {
    Set<String> uploadGeoTraceHistoryRecords(Collection<GeotraceHistoryRecord> collection) throws NetworkFailureException, GatewayException;
}
