package com.amazon.rabbitjj.reporting;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: JJMetricService.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&Jl\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/reporting/JJMetricService;", "", "updateJJAppVersion", "", "appVersion", "", "uploadMetric", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbitjj/reporting/JJMetricEvents;", "subeventName", "metadata", "reasonCode", "stopId", "substopId", "sessionState", "payloadType", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "skipGating", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JJMetricService {

    /* JADX INFO: compiled from: JJMetricService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void uploadMetric$default(JJMetricService jJMetricService, JJMetricEvents jJMetricEvents, String str, String str2, String str3, String str4, String str5, String str6, PayloadUploader.PayloadType payloadType, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        if ((i2 & 64) != 0) {
            str6 = null;
        }
        if ((i2 & 128) != 0) {
            payloadType = PayloadUploader.PayloadType.RabbitAppMetrics.INSTANCE;
        }
        if ((i2 & 256) != 0) {
            z2 = false;
        }
        jJMetricService.uploadMetric(jJMetricEvents, str, str2, str3, str4, str5, str6, payloadType, z2);
    }

    void updateJJAppVersion(String appVersion);

    void uploadMetric(JJMetricEvents eventName, String subeventName, String metadata, String reasonCode, String stopId, String substopId, String sessionState, PayloadUploader.PayloadType payloadType, boolean skipGating);
}
