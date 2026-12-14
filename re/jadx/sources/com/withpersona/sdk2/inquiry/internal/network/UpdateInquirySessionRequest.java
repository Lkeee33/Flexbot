package com.withpersona.sdk2.inquiry.internal.network;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateInquirySessionRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0004\u0005\u0002¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", "", "Companion", "Data", "Attributes", "AppdomeThreatEvent", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateInquirySessionRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final Data data;

    /* JADX INFO: compiled from: UpdateInquirySessionRequest.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest$AppdomeThreatEvent;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AppdomeThreatEvent {
        public final String name;
        public final String reasonData;
        public final String timestamp;

        public AppdomeThreatEvent(String name, String timestamp, String reasonData) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            Intrinsics.checkNotNullParameter(reasonData, "reasonData");
            this.name = name;
            this.timestamp = timestamp;
            this.reasonData = reasonData;
        }
    }

    /* JADX INFO: compiled from: UpdateInquirySessionRequest.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest$Attributes;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Attributes {
        public final List<AppdomeThreatEvent> appdomeThreatEvents;
        public final Long availableStorageBytes;
        public final Double gpsLatitude;
        public final Double gpsLongitude;
        public final String gpsPrecision;
        public final String phoneCallStatus;
        public final String silentNetworkAuthenticationCode;
        public final String silentNetworkAuthenticationErrorMessage;
        public final String silentNetworkAuthenticationErrorName;
        public final Long timeSinceBootMs;
        public final Long totalMemoryBytes;

        public Attributes() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public Attributes(Double d2, Double d3, String str, List<AppdomeThreatEvent> list, String str2, String str3, String str4, Long l2, Long l3, Long l4, String str5) {
            this.gpsLongitude = d2;
            this.gpsLatitude = d3;
            this.gpsPrecision = str;
            this.appdomeThreatEvents = list;
            this.silentNetworkAuthenticationCode = str2;
            this.silentNetworkAuthenticationErrorName = str3;
            this.silentNetworkAuthenticationErrorMessage = str4;
            this.timeSinceBootMs = l2;
            this.totalMemoryBytes = l3;
            this.availableStorageBytes = l4;
            this.phoneCallStatus = str5;
        }

        public /* synthetic */ Attributes(Double d2, Double d3, String str, List list, String str2, String str3, String str4, Long l2, Long l3, Long l4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : d2, (i2 & 2) != 0 ? null : d3, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : l2, (i2 & 256) != 0 ? null : l3, (i2 & 512) != 0 ? null : l4, (i2 & 1024) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: UpdateInquirySessionRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest$Companion;", "", "<init>", "()V", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static UpdateInquirySessionRequest createSilentNetworkAuthenticationUpdateRequest$default(Companion companion, String str, String str2, String str3, int i2, Object obj) {
            String str4 = (i2 & 1) != 0 ? null : str;
            String str5 = (i2 & 2) != 0 ? null : str2;
            String str6 = (i2 & 4) != 0 ? null : str3;
            companion.getClass();
            return new UpdateInquirySessionRequest(new Data(new Attributes(null, null, null, null, str4, str5, str6, null, null, null, null, 1935, null)));
        }

        public static UpdateInquirySessionRequest createUpdateInquirySessionRequest$default(Companion companion, Double d2, Double d3, String str, List list, int i2, Object obj) {
            Double d4 = (i2 & 1) != 0 ? null : d2;
            Double d5 = (i2 & 2) != 0 ? null : d3;
            String str2 = (i2 & 4) != 0 ? null : str;
            List list2 = (i2 & 8) != 0 ? null : list;
            companion.getClass();
            return new UpdateInquirySessionRequest(new Data(new Attributes(d4, d5, str2, list2, null, null, null, null, null, null, null, 2032, null)));
        }
    }

    /* JADX INFO: compiled from: UpdateInquirySessionRequest.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest$Data;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Data {
        public final Attributes attributes;

        public Data(Attributes attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            this.attributes = attributes;
        }
    }

    public UpdateInquirySessionRequest(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
