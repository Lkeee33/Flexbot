package com.amazon.rabbit.android.shared.location;

import android.content.Context;
import com.google.android.gms.common.api.ApiException;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeotraceMetricsHelper.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J6\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bH&J.\u0010\f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH&J*\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/location/GeotraceMetricsHelper;", "", "maybeRecordLateLocationUpdate", "", "recordAPICalledBase", "serviceName", "", "operationType", "statusCode", "statusMessage", "success", "", "recordAPICalled", "result", "Lcom/google/android/gms/common/api/ApiException;", "recordServiceCalled", "context", "Landroid/content/Context;", "error", "recordClearStaleData", "numRecordsToDelete", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeotraceMetricsHelper {

    /* JADX INFO: compiled from: GeotraceMetricsHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void recordAPICalled$default(GeotraceMetricsHelper geotraceMetricsHelper, String str, String str2, int i2, ApiException apiException, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAPICalled");
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        if ((i3 & 8) != 0) {
            apiException = null;
        }
        geotraceMetricsHelper.recordAPICalled(str, str2, i2, apiException);
    }

    static /* synthetic */ void recordAPICalledBase$default(GeotraceMetricsHelper geotraceMetricsHelper, String str, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAPICalledBase");
        }
        if ((i3 & 16) != 0) {
            i2 = 1;
        }
        geotraceMetricsHelper.recordAPICalledBase(str, str2, str3, str4, i2);
    }

    void maybeRecordLateLocationUpdate();

    void recordAPICalled(String serviceName, String operationType, int success, ApiException result);

    void recordAPICalledBase(String serviceName, String operationType, String statusCode, String statusMessage, int success);

    void recordClearStaleData(long numRecordsToDelete);

    void recordServiceCalled(Context context, String serviceName, String operationType, String error);
}
