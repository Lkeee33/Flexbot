package com.withpersona.sdk2.inquiry.tracking.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.bottledeposit.dao.DepositItemsDatabaseKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
public interface TrackingEvent {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$Companion;", "", "<init>", "()V", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryBackgroundEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryBackgroundEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryBackgroundEvent implements TrackingEvent {
        public final String createdAt;
        public final TrackingUiEvent data;
        public final String id;

        public InquiryBackgroundEvent(String str, TrackingUiEvent trackingUiEvent, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = trackingUiEvent;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryBackgroundEvent copy$default(InquiryBackgroundEvent inquiryBackgroundEvent, String str, TrackingUiEvent trackingUiEvent, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryBackgroundEvent.id;
            }
            if ((i2 & 2) != 0) {
                trackingUiEvent = inquiryBackgroundEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryBackgroundEvent.createdAt;
            }
            return inquiryBackgroundEvent.copy(str, trackingUiEvent, str2);
        }

        public final InquiryBackgroundEvent copy(String id, TrackingUiEvent data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryBackgroundEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryBackgroundEvent)) {
                return false;
            }
            InquiryBackgroundEvent inquiryBackgroundEvent = (InquiryBackgroundEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryBackgroundEvent.id) && Intrinsics.areEqual(this.data, inquiryBackgroundEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryBackgroundEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            TrackingUiEvent trackingUiEvent = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (trackingUiEvent == null ? 0 : trackingUiEvent.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryBackgroundEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryCameraInfoEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryCameraInfoEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryCameraInfoEvent implements TrackingEvent {
        public final String createdAt;
        public final CameraInfoEventData data;
        public final String id;

        public InquiryCameraInfoEvent(String str, CameraInfoEventData cameraInfoEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = cameraInfoEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryCameraInfoEvent copy$default(InquiryCameraInfoEvent inquiryCameraInfoEvent, String str, CameraInfoEventData cameraInfoEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryCameraInfoEvent.id;
            }
            if ((i2 & 2) != 0) {
                cameraInfoEventData = inquiryCameraInfoEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryCameraInfoEvent.createdAt;
            }
            return inquiryCameraInfoEvent.copy(str, cameraInfoEventData, str2);
        }

        public final InquiryCameraInfoEvent copy(String id, CameraInfoEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryCameraInfoEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryCameraInfoEvent)) {
                return false;
            }
            InquiryCameraInfoEvent inquiryCameraInfoEvent = (InquiryCameraInfoEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryCameraInfoEvent.id) && Intrinsics.areEqual(this.data, inquiryCameraInfoEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryCameraInfoEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            CameraInfoEventData cameraInfoEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (cameraInfoEventData == null ? 0 : cameraInfoEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryCameraInfoEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryDebugLogEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/DebugLogEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/DebugLogEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/DebugLogEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryDebugLogEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryDebugLogEvent implements TrackingEvent {
        public final String createdAt;
        public final DebugLogEventData data;
        public final String id;

        public InquiryDebugLogEvent(String str, DebugLogEventData debugLogEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = debugLogEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryDebugLogEvent copy$default(InquiryDebugLogEvent inquiryDebugLogEvent, String str, DebugLogEventData debugLogEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryDebugLogEvent.id;
            }
            if ((i2 & 2) != 0) {
                debugLogEventData = inquiryDebugLogEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryDebugLogEvent.createdAt;
            }
            return inquiryDebugLogEvent.copy(str, debugLogEventData, str2);
        }

        public final InquiryDebugLogEvent copy(String id, DebugLogEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryDebugLogEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryDebugLogEvent)) {
                return false;
            }
            InquiryDebugLogEvent inquiryDebugLogEvent = (InquiryDebugLogEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryDebugLogEvent.id) && Intrinsics.areEqual(this.data, inquiryDebugLogEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryDebugLogEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            DebugLogEventData debugLogEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (debugLogEventData == null ? 0 : debugLogEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryDebugLogEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryEndEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryEndEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryEndEvent implements TrackingEvent {
        public final String createdAt;
        public final InquiryEndEventData data;
        public final String id;

        public InquiryEndEvent(String str, InquiryEndEventData inquiryEndEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = inquiryEndEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryEndEvent copy$default(InquiryEndEvent inquiryEndEvent, String str, InquiryEndEventData inquiryEndEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryEndEvent.id;
            }
            if ((i2 & 2) != 0) {
                inquiryEndEventData = inquiryEndEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryEndEvent.createdAt;
            }
            return inquiryEndEvent.copy(str, inquiryEndEventData, str2);
        }

        public final InquiryEndEvent copy(String id, InquiryEndEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryEndEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryEndEvent)) {
                return false;
            }
            InquiryEndEvent inquiryEndEvent = (InquiryEndEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryEndEvent.id) && Intrinsics.areEqual(this.data, inquiryEndEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryEndEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            InquiryEndEventData inquiryEndEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (inquiryEndEventData == null ? 0 : inquiryEndEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryEndEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryForegroundEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryForegroundEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryForegroundEvent implements TrackingEvent {
        public final String createdAt;
        public final TrackingUiEvent data;
        public final String id;

        public InquiryForegroundEvent(String str, TrackingUiEvent trackingUiEvent, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = trackingUiEvent;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryForegroundEvent copy$default(InquiryForegroundEvent inquiryForegroundEvent, String str, TrackingUiEvent trackingUiEvent, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryForegroundEvent.id;
            }
            if ((i2 & 2) != 0) {
                trackingUiEvent = inquiryForegroundEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryForegroundEvent.createdAt;
            }
            return inquiryForegroundEvent.copy(str, trackingUiEvent, str2);
        }

        public final InquiryForegroundEvent copy(String id, TrackingUiEvent data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryForegroundEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryForegroundEvent)) {
                return false;
            }
            InquiryForegroundEvent inquiryForegroundEvent = (InquiryForegroundEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryForegroundEvent.id) && Intrinsics.areEqual(this.data, inquiryForegroundEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryForegroundEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            TrackingUiEvent trackingUiEvent = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (trackingUiEvent == null ? 0 : trackingUiEvent.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryForegroundEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryGovernmentIdButtonEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdButtonEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdButtonEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdButtonEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryGovernmentIdButtonEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryGovernmentIdButtonEvent implements TrackingEvent {
        public final String createdAt;
        public final GovernmentIdButtonEventData data;
        public final String id;

        public InquiryGovernmentIdButtonEvent(String str, GovernmentIdButtonEventData governmentIdButtonEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = governmentIdButtonEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryGovernmentIdButtonEvent copy$default(InquiryGovernmentIdButtonEvent inquiryGovernmentIdButtonEvent, String str, GovernmentIdButtonEventData governmentIdButtonEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryGovernmentIdButtonEvent.id;
            }
            if ((i2 & 2) != 0) {
                governmentIdButtonEventData = inquiryGovernmentIdButtonEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryGovernmentIdButtonEvent.createdAt;
            }
            return inquiryGovernmentIdButtonEvent.copy(str, governmentIdButtonEventData, str2);
        }

        public final InquiryGovernmentIdButtonEvent copy(String id, GovernmentIdButtonEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryGovernmentIdButtonEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryGovernmentIdButtonEvent)) {
                return false;
            }
            InquiryGovernmentIdButtonEvent inquiryGovernmentIdButtonEvent = (InquiryGovernmentIdButtonEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryGovernmentIdButtonEvent.id) && Intrinsics.areEqual(this.data, inquiryGovernmentIdButtonEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryGovernmentIdButtonEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            GovernmentIdButtonEventData governmentIdButtonEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (governmentIdButtonEventData == null ? 0 : governmentIdButtonEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryGovernmentIdButtonEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryGovernmentIdStateEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryGovernmentIdStateEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryGovernmentIdStateEvent implements TrackingEvent {
        public final String createdAt;
        public final GovernmentIdStateEventData data;
        public final String id;

        public InquiryGovernmentIdStateEvent(String str, GovernmentIdStateEventData governmentIdStateEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = governmentIdStateEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryGovernmentIdStateEvent copy$default(InquiryGovernmentIdStateEvent inquiryGovernmentIdStateEvent, String str, GovernmentIdStateEventData governmentIdStateEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryGovernmentIdStateEvent.id;
            }
            if ((i2 & 2) != 0) {
                governmentIdStateEventData = inquiryGovernmentIdStateEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryGovernmentIdStateEvent.createdAt;
            }
            return inquiryGovernmentIdStateEvent.copy(str, governmentIdStateEventData, str2);
        }

        public final InquiryGovernmentIdStateEvent copy(String id, GovernmentIdStateEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryGovernmentIdStateEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryGovernmentIdStateEvent)) {
                return false;
            }
            InquiryGovernmentIdStateEvent inquiryGovernmentIdStateEvent = (InquiryGovernmentIdStateEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryGovernmentIdStateEvent.id) && Intrinsics.areEqual(this.data, inquiryGovernmentIdStateEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryGovernmentIdStateEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            GovernmentIdStateEventData governmentIdStateEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (governmentIdStateEventData == null ? 0 : governmentIdStateEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryGovernmentIdStateEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryIntegrationEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryIntegrationEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryIntegrationEvent implements TrackingEvent {
        public final String createdAt;
        public final IntegrationEventData data;
        public final String id;

        public InquiryIntegrationEvent(String str, IntegrationEventData integrationEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = integrationEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryIntegrationEvent copy$default(InquiryIntegrationEvent inquiryIntegrationEvent, String str, IntegrationEventData integrationEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryIntegrationEvent.id;
            }
            if ((i2 & 2) != 0) {
                integrationEventData = inquiryIntegrationEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryIntegrationEvent.createdAt;
            }
            return inquiryIntegrationEvent.copy(str, integrationEventData, str2);
        }

        public final InquiryIntegrationEvent copy(String id, IntegrationEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryIntegrationEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryIntegrationEvent)) {
                return false;
            }
            InquiryIntegrationEvent inquiryIntegrationEvent = (InquiryIntegrationEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryIntegrationEvent.id) && Intrinsics.areEqual(this.data, inquiryIntegrationEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryIntegrationEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            IntegrationEventData integrationEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (integrationEventData == null ? 0 : integrationEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryIntegrationEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNetworkRequestEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkRequestEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkRequestEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkRequestEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNetworkRequestEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryNetworkRequestEvent implements TrackingEvent {
        public final String createdAt;
        public final NetworkRequestEventData data;
        public final String id;

        public InquiryNetworkRequestEvent(String str, NetworkRequestEventData networkRequestEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = networkRequestEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryNetworkRequestEvent copy$default(InquiryNetworkRequestEvent inquiryNetworkRequestEvent, String str, NetworkRequestEventData networkRequestEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryNetworkRequestEvent.id;
            }
            if ((i2 & 2) != 0) {
                networkRequestEventData = inquiryNetworkRequestEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryNetworkRequestEvent.createdAt;
            }
            return inquiryNetworkRequestEvent.copy(str, networkRequestEventData, str2);
        }

        public final InquiryNetworkRequestEvent copy(String id, NetworkRequestEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryNetworkRequestEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryNetworkRequestEvent)) {
                return false;
            }
            InquiryNetworkRequestEvent inquiryNetworkRequestEvent = (InquiryNetworkRequestEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryNetworkRequestEvent.id) && Intrinsics.areEqual(this.data, inquiryNetworkRequestEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryNetworkRequestEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            NetworkRequestEventData networkRequestEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (networkRequestEventData == null ? 0 : networkRequestEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryNetworkRequestEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNetworkResponseEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkResponseEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkResponseEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkResponseEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNetworkResponseEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryNetworkResponseEvent implements TrackingEvent {
        public final String createdAt;
        public final NetworkResponseEventData data;
        public final String id;

        public InquiryNetworkResponseEvent(String str, NetworkResponseEventData networkResponseEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = networkResponseEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryNetworkResponseEvent copy$default(InquiryNetworkResponseEvent inquiryNetworkResponseEvent, String str, NetworkResponseEventData networkResponseEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryNetworkResponseEvent.id;
            }
            if ((i2 & 2) != 0) {
                networkResponseEventData = inquiryNetworkResponseEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryNetworkResponseEvent.createdAt;
            }
            return inquiryNetworkResponseEvent.copy(str, networkResponseEventData, str2);
        }

        public final InquiryNetworkResponseEvent copy(String id, NetworkResponseEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryNetworkResponseEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryNetworkResponseEvent)) {
                return false;
            }
            InquiryNetworkResponseEvent inquiryNetworkResponseEvent = (InquiryNetworkResponseEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryNetworkResponseEvent.id) && Intrinsics.areEqual(this.data, inquiryNetworkResponseEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryNetworkResponseEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            NetworkResponseEventData networkResponseEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (networkResponseEventData == null ? 0 : networkResponseEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryNetworkResponseEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNfcErrorEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNfcErrorEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryNfcErrorEvent implements TrackingEvent {
        public final String createdAt;
        public final NfcErrorEventData data;
        public final String id;

        public InquiryNfcErrorEvent(String str, NfcErrorEventData nfcErrorEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = nfcErrorEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryNfcErrorEvent copy$default(InquiryNfcErrorEvent inquiryNfcErrorEvent, String str, NfcErrorEventData nfcErrorEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryNfcErrorEvent.id;
            }
            if ((i2 & 2) != 0) {
                nfcErrorEventData = inquiryNfcErrorEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryNfcErrorEvent.createdAt;
            }
            return inquiryNfcErrorEvent.copy(str, nfcErrorEventData, str2);
        }

        public final InquiryNfcErrorEvent copy(String id, NfcErrorEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryNfcErrorEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryNfcErrorEvent)) {
                return false;
            }
            InquiryNfcErrorEvent inquiryNfcErrorEvent = (InquiryNfcErrorEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryNfcErrorEvent.id) && Intrinsics.areEqual(this.data, inquiryNfcErrorEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryNfcErrorEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            NfcErrorEventData nfcErrorEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (nfcErrorEventData == null ? 0 : nfcErrorEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryNfcErrorEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNfcScanEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryNfcScanEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryNfcScanEvent implements TrackingEvent {
        public final String createdAt;
        public final NfcScanEventData data;
        public final String id;

        public InquiryNfcScanEvent(String str, NfcScanEventData nfcScanEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = nfcScanEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryNfcScanEvent copy$default(InquiryNfcScanEvent inquiryNfcScanEvent, String str, NfcScanEventData nfcScanEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryNfcScanEvent.id;
            }
            if ((i2 & 2) != 0) {
                nfcScanEventData = inquiryNfcScanEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryNfcScanEvent.createdAt;
            }
            return inquiryNfcScanEvent.copy(str, nfcScanEventData, str2);
        }

        public final InquiryNfcScanEvent copy(String id, NfcScanEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryNfcScanEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryNfcScanEvent)) {
                return false;
            }
            InquiryNfcScanEvent inquiryNfcScanEvent = (InquiryNfcScanEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryNfcScanEvent.id) && Intrinsics.areEqual(this.data, inquiryNfcScanEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryNfcScanEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            NfcScanEventData nfcScanEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (nfcScanEventData == null ? 0 : nfcScanEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryNfcScanEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryPermissionEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryPermissionEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryPermissionEvent implements TrackingEvent {
        public final String createdAt;
        public final PermissionTrackingEventData data;
        public final String id;

        public InquiryPermissionEvent(String str, PermissionTrackingEventData permissionTrackingEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = permissionTrackingEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryPermissionEvent copy$default(InquiryPermissionEvent inquiryPermissionEvent, String str, PermissionTrackingEventData permissionTrackingEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryPermissionEvent.id;
            }
            if ((i2 & 2) != 0) {
                permissionTrackingEventData = inquiryPermissionEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryPermissionEvent.createdAt;
            }
            return inquiryPermissionEvent.copy(str, permissionTrackingEventData, str2);
        }

        public final InquiryPermissionEvent copy(String id, PermissionTrackingEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryPermissionEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryPermissionEvent)) {
                return false;
            }
            InquiryPermissionEvent inquiryPermissionEvent = (InquiryPermissionEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryPermissionEvent.id) && Intrinsics.areEqual(this.data, inquiryPermissionEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryPermissionEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            PermissionTrackingEventData permissionTrackingEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (permissionTrackingEventData == null ? 0 : permissionTrackingEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryPermissionEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryPhishingSignalEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/PhishingSignalEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/PhishingSignalEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/PhishingSignalEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryPhishingSignalEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryPhishingSignalEvent implements TrackingEvent {
        public final String createdAt;
        public final PhishingSignalEventData data;
        public final String id;

        public InquiryPhishingSignalEvent(String str, PhishingSignalEventData phishingSignalEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = phishingSignalEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryPhishingSignalEvent copy$default(InquiryPhishingSignalEvent inquiryPhishingSignalEvent, String str, PhishingSignalEventData phishingSignalEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryPhishingSignalEvent.id;
            }
            if ((i2 & 2) != 0) {
                phishingSignalEventData = inquiryPhishingSignalEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryPhishingSignalEvent.createdAt;
            }
            return inquiryPhishingSignalEvent.copy(str, phishingSignalEventData, str2);
        }

        public final InquiryPhishingSignalEvent copy(String id, PhishingSignalEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryPhishingSignalEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryPhishingSignalEvent)) {
                return false;
            }
            InquiryPhishingSignalEvent inquiryPhishingSignalEvent = (InquiryPhishingSignalEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryPhishingSignalEvent.id) && Intrinsics.areEqual(this.data, inquiryPhishingSignalEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryPhishingSignalEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            PhishingSignalEventData phishingSignalEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (phishingSignalEventData == null ? 0 : phishingSignalEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryPhishingSignalEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieCaptureStateEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureStateEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureStateEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureStateEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieCaptureStateEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquirySelfieCaptureStateEvent implements TrackingEvent {
        public final String createdAt;
        public final SelfieCaptureStateEventData data;
        public final String id;

        public InquirySelfieCaptureStateEvent(String str, SelfieCaptureStateEventData selfieCaptureStateEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = selfieCaptureStateEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquirySelfieCaptureStateEvent copy$default(InquirySelfieCaptureStateEvent inquirySelfieCaptureStateEvent, String str, SelfieCaptureStateEventData selfieCaptureStateEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquirySelfieCaptureStateEvent.id;
            }
            if ((i2 & 2) != 0) {
                selfieCaptureStateEventData = inquirySelfieCaptureStateEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquirySelfieCaptureStateEvent.createdAt;
            }
            return inquirySelfieCaptureStateEvent.copy(str, selfieCaptureStateEventData, str2);
        }

        public final InquirySelfieCaptureStateEvent copy(String id, SelfieCaptureStateEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquirySelfieCaptureStateEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquirySelfieCaptureStateEvent)) {
                return false;
            }
            InquirySelfieCaptureStateEvent inquirySelfieCaptureStateEvent = (InquirySelfieCaptureStateEvent) obj;
            return Intrinsics.areEqual(this.id, inquirySelfieCaptureStateEvent.id) && Intrinsics.areEqual(this.data, inquirySelfieCaptureStateEvent.data) && Intrinsics.areEqual(this.createdAt, inquirySelfieCaptureStateEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            SelfieCaptureStateEventData selfieCaptureStateEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (selfieCaptureStateEventData == null ? 0 : selfieCaptureStateEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquirySelfieCaptureStateEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieClickEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieClickEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquirySelfieClickEvent implements TrackingEvent {
        public final String createdAt;
        public final SelfieCaptureButtonEventData data;
        public final String id;

        public InquirySelfieClickEvent(String str, SelfieCaptureButtonEventData selfieCaptureButtonEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = selfieCaptureButtonEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquirySelfieClickEvent copy$default(InquirySelfieClickEvent inquirySelfieClickEvent, String str, SelfieCaptureButtonEventData selfieCaptureButtonEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquirySelfieClickEvent.id;
            }
            if ((i2 & 2) != 0) {
                selfieCaptureButtonEventData = inquirySelfieClickEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquirySelfieClickEvent.createdAt;
            }
            return inquirySelfieClickEvent.copy(str, selfieCaptureButtonEventData, str2);
        }

        public final InquirySelfieClickEvent copy(String id, SelfieCaptureButtonEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquirySelfieClickEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquirySelfieClickEvent)) {
                return false;
            }
            InquirySelfieClickEvent inquirySelfieClickEvent = (InquirySelfieClickEvent) obj;
            return Intrinsics.areEqual(this.id, inquirySelfieClickEvent.id) && Intrinsics.areEqual(this.data, inquirySelfieClickEvent.data) && Intrinsics.areEqual(this.createdAt, inquirySelfieClickEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            SelfieCaptureButtonEventData selfieCaptureButtonEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (selfieCaptureButtonEventData == null ? 0 : selfieCaptureButtonEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquirySelfieClickEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfiePoseDetectEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfiePoseDetectEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquirySelfiePoseDetectEvent implements TrackingEvent {
        public final String createdAt;
        public final SelfiePoseDetectEventData data;
        public final String id;

        public InquirySelfiePoseDetectEvent(String str, SelfiePoseDetectEventData selfiePoseDetectEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = selfiePoseDetectEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquirySelfiePoseDetectEvent copy$default(InquirySelfiePoseDetectEvent inquirySelfiePoseDetectEvent, String str, SelfiePoseDetectEventData selfiePoseDetectEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquirySelfiePoseDetectEvent.id;
            }
            if ((i2 & 2) != 0) {
                selfiePoseDetectEventData = inquirySelfiePoseDetectEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquirySelfiePoseDetectEvent.createdAt;
            }
            return inquirySelfiePoseDetectEvent.copy(str, selfiePoseDetectEventData, str2);
        }

        public final InquirySelfiePoseDetectEvent copy(String id, SelfiePoseDetectEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquirySelfiePoseDetectEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquirySelfiePoseDetectEvent)) {
                return false;
            }
            InquirySelfiePoseDetectEvent inquirySelfiePoseDetectEvent = (InquirySelfiePoseDetectEvent) obj;
            return Intrinsics.areEqual(this.id, inquirySelfiePoseDetectEvent.id) && Intrinsics.areEqual(this.data, inquirySelfiePoseDetectEvent.data) && Intrinsics.areEqual(this.createdAt, inquirySelfiePoseDetectEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            SelfiePoseDetectEventData selfiePoseDetectEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (selfiePoseDetectEventData == null ? 0 : selfiePoseDetectEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquirySelfiePoseDetectEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfiePoseEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfiePoseEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated
    public static final /* data */ class InquirySelfiePoseEvent implements TrackingEvent {
        public final String createdAt;
        public final SelfiePoseEventData data;
        public final String id;

        public InquirySelfiePoseEvent(String str, SelfiePoseEventData selfiePoseEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = selfiePoseEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquirySelfiePoseEvent copy$default(InquirySelfiePoseEvent inquirySelfiePoseEvent, String str, SelfiePoseEventData selfiePoseEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquirySelfiePoseEvent.id;
            }
            if ((i2 & 2) != 0) {
                selfiePoseEventData = inquirySelfiePoseEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquirySelfiePoseEvent.createdAt;
            }
            return inquirySelfiePoseEvent.copy(str, selfiePoseEventData, str2);
        }

        public final InquirySelfiePoseEvent copy(String id, SelfiePoseEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquirySelfiePoseEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquirySelfiePoseEvent)) {
                return false;
            }
            InquirySelfiePoseEvent inquirySelfiePoseEvent = (InquirySelfiePoseEvent) obj;
            return Intrinsics.areEqual(this.id, inquirySelfiePoseEvent.id) && Intrinsics.areEqual(this.data, inquirySelfiePoseEvent.data) && Intrinsics.areEqual(this.createdAt, inquirySelfiePoseEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            SelfiePoseEventData selfiePoseEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (selfiePoseEventData == null ? 0 : selfiePoseEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquirySelfiePoseEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryStartEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryStartEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryStartEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryStartEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryStartEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryStartEvent implements TrackingEvent {
        public final String createdAt;
        public final InquiryStartEventData data;
        public final String id;

        public InquiryStartEvent(String str, InquiryStartEventData inquiryStartEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = inquiryStartEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryStartEvent copy$default(InquiryStartEvent inquiryStartEvent, String str, InquiryStartEventData inquiryStartEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryStartEvent.id;
            }
            if ((i2 & 2) != 0) {
                inquiryStartEventData = inquiryStartEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryStartEvent.createdAt;
            }
            return inquiryStartEvent.copy(str, inquiryStartEventData, str2);
        }

        public final InquiryStartEvent copy(String id, InquiryStartEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryStartEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryStartEvent)) {
                return false;
            }
            InquiryStartEvent inquiryStartEvent = (InquiryStartEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryStartEvent.id) && Intrinsics.areEqual(this.data, inquiryStartEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryStartEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            InquiryStartEventData inquiryStartEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (inquiryStartEventData == null ? 0 : inquiryStartEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryStartEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryUiStepButtonEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryUiStepButtonEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryUiStepButtonEvent implements TrackingEvent {
        public final String createdAt;
        public final UiStepButtonEventData data;
        public final String id;

        public InquiryUiStepButtonEvent(String str, UiStepButtonEventData uiStepButtonEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = uiStepButtonEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryUiStepButtonEvent copy$default(InquiryUiStepButtonEvent inquiryUiStepButtonEvent, String str, UiStepButtonEventData uiStepButtonEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryUiStepButtonEvent.id;
            }
            if ((i2 & 2) != 0) {
                uiStepButtonEventData = inquiryUiStepButtonEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryUiStepButtonEvent.createdAt;
            }
            return inquiryUiStepButtonEvent.copy(str, uiStepButtonEventData, str2);
        }

        public final InquiryUiStepButtonEvent copy(String id, UiStepButtonEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryUiStepButtonEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryUiStepButtonEvent)) {
                return false;
            }
            InquiryUiStepButtonEvent inquiryUiStepButtonEvent = (InquiryUiStepButtonEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryUiStepButtonEvent.id) && Intrinsics.areEqual(this.data, inquiryUiStepButtonEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryUiStepButtonEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            UiStepButtonEventData uiStepButtonEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (uiStepButtonEventData == null ? 0 : uiStepButtonEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryUiStepButtonEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoErrorEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/VideoErrorEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoErrorEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoErrorEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoErrorEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryVideoErrorEvent implements TrackingEvent {
        public final String createdAt;
        public final VideoErrorEventData data;
        public final String id;

        public InquiryVideoErrorEvent(String str, VideoErrorEventData videoErrorEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = videoErrorEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryVideoErrorEvent copy$default(InquiryVideoErrorEvent inquiryVideoErrorEvent, String str, VideoErrorEventData videoErrorEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryVideoErrorEvent.id;
            }
            if ((i2 & 2) != 0) {
                videoErrorEventData = inquiryVideoErrorEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryVideoErrorEvent.createdAt;
            }
            return inquiryVideoErrorEvent.copy(str, videoErrorEventData, str2);
        }

        public final InquiryVideoErrorEvent copy(String id, VideoErrorEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryVideoErrorEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryVideoErrorEvent)) {
                return false;
            }
            InquiryVideoErrorEvent inquiryVideoErrorEvent = (InquiryVideoErrorEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryVideoErrorEvent.id) && Intrinsics.areEqual(this.data, inquiryVideoErrorEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryVideoErrorEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            VideoErrorEventData videoErrorEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (videoErrorEventData == null ? 0 : videoErrorEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryVideoErrorEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoIceCompleteEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/VideoIceCompleteEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoIceCompleteEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoIceCompleteEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoIceCompleteEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryVideoIceCompleteEvent implements TrackingEvent {
        public final String createdAt;
        public final VideoIceCompleteEventData data;
        public final String id;

        public InquiryVideoIceCompleteEvent(String str, VideoIceCompleteEventData videoIceCompleteEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = videoIceCompleteEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryVideoIceCompleteEvent copy$default(InquiryVideoIceCompleteEvent inquiryVideoIceCompleteEvent, String str, VideoIceCompleteEventData videoIceCompleteEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryVideoIceCompleteEvent.id;
            }
            if ((i2 & 2) != 0) {
                videoIceCompleteEventData = inquiryVideoIceCompleteEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryVideoIceCompleteEvent.createdAt;
            }
            return inquiryVideoIceCompleteEvent.copy(str, videoIceCompleteEventData, str2);
        }

        public final InquiryVideoIceCompleteEvent copy(String id, VideoIceCompleteEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryVideoIceCompleteEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryVideoIceCompleteEvent)) {
                return false;
            }
            InquiryVideoIceCompleteEvent inquiryVideoIceCompleteEvent = (InquiryVideoIceCompleteEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryVideoIceCompleteEvent.id) && Intrinsics.areEqual(this.data, inquiryVideoIceCompleteEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryVideoIceCompleteEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            VideoIceCompleteEventData videoIceCompleteEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (videoIceCompleteEventData == null ? 0 : videoIceCompleteEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryVideoIceCompleteEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoStartEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStartEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStartEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStartEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoStartEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryVideoStartEvent implements TrackingEvent {
        public final String createdAt;
        public final VideoStartEventData data;
        public final String id;

        public InquiryVideoStartEvent(String str, VideoStartEventData videoStartEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = videoStartEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryVideoStartEvent copy$default(InquiryVideoStartEvent inquiryVideoStartEvent, String str, VideoStartEventData videoStartEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryVideoStartEvent.id;
            }
            if ((i2 & 2) != 0) {
                videoStartEventData = inquiryVideoStartEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryVideoStartEvent.createdAt;
            }
            return inquiryVideoStartEvent.copy(str, videoStartEventData, str2);
        }

        public final InquiryVideoStartEvent copy(String id, VideoStartEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryVideoStartEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryVideoStartEvent)) {
                return false;
            }
            InquiryVideoStartEvent inquiryVideoStartEvent = (InquiryVideoStartEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryVideoStartEvent.id) && Intrinsics.areEqual(this.data, inquiryVideoStartEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryVideoStartEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            VideoStartEventData videoStartEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (videoStartEventData == null ? 0 : videoStartEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryVideoStartEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoStopEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStopEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStopEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStopEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoStopEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryVideoStopEvent implements TrackingEvent {
        public final String createdAt;
        public final VideoStopEventData data;
        public final String id;

        public InquiryVideoStopEvent(String str, VideoStopEventData videoStopEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = videoStopEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryVideoStopEvent copy$default(InquiryVideoStopEvent inquiryVideoStopEvent, String str, VideoStopEventData videoStopEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryVideoStopEvent.id;
            }
            if ((i2 & 2) != 0) {
                videoStopEventData = inquiryVideoStopEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryVideoStopEvent.createdAt;
            }
            return inquiryVideoStopEvent.copy(str, videoStopEventData, str2);
        }

        public final InquiryVideoStopEvent copy(String id, VideoStopEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryVideoStopEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryVideoStopEvent)) {
                return false;
            }
            InquiryVideoStopEvent inquiryVideoStopEvent = (InquiryVideoStopEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryVideoStopEvent.id) && Intrinsics.areEqual(this.data, inquiryVideoStopEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryVideoStopEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            VideoStopEventData videoStopEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (videoStopEventData == null ? 0 : videoStopEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryVideoStopEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoStopRequestEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStopRequestEventData;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStopRequestEventData;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/VideoStopRequestEventData;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquiryVideoStopRequestEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryVideoStopRequestEvent implements TrackingEvent {
        public final String createdAt;
        public final VideoStopRequestEventData data;
        public final String id;

        public InquiryVideoStopRequestEvent(String str, VideoStopRequestEventData videoStopRequestEventData, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = videoStopRequestEventData;
            this.createdAt = str2;
        }

        public static /* synthetic */ InquiryVideoStopRequestEvent copy$default(InquiryVideoStopRequestEvent inquiryVideoStopRequestEvent, String str, VideoStopRequestEventData videoStopRequestEventData, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryVideoStopRequestEvent.id;
            }
            if ((i2 & 2) != 0) {
                videoStopRequestEventData = inquiryVideoStopRequestEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = inquiryVideoStopRequestEvent.createdAt;
            }
            return inquiryVideoStopRequestEvent.copy(str, videoStopRequestEventData, str2);
        }

        public final InquiryVideoStopRequestEvent copy(String id, VideoStopRequestEventData data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new InquiryVideoStopRequestEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InquiryVideoStopRequestEvent)) {
                return false;
            }
            InquiryVideoStopRequestEvent inquiryVideoStopRequestEvent = (InquiryVideoStopRequestEvent) obj;
            return Intrinsics.areEqual(this.id, inquiryVideoStopRequestEvent.id) && Intrinsics.areEqual(this.data, inquiryVideoStopRequestEvent.data) && Intrinsics.areEqual(this.createdAt, inquiryVideoStopRequestEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            VideoStopRequestEventData videoStopRequestEventData = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (videoStopRequestEventData == null ? 0 : videoStopRequestEventData.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InquiryVideoStopRequestEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$PageViewTrackingEvent;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "", "id", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;", "data", "createdAt", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$PageViewTrackingEvent;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PageViewTrackingEvent implements TrackingEvent {
        public final String createdAt;
        public final TrackingUiEvent data;
        public final String id;

        public PageViewTrackingEvent(String str, TrackingUiEvent trackingUiEvent, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.data = trackingUiEvent;
            this.createdAt = str2;
        }

        public static /* synthetic */ PageViewTrackingEvent copy$default(PageViewTrackingEvent pageViewTrackingEvent, String str, TrackingUiEvent trackingUiEvent, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pageViewTrackingEvent.id;
            }
            if ((i2 & 2) != 0) {
                trackingUiEvent = pageViewTrackingEvent.data;
            }
            if ((i2 & 4) != 0) {
                str2 = pageViewTrackingEvent.createdAt;
            }
            return pageViewTrackingEvent.copy(str, trackingUiEvent, str2);
        }

        public final PageViewTrackingEvent copy(String id, TrackingUiEvent data, @Json(name = DepositItemsDatabaseKt.COL_DEPOSIT_REFUND_ORDER_CREATE_DATE) String createdAt) {
            id.getClass();
            createdAt.getClass();
            return new PageViewTrackingEvent(id, data, createdAt);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageViewTrackingEvent)) {
                return false;
            }
            PageViewTrackingEvent pageViewTrackingEvent = (PageViewTrackingEvent) obj;
            return Intrinsics.areEqual(this.id, pageViewTrackingEvent.id) && Intrinsics.areEqual(this.data, pageViewTrackingEvent.data) && Intrinsics.areEqual(this.createdAt, pageViewTrackingEvent.createdAt);
        }

        public final int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            TrackingUiEvent trackingUiEvent = this.data;
            return this.createdAt.hashCode() + ((iHashCode + (trackingUiEvent == null ? 0 : trackingUiEvent.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PageViewTrackingEvent(id=");
            sb.append(this.id);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(", createdAt=");
            return G$$ExternalSyntheticOutline0.m(sb, this.createdAt, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$Unknown;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "<init>", "()V", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Unknown implements TrackingEvent {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        public final int hashCode() {
            return -873345333;
        }

        public final String toString() {
            return "Unknown";
        }
    }
}
