package com.amazon.weblab.metrics;

import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: MetricConstants.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0005¢\u0006\u0002\u0010\u0002¨\u0006\t"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants;", "", "()V", MetricKey.DOMAIN, "ErrorCodes", "MetricKey", "MetricType", "Minerva", MetricKey.OPERATION, "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MetricConstants {

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants$Domain;", "", "()V", "PILOT", "", "PROD", "TEST", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Domain {
        public static final Domain INSTANCE = new Domain();
        public static final String PILOT = "Pilot";
        public static final String PROD = "Prod";
        public static final String TEST = "Test";

        private Domain() {
        }
    }

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants$ErrorCodes;", "", "()V", "GET_TREATMENT_EXCEPTION", "", "GET_TREATMENT_NO_TRIGGER_EXCEPTION", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ErrorCodes {
        public static final long GET_TREATMENT_EXCEPTION = -2001;
        public static final long GET_TREATMENT_NO_TRIGGER_EXCEPTION = -2002;
        public static final ErrorCodes INSTANCE = new ErrorCodes();

        private ErrorCodes() {
        }
    }

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants$MetricKey;", "", "()V", JourneyIdentitySnapshotProvider.KEY_APP_VERSION, "", "CLIENT_TYPE", "COUNT", "DEVICE_PERFORMANCE_INDICATOR", "DOMAIN", "OPERATION", "ORIGINATOR", "REGION", "STATUS_CODE", "TIME", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MetricKey {
        public static final String APP_VERSION = "AppVersion";
        public static final String CLIENT_TYPE = "ClientType";
        public static final String COUNT = "Count";
        public static final String DEVICE_PERFORMANCE_INDICATOR = "DevicePerformanceIndicator";
        public static final String DOMAIN = "Domain";
        public static final MetricKey INSTANCE = new MetricKey();
        public static final String OPERATION = "Operation";
        public static final String ORIGINATOR = "Originator";
        public static final String REGION = "Region";
        public static final String STATUS_CODE = "StatusCode";
        public static final String TIME = "Time";

        private MetricKey() {
        }
    }

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants$MetricType;", "", "()V", "COUNT", "", "COUNT_SCHEMA", "ERROR", "ERROR_SCHEMA", "TIME", "TIME_SCHEMA", "metricTypeToSchema", "", "getMetricTypeToSchema", "()Ljava/util/Map;", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MetricType {
        public static final String COUNT = "Count";
        public static final String ERROR = "Error";
        public static final String TIME = "Time";
        public static final MetricType INSTANCE = new MetricType();
        private static final String TIME_SCHEMA = "5ys3/2/02330460";
        private static final String COUNT_SCHEMA = "pnsq/2/02330460";
        private static final String ERROR_SCHEMA = "khqp/2/08330460";
        private static final Map<String, String> metricTypeToSchema = MapsKt__MapsKt.mapOf(TuplesKt.to("Time", TIME_SCHEMA), TuplesKt.to("Count", COUNT_SCHEMA), TuplesKt.to("Error", ERROR_SCHEMA));

        private MetricType() {
        }

        public final Map<String, String> getMetricTypeToSchema() {
            return metricTypeToSchema;
        }
    }

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants$Minerva;", "", "()V", "WEBLAB_ENABLING_TREATMENT", "", "WEBLAB_ID", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Minerva {
        public static final Minerva INSTANCE = new Minerva();
        public static final String WEBLAB_ENABLING_TREATMENT = "T1";
        public static final String WEBLAB_ID = "WEBLAB_WEX_DROID_MINERVA_1172087";

        private Minerva() {
        }
    }

    /* JADX INFO: compiled from: MetricConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/weblab/metrics/MetricConstants$Operation;", "", "()V", "DOWNLOAD_FILE_HTTP_REQUEST_FAIL", "", "DOWNLOAD_FILE_INTERNAL_FAIL", "DOWNLOAD_FILE_REQUEST", "DOWNLOAD_FILE_SIZE", "DOWNLOAD_FILE_TIME", "DOWNLOAD_OVERRIDES_FILE_HTTP_REQUEST_FAIL", "DOWNLOAD_OVERRIDES_FILE_INTERNAL_FAIL", "DOWNLOAD_OVERRIDES_FILE_REQUEST", "DOWNLOAD_OVERRIDES_FILE_SIZE", "DOWNLOAD_OVERRIDES_FILE_TIME", "GET_TREATMENT_FAIL", "GET_TREATMENT_NO_TRIGGER_FAILURE", "GET_TREATMENT_NO_TRIGGER_REQUEST", "GET_TREATMENT_NO_TRIGGER_TIME", "GET_TREATMENT_REQUEST", "GET_TREATMENT_TIME", "INIT_TIME", "RECORD_TRIGGER_FAILURE", "RECORD_TRIGGER_PROCESSOR_REQUEST", "RECORD_TRIGGER_PROCESSOR_TIME", "RECORD_TRIGGER_REQUEST", "RECORD_TRIGGER_TIME", "SEND_TRIGGER_HTTP_REQUEST_FAIL", "SEND_TRIGGER_INTERNAL_FAIL", "SEND_TRIGGER_REQUEST", "SEND_TRIGGER_TIME", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Operation {
        public static final String DOWNLOAD_FILE_HTTP_REQUEST_FAIL = "DownloadFileHttpRequestFailure";
        public static final String DOWNLOAD_FILE_INTERNAL_FAIL = "DownloadFileInternalFailure";
        public static final String DOWNLOAD_FILE_REQUEST = "DownloadFileRequest";
        public static final String DOWNLOAD_FILE_SIZE = "DownloadFileSize";
        public static final String DOWNLOAD_FILE_TIME = "DownloadFileTime";
        public static final String DOWNLOAD_OVERRIDES_FILE_HTTP_REQUEST_FAIL = "DownloadOverridesFileHttpRequestFailure";
        public static final String DOWNLOAD_OVERRIDES_FILE_INTERNAL_FAIL = "DownloadOverridesFileInternalFailure";
        public static final String DOWNLOAD_OVERRIDES_FILE_REQUEST = "DownloadOverridesFileRequest";
        public static final String DOWNLOAD_OVERRIDES_FILE_SIZE = "DownloadOverridesFileSize";
        public static final String DOWNLOAD_OVERRIDES_FILE_TIME = "DownloadOverridesFileTime";
        public static final String GET_TREATMENT_FAIL = "GetTreatmentAssignmentFailure";
        public static final String GET_TREATMENT_NO_TRIGGER_FAILURE = "GetTreatmentAssignmentNoTriggerFailure";
        public static final String GET_TREATMENT_NO_TRIGGER_REQUEST = "GetTreatmentAssignmentNoTriggerRequest";
        public static final String GET_TREATMENT_NO_TRIGGER_TIME = "GetTreatmentAssignmentNoTriggerTime";
        public static final String GET_TREATMENT_REQUEST = "GetTreatmentAssignmentRequest";
        public static final String GET_TREATMENT_TIME = "GetTreatmentAssignmentTime";
        public static final String INIT_TIME = "InitializationTime";
        public static final Operation INSTANCE = new Operation();
        public static final String RECORD_TRIGGER_FAILURE = "RecordTriggerFailure";
        public static final String RECORD_TRIGGER_PROCESSOR_REQUEST = "RecordTriggerProcessorRequest";
        public static final String RECORD_TRIGGER_PROCESSOR_TIME = "RecordTriggerProcessorTime";
        public static final String RECORD_TRIGGER_REQUEST = "RecordTriggerRequest";
        public static final String RECORD_TRIGGER_TIME = "RecordTriggerTime";
        public static final String SEND_TRIGGER_HTTP_REQUEST_FAIL = "SendTriggerHttpRequestFailure";
        public static final String SEND_TRIGGER_INTERNAL_FAIL = "SendTriggerInternalFailure";
        public static final String SEND_TRIGGER_REQUEST = "SendTriggerRequest";
        public static final String SEND_TRIGGER_TIME = "SendTriggerTime";

        private Operation() {
        }
    }
}
