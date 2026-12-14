package com.amazon.rabbit.dvic.kmp.impl.metrics;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.metrics.RabbitEventMetrics;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.facebook.infer.annotation.ThreadConfined;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DvicMetricEvent.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0004\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;", "", "<init>", "()V", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "vin", "getVin", "inspectionType", "getInspectionType", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "PhotoType", "PhotoProcessingOperation", "Inspection", "Photo", "Upload", ThreadConfined.UI, "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DvicMetricEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DvicMetricEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;", "<init>", "()V", "Started", GuidanceActions.COMPLETED, "Restarting", "Completing", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Completed;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Completing;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Restarting;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Started;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Inspection extends DvicMetricEvent {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Completed;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection;", "sessionId", "", "vin", "inspectionType", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Completed extends Inspection {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String sessionId;
            private final String vin;

            public Completed(String str, String str2, String str3, ErrorDetails errorDetails) {
                super(null);
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.error = errorDetails;
            }

            public /* synthetic */ Completed(String str, String str2, String str3, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ Completed copy$default(Completed completed, String str, String str2, String str3, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = completed.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = completed.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = completed.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    errorDetails = completed.error;
                }
                return completed.copy(str, str2, str3, errorDetails);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final Completed copy(String sessionId, String vin, String inspectionType, ErrorDetails error) {
                return new Completed(sessionId, vin, inspectionType, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Completed)) {
                    return false;
                }
                Completed completed = (Completed) other;
                return Intrinsics.areEqual(this.sessionId, completed.sessionId) && Intrinsics.areEqual(this.vin, completed.vin) && Intrinsics.areEqual(this.inspectionType, completed.inspectionType) && Intrinsics.areEqual(this.error, completed.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode3 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Completed(sessionId=", str, ", vin=", str2, ", inspectionType=");
                sbM.append(str3);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0085\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\tHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Completing;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection;", "sessionId", "", "vin", "inspectionType", "statusFlags", "", "checklistItemsCount", "", "flaggedByUserCount", "scannedByAviCount", "flaggedByAviCount", "flaggedByUserAviCount", "protocolPhotosCount", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIIIIILcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getStatusFlags", "()Ljava/util/List;", "getChecklistItemsCount", "()I", "getFlaggedByUserCount", "getScannedByAviCount", "getFlaggedByAviCount", "getFlaggedByUserAviCount", "getProtocolPhotosCount", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Completing extends Inspection {
            public static final int $stable = 8;
            private final int checklistItemsCount;
            private final ErrorDetails error;
            private final int flaggedByAviCount;
            private final int flaggedByUserAviCount;
            private final int flaggedByUserCount;
            private final String inspectionType;
            private final int protocolPhotosCount;
            private final int scannedByAviCount;
            private final String sessionId;
            private final List<String> statusFlags;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Completing(String str, String str2, String str3, List<String> statusFlags, int i2, int i3, int i4, int i5, int i6, int i7, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(statusFlags, "statusFlags");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.statusFlags = statusFlags;
                this.checklistItemsCount = i2;
                this.flaggedByUserCount = i3;
                this.scannedByAviCount = i4;
                this.flaggedByAviCount = i5;
                this.flaggedByUserAviCount = i6;
                this.protocolPhotosCount = i7;
                this.error = errorDetails;
            }

            public /* synthetic */ Completing(String str, String str2, String str3, List list, int i2, int i3, int i4, int i5, int i6, int i7, ErrorDetails errorDetails, int i8, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, list, i2, i3, (i8 & 64) != 0 ? 0 : i4, (i8 & 128) != 0 ? 0 : i5, (i8 & 256) != 0 ? 0 : i6, (i8 & 512) != 0 ? 0 : i7, (i8 & 1024) != 0 ? null : errorDetails);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Completing copy$default(Completing completing, String str, String str2, String str3, List list, int i2, int i3, int i4, int i5, int i6, int i7, ErrorDetails errorDetails, int i8, Object obj) {
                if ((i8 & 1) != 0) {
                    str = completing.sessionId;
                }
                if ((i8 & 2) != 0) {
                    str2 = completing.vin;
                }
                if ((i8 & 4) != 0) {
                    str3 = completing.inspectionType;
                }
                if ((i8 & 8) != 0) {
                    list = completing.statusFlags;
                }
                if ((i8 & 16) != 0) {
                    i2 = completing.checklistItemsCount;
                }
                if ((i8 & 32) != 0) {
                    i3 = completing.flaggedByUserCount;
                }
                if ((i8 & 64) != 0) {
                    i4 = completing.scannedByAviCount;
                }
                if ((i8 & 128) != 0) {
                    i5 = completing.flaggedByAviCount;
                }
                if ((i8 & 256) != 0) {
                    i6 = completing.flaggedByUserAviCount;
                }
                if ((i8 & 512) != 0) {
                    i7 = completing.protocolPhotosCount;
                }
                if ((i8 & 1024) != 0) {
                    errorDetails = completing.error;
                }
                int i9 = i7;
                ErrorDetails errorDetails2 = errorDetails;
                int i10 = i5;
                int i11 = i6;
                int i12 = i3;
                int i13 = i4;
                int i14 = i2;
                String str4 = str3;
                return completing.copy(str, str2, str4, list, i14, i12, i13, i10, i11, i9, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final int getProtocolPhotosCount() {
                return this.protocolPhotosCount;
            }

            /* JADX INFO: renamed from: component11, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            public final List<String> component4() {
                return this.statusFlags;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final int getChecklistItemsCount() {
                return this.checklistItemsCount;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getFlaggedByUserCount() {
                return this.flaggedByUserCount;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final int getScannedByAviCount() {
                return this.scannedByAviCount;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final int getFlaggedByAviCount() {
                return this.flaggedByAviCount;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final int getFlaggedByUserAviCount() {
                return this.flaggedByUserAviCount;
            }

            public final Completing copy(String sessionId, String vin, String inspectionType, List<String> statusFlags, int checklistItemsCount, int flaggedByUserCount, int scannedByAviCount, int flaggedByAviCount, int flaggedByUserAviCount, int protocolPhotosCount, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(statusFlags, "statusFlags");
                return new Completing(sessionId, vin, inspectionType, statusFlags, checklistItemsCount, flaggedByUserCount, scannedByAviCount, flaggedByAviCount, flaggedByUserAviCount, protocolPhotosCount, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Completing)) {
                    return false;
                }
                Completing completing = (Completing) other;
                return Intrinsics.areEqual(this.sessionId, completing.sessionId) && Intrinsics.areEqual(this.vin, completing.vin) && Intrinsics.areEqual(this.inspectionType, completing.inspectionType) && Intrinsics.areEqual(this.statusFlags, completing.statusFlags) && this.checklistItemsCount == completing.checklistItemsCount && this.flaggedByUserCount == completing.flaggedByUserCount && this.scannedByAviCount == completing.scannedByAviCount && this.flaggedByAviCount == completing.flaggedByAviCount && this.flaggedByUserAviCount == completing.flaggedByUserAviCount && this.protocolPhotosCount == completing.protocolPhotosCount && Intrinsics.areEqual(this.error, completing.error);
            }

            public final int getChecklistItemsCount() {
                return this.checklistItemsCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            public final int getFlaggedByAviCount() {
                return this.flaggedByAviCount;
            }

            public final int getFlaggedByUserAviCount() {
                return this.flaggedByUserAviCount;
            }

            public final int getFlaggedByUserCount() {
                return this.flaggedByUserCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            public final int getProtocolPhotosCount() {
                return this.protocolPhotosCount;
            }

            public final int getScannedByAviCount() {
                return this.scannedByAviCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            public final List<String> getStatusFlags() {
                return this.statusFlags;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = F$$ExternalSyntheticOutline0.m(this.protocolPhotosCount, F$$ExternalSyntheticOutline0.m(this.flaggedByUserAviCount, F$$ExternalSyntheticOutline0.m(this.flaggedByAviCount, F$$ExternalSyntheticOutline0.m(this.scannedByAviCount, F$$ExternalSyntheticOutline0.m(this.flaggedByUserCount, F$$ExternalSyntheticOutline0.m(this.checklistItemsCount, B$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.statusFlags), 31), 31), 31), 31), 31), 31);
                ErrorDetails errorDetails = this.error;
                return iM + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                List<String> list = this.statusFlags;
                int i2 = this.checklistItemsCount;
                int i3 = this.flaggedByUserCount;
                int i4 = this.scannedByAviCount;
                int i5 = this.flaggedByAviCount;
                int i6 = this.flaggedByUserAviCount;
                int i7 = this.protocolPhotosCount;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Completing(sessionId=", str, ", vin=", str2, ", inspectionType=");
                D$$ExternalSyntheticOutline1.m(str3, ", statusFlags=", ", checklistItemsCount=", sbM, list);
                MetricSchema$$ExternalSyntheticOutline1.m(i2, i3, ", flaggedByUserCount=", ", scannedByAviCount=", sbM);
                MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", flaggedByAviCount=", ", flaggedByUserAviCount=", sbM);
                MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", protocolPhotosCount=", ", error=", sbM);
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Restarting;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection;", "sessionId", "", "vin", "inspectionType", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Restarting extends Inspection {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String sessionId;
            private final String vin;

            public Restarting(String str, String str2, String str3, ErrorDetails errorDetails) {
                super(null);
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.error = errorDetails;
            }

            public /* synthetic */ Restarting(String str, String str2, String str3, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ Restarting copy$default(Restarting restarting, String str, String str2, String str3, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = restarting.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = restarting.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = restarting.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    errorDetails = restarting.error;
                }
                return restarting.copy(str, str2, str3, errorDetails);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final Restarting copy(String sessionId, String vin, String inspectionType, ErrorDetails error) {
                return new Restarting(sessionId, vin, inspectionType, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Restarting)) {
                    return false;
                }
                Restarting restarting = (Restarting) other;
                return Intrinsics.areEqual(this.sessionId, restarting.sessionId) && Intrinsics.areEqual(this.vin, restarting.vin) && Intrinsics.areEqual(this.inspectionType, restarting.inspectionType) && Intrinsics.areEqual(this.error, restarting.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode3 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Restarting(sessionId=", str, ", vin=", str2, ", inspectionType=");
                sbM.append(str3);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0085\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\tHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection$Started;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Inspection;", "sessionId", "", "vin", "inspectionType", "statusFlags", "", "checklistItemsCount", "", "flaggedByUserCount", "scannedByAviCount", "flaggedByAviCount", "flaggedByUserAviCount", "protocolPhotosCount", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIIIIILcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getStatusFlags", "()Ljava/util/List;", "getChecklistItemsCount", "()I", "getFlaggedByUserCount", "getScannedByAviCount", "getFlaggedByAviCount", "getFlaggedByUserAviCount", "getProtocolPhotosCount", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Started extends Inspection {
            public static final int $stable = 8;
            private final int checklistItemsCount;
            private final ErrorDetails error;
            private final int flaggedByAviCount;
            private final int flaggedByUserAviCount;
            private final int flaggedByUserCount;
            private final String inspectionType;
            private final int protocolPhotosCount;
            private final int scannedByAviCount;
            private final String sessionId;
            private final List<String> statusFlags;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Started(String str, String str2, String str3, List<String> statusFlags, int i2, int i3, int i4, int i5, int i6, int i7, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(statusFlags, "statusFlags");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.statusFlags = statusFlags;
                this.checklistItemsCount = i2;
                this.flaggedByUserCount = i3;
                this.scannedByAviCount = i4;
                this.flaggedByAviCount = i5;
                this.flaggedByUserAviCount = i6;
                this.protocolPhotosCount = i7;
                this.error = errorDetails;
            }

            public /* synthetic */ Started(String str, String str2, String str3, List list, int i2, int i3, int i4, int i5, int i6, int i7, ErrorDetails errorDetails, int i8, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, list, i2, i3, (i8 & 64) != 0 ? 0 : i4, (i8 & 128) != 0 ? 0 : i5, (i8 & 256) != 0 ? 0 : i6, (i8 & 512) != 0 ? 0 : i7, (i8 & 1024) != 0 ? null : errorDetails);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Started copy$default(Started started, String str, String str2, String str3, List list, int i2, int i3, int i4, int i5, int i6, int i7, ErrorDetails errorDetails, int i8, Object obj) {
                if ((i8 & 1) != 0) {
                    str = started.sessionId;
                }
                if ((i8 & 2) != 0) {
                    str2 = started.vin;
                }
                if ((i8 & 4) != 0) {
                    str3 = started.inspectionType;
                }
                if ((i8 & 8) != 0) {
                    list = started.statusFlags;
                }
                if ((i8 & 16) != 0) {
                    i2 = started.checklistItemsCount;
                }
                if ((i8 & 32) != 0) {
                    i3 = started.flaggedByUserCount;
                }
                if ((i8 & 64) != 0) {
                    i4 = started.scannedByAviCount;
                }
                if ((i8 & 128) != 0) {
                    i5 = started.flaggedByAviCount;
                }
                if ((i8 & 256) != 0) {
                    i6 = started.flaggedByUserAviCount;
                }
                if ((i8 & 512) != 0) {
                    i7 = started.protocolPhotosCount;
                }
                if ((i8 & 1024) != 0) {
                    errorDetails = started.error;
                }
                int i9 = i7;
                ErrorDetails errorDetails2 = errorDetails;
                int i10 = i5;
                int i11 = i6;
                int i12 = i3;
                int i13 = i4;
                int i14 = i2;
                String str4 = str3;
                return started.copy(str, str2, str4, list, i14, i12, i13, i10, i11, i9, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final int getProtocolPhotosCount() {
                return this.protocolPhotosCount;
            }

            /* JADX INFO: renamed from: component11, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            public final List<String> component4() {
                return this.statusFlags;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final int getChecklistItemsCount() {
                return this.checklistItemsCount;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getFlaggedByUserCount() {
                return this.flaggedByUserCount;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final int getScannedByAviCount() {
                return this.scannedByAviCount;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final int getFlaggedByAviCount() {
                return this.flaggedByAviCount;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final int getFlaggedByUserAviCount() {
                return this.flaggedByUserAviCount;
            }

            public final Started copy(String sessionId, String vin, String inspectionType, List<String> statusFlags, int checklistItemsCount, int flaggedByUserCount, int scannedByAviCount, int flaggedByAviCount, int flaggedByUserAviCount, int protocolPhotosCount, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(statusFlags, "statusFlags");
                return new Started(sessionId, vin, inspectionType, statusFlags, checklistItemsCount, flaggedByUserCount, scannedByAviCount, flaggedByAviCount, flaggedByUserAviCount, protocolPhotosCount, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Started)) {
                    return false;
                }
                Started started = (Started) other;
                return Intrinsics.areEqual(this.sessionId, started.sessionId) && Intrinsics.areEqual(this.vin, started.vin) && Intrinsics.areEqual(this.inspectionType, started.inspectionType) && Intrinsics.areEqual(this.statusFlags, started.statusFlags) && this.checklistItemsCount == started.checklistItemsCount && this.flaggedByUserCount == started.flaggedByUserCount && this.scannedByAviCount == started.scannedByAviCount && this.flaggedByAviCount == started.flaggedByAviCount && this.flaggedByUserAviCount == started.flaggedByUserAviCount && this.protocolPhotosCount == started.protocolPhotosCount && Intrinsics.areEqual(this.error, started.error);
            }

            public final int getChecklistItemsCount() {
                return this.checklistItemsCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            public final int getFlaggedByAviCount() {
                return this.flaggedByAviCount;
            }

            public final int getFlaggedByUserAviCount() {
                return this.flaggedByUserAviCount;
            }

            public final int getFlaggedByUserCount() {
                return this.flaggedByUserCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            public final int getProtocolPhotosCount() {
                return this.protocolPhotosCount;
            }

            public final int getScannedByAviCount() {
                return this.scannedByAviCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            public final List<String> getStatusFlags() {
                return this.statusFlags;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = F$$ExternalSyntheticOutline0.m(this.protocolPhotosCount, F$$ExternalSyntheticOutline0.m(this.flaggedByUserAviCount, F$$ExternalSyntheticOutline0.m(this.flaggedByAviCount, F$$ExternalSyntheticOutline0.m(this.scannedByAviCount, F$$ExternalSyntheticOutline0.m(this.flaggedByUserCount, F$$ExternalSyntheticOutline0.m(this.checklistItemsCount, B$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.statusFlags), 31), 31), 31), 31), 31), 31);
                ErrorDetails errorDetails = this.error;
                return iM + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                List<String> list = this.statusFlags;
                int i2 = this.checklistItemsCount;
                int i3 = this.flaggedByUserCount;
                int i4 = this.scannedByAviCount;
                int i5 = this.flaggedByAviCount;
                int i6 = this.flaggedByUserAviCount;
                int i7 = this.protocolPhotosCount;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Started(sessionId=", str, ", vin=", str2, ", inspectionType=");
                D$$ExternalSyntheticOutline1.m(str3, ", statusFlags=", ", checklistItemsCount=", sbM, list);
                MetricSchema$$ExternalSyntheticOutline1.m(i2, i3, ", flaggedByUserCount=", ", scannedByAviCount=", sbM);
                MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", flaggedByAviCount=", ", flaggedByUserAviCount=", sbM);
                MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", protocolPhotosCount=", ", error=", sbM);
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        private Inspection() {
            super(null);
        }

        public /* synthetic */ Inspection(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DvicMetricEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;", "<init>", "()V", "photoId", "", "getPhotoId", "()Ljava/lang/String;", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "ViewOpened", "ViewClosed", "CameraInitialized", "Captured", "Processed", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$CameraInitialized;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$Captured;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$Processed;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$ViewClosed;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$ViewOpened;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Photo extends DvicMetricEvent {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$CameraInitialized;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "sessionId", "", "vin", "inspectionType", "photoId", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoId", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CameraInitialized extends Photo {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String photoId;
            private final PhotoType photoType;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CameraInitialized(String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.photoId = str4;
                this.photoType = photoType;
                this.error = errorDetails;
            }

            public /* synthetic */ CameraInitialized(String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, photoType, (i2 & 32) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ CameraInitialized copy$default(CameraInitialized cameraInitialized, String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = cameraInitialized.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = cameraInitialized.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = cameraInitialized.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    str4 = cameraInitialized.photoId;
                }
                if ((i2 & 16) != 0) {
                    photoType = cameraInitialized.photoType;
                }
                if ((i2 & 32) != 0) {
                    errorDetails = cameraInitialized.error;
                }
                PhotoType photoType2 = photoType;
                ErrorDetails errorDetails2 = errorDetails;
                return cameraInitialized.copy(str, str2, str3, str4, photoType2, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final CameraInitialized copy(String sessionId, String vin, String inspectionType, String photoId, PhotoType photoType, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                return new CameraInitialized(sessionId, vin, inspectionType, photoId, photoType, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CameraInitialized)) {
                    return false;
                }
                CameraInitialized cameraInitialized = (CameraInitialized) other;
                return Intrinsics.areEqual(this.sessionId, cameraInitialized.sessionId) && Intrinsics.areEqual(this.vin, cameraInitialized.vin) && Intrinsics.areEqual(this.inspectionType, cameraInitialized.inspectionType) && Intrinsics.areEqual(this.photoId, cameraInitialized.photoId) && this.photoType == cameraInitialized.photoType && Intrinsics.areEqual(this.error, cameraInitialized.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public String getPhotoId() {
                return this.photoId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public PhotoType getPhotoType() {
                return this.photoType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.photoId;
                int iHashCode4 = (this.photoType.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode4 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.photoId;
                PhotoType photoType = this.photoType;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CameraInitialized(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoId=", str4, ", photoType=");
                sbM.append(photoType);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$Captured;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "sessionId", "", "vin", "inspectionType", "photoId", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoId", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Captured extends Photo {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String photoId;
            private final PhotoType photoType;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Captured(String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.photoId = str4;
                this.photoType = photoType;
                this.error = errorDetails;
            }

            public /* synthetic */ Captured(String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, photoType, (i2 & 32) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ Captured copy$default(Captured captured, String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = captured.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = captured.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = captured.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    str4 = captured.photoId;
                }
                if ((i2 & 16) != 0) {
                    photoType = captured.photoType;
                }
                if ((i2 & 32) != 0) {
                    errorDetails = captured.error;
                }
                PhotoType photoType2 = photoType;
                ErrorDetails errorDetails2 = errorDetails;
                return captured.copy(str, str2, str3, str4, photoType2, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final Captured copy(String sessionId, String vin, String inspectionType, String photoId, PhotoType photoType, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                return new Captured(sessionId, vin, inspectionType, photoId, photoType, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Captured)) {
                    return false;
                }
                Captured captured = (Captured) other;
                return Intrinsics.areEqual(this.sessionId, captured.sessionId) && Intrinsics.areEqual(this.vin, captured.vin) && Intrinsics.areEqual(this.inspectionType, captured.inspectionType) && Intrinsics.areEqual(this.photoId, captured.photoId) && this.photoType == captured.photoType && Intrinsics.areEqual(this.error, captured.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public String getPhotoId() {
                return this.photoId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public PhotoType getPhotoType() {
                return this.photoType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.photoId;
                int iHashCode4 = (this.photoType.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode4 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.photoId;
                PhotoType photoType = this.photoType;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Captured(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoId=", str4, ", photoType=");
                sbM.append(photoType);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003J|\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0083\u0004J\n\u00105\u001a\u00020\nHÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$Processed;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "sessionId", "", "vin", "inspectionType", "photoId", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "fileSizeBytes", "", "operation", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoProcessingOperation;", "retryCount", MadsConstants.DURATION_MS, "", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;ILcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoProcessingOperation;ILjava/lang/Long;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoId", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getFileSizeBytes", "()I", "getOperation", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoProcessingOperation;", "getRetryCount", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;ILcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoProcessingOperation;ILjava/lang/Long;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$Processed;", "equals", "", "other", "", "hashCode", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Processed extends Photo {
            public static final int $stable = 0;
            private final Long durationMs;
            private final ErrorDetails error;
            private final int fileSizeBytes;
            private final String inspectionType;
            private final PhotoProcessingOperation operation;
            private final String photoId;
            private final PhotoType photoType;
            private final int retryCount;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Processed(String str, String str2, String str3, String photoId, PhotoType photoType, int i2, PhotoProcessingOperation operation, int i3, Long l2, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                Intrinsics.checkNotNullParameter(operation, "operation");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.photoId = photoId;
                this.photoType = photoType;
                this.fileSizeBytes = i2;
                this.operation = operation;
                this.retryCount = i3;
                this.durationMs = l2;
                this.error = errorDetails;
            }

            public /* synthetic */ Processed(String str, String str2, String str3, String str4, PhotoType photoType, int i2, PhotoProcessingOperation photoProcessingOperation, int i3, Long l2, ErrorDetails errorDetails, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, photoType, i2, photoProcessingOperation, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? null : l2, (i4 & 512) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ Processed copy$default(Processed processed, String str, String str2, String str3, String str4, PhotoType photoType, int i2, PhotoProcessingOperation photoProcessingOperation, int i3, Long l2, ErrorDetails errorDetails, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    str = processed.sessionId;
                }
                if ((i4 & 2) != 0) {
                    str2 = processed.vin;
                }
                if ((i4 & 4) != 0) {
                    str3 = processed.inspectionType;
                }
                if ((i4 & 8) != 0) {
                    str4 = processed.photoId;
                }
                if ((i4 & 16) != 0) {
                    photoType = processed.photoType;
                }
                if ((i4 & 32) != 0) {
                    i2 = processed.fileSizeBytes;
                }
                if ((i4 & 64) != 0) {
                    photoProcessingOperation = processed.operation;
                }
                if ((i4 & 128) != 0) {
                    i3 = processed.retryCount;
                }
                if ((i4 & 256) != 0) {
                    l2 = processed.durationMs;
                }
                if ((i4 & 512) != 0) {
                    errorDetails = processed.error;
                }
                Long l3 = l2;
                ErrorDetails errorDetails2 = errorDetails;
                PhotoProcessingOperation photoProcessingOperation2 = photoProcessingOperation;
                int i5 = i3;
                PhotoType photoType2 = photoType;
                int i6 = i2;
                return processed.copy(str, str2, str3, str4, photoType2, i6, photoProcessingOperation2, i5, l3, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getFileSizeBytes() {
                return this.fileSizeBytes;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final PhotoProcessingOperation getOperation() {
                return this.operation;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final int getRetryCount() {
                return this.retryCount;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final Long getDurationMs() {
                return this.durationMs;
            }

            public final Processed copy(String sessionId, String vin, String inspectionType, String photoId, PhotoType photoType, int fileSizeBytes, PhotoProcessingOperation operation, int retryCount, Long durationMs, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                Intrinsics.checkNotNullParameter(operation, "operation");
                return new Processed(sessionId, vin, inspectionType, photoId, photoType, fileSizeBytes, operation, retryCount, durationMs, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Processed)) {
                    return false;
                }
                Processed processed = (Processed) other;
                return Intrinsics.areEqual(this.sessionId, processed.sessionId) && Intrinsics.areEqual(this.vin, processed.vin) && Intrinsics.areEqual(this.inspectionType, processed.inspectionType) && Intrinsics.areEqual(this.photoId, processed.photoId) && this.photoType == processed.photoType && this.fileSizeBytes == processed.fileSizeBytes && this.operation == processed.operation && this.retryCount == processed.retryCount && Intrinsics.areEqual(this.durationMs, processed.durationMs) && Intrinsics.areEqual(this.error, processed.error);
            }

            public final Long getDurationMs() {
                return this.durationMs;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            public final int getFileSizeBytes() {
                return this.fileSizeBytes;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            public final PhotoProcessingOperation getOperation() {
                return this.operation;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public String getPhotoId() {
                return this.photoId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public PhotoType getPhotoType() {
                return this.photoType;
            }

            public final int getRetryCount() {
                return this.retryCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = F$$ExternalSyntheticOutline0.m(this.retryCount, (this.operation.hashCode() + F$$ExternalSyntheticOutline0.m(this.fileSizeBytes, (this.photoType.hashCode() + c$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.photoId)) * 31, 31)) * 31, 31);
                Long l2 = this.durationMs;
                int iHashCode3 = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode3 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.photoId;
                PhotoType photoType = this.photoType;
                int i2 = this.fileSizeBytes;
                PhotoProcessingOperation photoProcessingOperation = this.operation;
                int i3 = this.retryCount;
                Long l2 = this.durationMs;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Processed(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoId=", str4, ", photoType=");
                sbM.append(photoType);
                sbM.append(", fileSizeBytes=");
                sbM.append(i2);
                sbM.append(", operation=");
                sbM.append(photoProcessingOperation);
                sbM.append(", retryCount=");
                sbM.append(i3);
                sbM.append(", durationMs=");
                sbM.append(l2);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$ViewClosed;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "sessionId", "", "vin", "inspectionType", "photoId", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "reasonCode", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoId", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getReasonCode", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ViewClosed extends Photo {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String photoId;
            private final PhotoType photoType;
            private final String reasonCode;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewClosed(String str, String str2, String str3, String str4, PhotoType photoType, String reasonCode, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.photoId = str4;
                this.photoType = photoType;
                this.reasonCode = reasonCode;
                this.error = errorDetails;
            }

            public /* synthetic */ ViewClosed(String str, String str2, String str3, String str4, PhotoType photoType, String str5, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, photoType, str5, (i2 & 64) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ ViewClosed copy$default(ViewClosed viewClosed, String str, String str2, String str3, String str4, PhotoType photoType, String str5, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = viewClosed.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = viewClosed.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = viewClosed.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    str4 = viewClosed.photoId;
                }
                if ((i2 & 16) != 0) {
                    photoType = viewClosed.photoType;
                }
                if ((i2 & 32) != 0) {
                    str5 = viewClosed.reasonCode;
                }
                if ((i2 & 64) != 0) {
                    errorDetails = viewClosed.error;
                }
                String str6 = str5;
                ErrorDetails errorDetails2 = errorDetails;
                PhotoType photoType2 = photoType;
                String str7 = str3;
                return viewClosed.copy(str, str2, str7, str4, photoType2, str6, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getReasonCode() {
                return this.reasonCode;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final ViewClosed copy(String sessionId, String vin, String inspectionType, String photoId, PhotoType photoType, String reasonCode, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
                return new ViewClosed(sessionId, vin, inspectionType, photoId, photoType, reasonCode, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ViewClosed)) {
                    return false;
                }
                ViewClosed viewClosed = (ViewClosed) other;
                return Intrinsics.areEqual(this.sessionId, viewClosed.sessionId) && Intrinsics.areEqual(this.vin, viewClosed.vin) && Intrinsics.areEqual(this.inspectionType, viewClosed.inspectionType) && Intrinsics.areEqual(this.photoId, viewClosed.photoId) && this.photoType == viewClosed.photoType && Intrinsics.areEqual(this.reasonCode, viewClosed.reasonCode) && Intrinsics.areEqual(this.error, viewClosed.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public String getPhotoId() {
                return this.photoId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public PhotoType getPhotoType() {
                return this.photoType;
            }

            public final String getReasonCode() {
                return this.reasonCode;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.photoId;
                int iM = c$$ExternalSyntheticOutline0.m((this.photoType.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31, 31, this.reasonCode);
                ErrorDetails errorDetails = this.error;
                return iM + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.photoId;
                PhotoType photoType = this.photoType;
                String str5 = this.reasonCode;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ViewClosed(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoId=", str4, ", photoType=");
                sbM.append(photoType);
                sbM.append(", reasonCode=");
                sbM.append(str5);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo$ViewOpened;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Photo;", "sessionId", "", "vin", "inspectionType", "photoId", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoId", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ViewOpened extends Photo {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String photoId;
            private final PhotoType photoType;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewOpened(String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.photoId = str4;
                this.photoType = photoType;
                this.error = errorDetails;
            }

            public /* synthetic */ ViewOpened(String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, photoType, (i2 & 32) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ ViewOpened copy$default(ViewOpened viewOpened, String str, String str2, String str3, String str4, PhotoType photoType, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = viewOpened.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = viewOpened.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = viewOpened.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    str4 = viewOpened.photoId;
                }
                if ((i2 & 16) != 0) {
                    photoType = viewOpened.photoType;
                }
                if ((i2 & 32) != 0) {
                    errorDetails = viewOpened.error;
                }
                PhotoType photoType2 = photoType;
                ErrorDetails errorDetails2 = errorDetails;
                return viewOpened.copy(str, str2, str3, str4, photoType2, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final ViewOpened copy(String sessionId, String vin, String inspectionType, String photoId, PhotoType photoType, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                return new ViewOpened(sessionId, vin, inspectionType, photoId, photoType, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ViewOpened)) {
                    return false;
                }
                ViewOpened viewOpened = (ViewOpened) other;
                return Intrinsics.areEqual(this.sessionId, viewOpened.sessionId) && Intrinsics.areEqual(this.vin, viewOpened.vin) && Intrinsics.areEqual(this.inspectionType, viewOpened.inspectionType) && Intrinsics.areEqual(this.photoId, viewOpened.photoId) && this.photoType == viewOpened.photoType && Intrinsics.areEqual(this.error, viewOpened.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public String getPhotoId() {
                return this.photoId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent.Photo
            public PhotoType getPhotoType() {
                return this.photoType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.photoId;
                int iHashCode4 = (this.photoType.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode4 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.photoId;
                PhotoType photoType = this.photoType;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ViewOpened(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoId=", str4, ", photoType=");
                sbM.append(photoType);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        private Photo() {
            super(null);
        }

        public /* synthetic */ Photo(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract String getPhotoId();

        public abstract PhotoType getPhotoType();
    }

    /* JADX INFO: compiled from: DvicMetricEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoProcessingOperation;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Compressed", "Saved", "Uploaded", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PhotoProcessingOperation {
        Compressed("PhotoCompressed"),
        Saved("PhotoSaved"),
        Uploaded("PhotoUploaded");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        PhotoProcessingOperation(String str) {
            this.value = str;
        }

        public static EnumEntries<PhotoProcessingOperation> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: DvicMetricEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ChecklistItem", RabbitEventMetrics.PHOTO_TYPE_PROTOCOL, "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PhotoType {
        ChecklistItem(RabbitEventMetrics.PHOTO_TYPE_CHECKLIST_ITEM),
        ProtocolPhoto(RabbitEventMetrics.PHOTO_TYPE_PROTOCOL);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        PhotoType(String str) {
            this.value = str;
        }

        public static EnumEntries<PhotoType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: DvicMetricEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;", "<init>", "()V", "ElementInteraction", "FeatureAdoption", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI$ElementInteraction;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI$FeatureAdoption;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UI extends DvicMetricEvent {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI$ElementInteraction;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI;", "sessionId", "", "vin", "inspectionType", "elementId", "additionalData", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getElementId", "getAdditionalData", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ElementInteraction extends UI {
            public static final int $stable = 0;
            private final String additionalData;
            private final String elementId;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ElementInteraction(String str, String str2, String str3, String elementId, String str4, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(elementId, "elementId");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.elementId = elementId;
                this.additionalData = str4;
                this.error = errorDetails;
            }

            public /* synthetic */ ElementInteraction(String str, String str2, String str3, String str4, String str5, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ ElementInteraction copy$default(ElementInteraction elementInteraction, String str, String str2, String str3, String str4, String str5, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = elementInteraction.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = elementInteraction.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = elementInteraction.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    str4 = elementInteraction.elementId;
                }
                if ((i2 & 16) != 0) {
                    str5 = elementInteraction.additionalData;
                }
                if ((i2 & 32) != 0) {
                    errorDetails = elementInteraction.error;
                }
                String str6 = str5;
                ErrorDetails errorDetails2 = errorDetails;
                return elementInteraction.copy(str, str2, str3, str4, str6, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getElementId() {
                return this.elementId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getAdditionalData() {
                return this.additionalData;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final ElementInteraction copy(String sessionId, String vin, String inspectionType, String elementId, String additionalData, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(elementId, "elementId");
                return new ElementInteraction(sessionId, vin, inspectionType, elementId, additionalData, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ElementInteraction)) {
                    return false;
                }
                ElementInteraction elementInteraction = (ElementInteraction) other;
                return Intrinsics.areEqual(this.sessionId, elementInteraction.sessionId) && Intrinsics.areEqual(this.vin, elementInteraction.vin) && Intrinsics.areEqual(this.inspectionType, elementInteraction.inspectionType) && Intrinsics.areEqual(this.elementId, elementInteraction.elementId) && Intrinsics.areEqual(this.additionalData, elementInteraction.additionalData) && Intrinsics.areEqual(this.error, elementInteraction.error);
            }

            public final String getAdditionalData() {
                return this.additionalData;
            }

            public final String getElementId() {
                return this.elementId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.elementId);
                String str4 = this.additionalData;
                int iHashCode3 = (iM + (str4 == null ? 0 : str4.hashCode())) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode3 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.elementId;
                String str5 = this.additionalData;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ElementInteraction(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", elementId=", str4, ", additionalData=");
                sbM.append(str5);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI$FeatureAdoption;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$UI;", "sessionId", "", "vin", "inspectionType", "featureType", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getFeatureType", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FeatureAdoption extends UI {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String featureType;
            private final String inspectionType;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FeatureAdoption(String str, String str2, String str3, String featureType, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(featureType, "featureType");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.featureType = featureType;
                this.error = errorDetails;
            }

            public /* synthetic */ FeatureAdoption(String str, String str2, String str3, String str4, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, (i2 & 16) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ FeatureAdoption copy$default(FeatureAdoption featureAdoption, String str, String str2, String str3, String str4, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = featureAdoption.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = featureAdoption.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = featureAdoption.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    str4 = featureAdoption.featureType;
                }
                if ((i2 & 16) != 0) {
                    errorDetails = featureAdoption.error;
                }
                ErrorDetails errorDetails2 = errorDetails;
                String str5 = str3;
                return featureAdoption.copy(str, str2, str5, str4, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getFeatureType() {
                return this.featureType;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final FeatureAdoption copy(String sessionId, String vin, String inspectionType, String featureType, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(featureType, "featureType");
                return new FeatureAdoption(sessionId, vin, inspectionType, featureType, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeatureAdoption)) {
                    return false;
                }
                FeatureAdoption featureAdoption = (FeatureAdoption) other;
                return Intrinsics.areEqual(this.sessionId, featureAdoption.sessionId) && Intrinsics.areEqual(this.vin, featureAdoption.vin) && Intrinsics.areEqual(this.inspectionType, featureAdoption.inspectionType) && Intrinsics.areEqual(this.featureType, featureAdoption.featureType) && Intrinsics.areEqual(this.error, featureAdoption.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            public final String getFeatureType() {
                return this.featureType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.featureType);
                ErrorDetails errorDetails = this.error;
                return iM + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                String str4 = this.featureType;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FeatureAdoption(sessionId=", str, ", vin=", str2, ", inspectionType=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", featureType=", str4, ", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        private UI() {
            super(null);
        }

        public /* synthetic */ UI(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DvicMetricEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;", "<init>", "()V", "PhotosCommitted", "PhotosCommittedByType", "PresignedUrlRequested", "BatchCompleted", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$BatchCompleted;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PhotosCommitted;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PhotosCommittedByType;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PresignedUrlRequested;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Upload extends DvicMetricEvent {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$BatchCompleted;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload;", "sessionId", "", "vin", "inspectionType", MadsConstants.DURATION_MS, "", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$BatchCompleted;", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class BatchCompleted extends Upload {
            public static final int $stable = 0;
            private final Long durationMs;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String sessionId;
            private final String vin;

            public BatchCompleted(String str, String str2, String str3, Long l2, ErrorDetails errorDetails) {
                super(null);
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.durationMs = l2;
                this.error = errorDetails;
            }

            public /* synthetic */ BatchCompleted(String str, String str2, String str3, Long l2, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ BatchCompleted copy$default(BatchCompleted batchCompleted, String str, String str2, String str3, Long l2, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = batchCompleted.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = batchCompleted.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = batchCompleted.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    l2 = batchCompleted.durationMs;
                }
                if ((i2 & 16) != 0) {
                    errorDetails = batchCompleted.error;
                }
                ErrorDetails errorDetails2 = errorDetails;
                String str4 = str3;
                return batchCompleted.copy(str, str2, str4, l2, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Long getDurationMs() {
                return this.durationMs;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final BatchCompleted copy(String sessionId, String vin, String inspectionType, Long durationMs, ErrorDetails error) {
                return new BatchCompleted(sessionId, vin, inspectionType, durationMs, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BatchCompleted)) {
                    return false;
                }
                BatchCompleted batchCompleted = (BatchCompleted) other;
                return Intrinsics.areEqual(this.sessionId, batchCompleted.sessionId) && Intrinsics.areEqual(this.vin, batchCompleted.vin) && Intrinsics.areEqual(this.inspectionType, batchCompleted.inspectionType) && Intrinsics.areEqual(this.durationMs, batchCompleted.durationMs) && Intrinsics.areEqual(this.error, batchCompleted.error);
            }

            public final Long getDurationMs() {
                return this.durationMs;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Long l2 = this.durationMs;
                int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode4 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                Long l2 = this.durationMs;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BatchCompleted(sessionId=", str, ", vin=", str2, ", inspectionType=");
                sbM.append(str3);
                sbM.append(", durationMs=");
                sbM.append(l2);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PhotosCommitted;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload;", "sessionId", "", "vin", "inspectionType", "totalCount", "", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getTotalCount", "()I", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PhotosCommitted extends Upload {
            public static final int $stable = 0;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String sessionId;
            private final int totalCount;
            private final String vin;

            public PhotosCommitted(String str, String str2, String str3, int i2, ErrorDetails errorDetails) {
                super(null);
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.totalCount = i2;
                this.error = errorDetails;
            }

            public /* synthetic */ PhotosCommitted(String str, String str2, String str3, int i2, ErrorDetails errorDetails, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, i2, (i3 & 16) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ PhotosCommitted copy$default(PhotosCommitted photosCommitted, String str, String str2, String str3, int i2, ErrorDetails errorDetails, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = photosCommitted.sessionId;
                }
                if ((i3 & 2) != 0) {
                    str2 = photosCommitted.vin;
                }
                if ((i3 & 4) != 0) {
                    str3 = photosCommitted.inspectionType;
                }
                if ((i3 & 8) != 0) {
                    i2 = photosCommitted.totalCount;
                }
                if ((i3 & 16) != 0) {
                    errorDetails = photosCommitted.error;
                }
                ErrorDetails errorDetails2 = errorDetails;
                String str4 = str3;
                return photosCommitted.copy(str, str2, str4, i2, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getTotalCount() {
                return this.totalCount;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final PhotosCommitted copy(String sessionId, String vin, String inspectionType, int totalCount, ErrorDetails error) {
                return new PhotosCommitted(sessionId, vin, inspectionType, totalCount, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PhotosCommitted)) {
                    return false;
                }
                PhotosCommitted photosCommitted = (PhotosCommitted) other;
                return Intrinsics.areEqual(this.sessionId, photosCommitted.sessionId) && Intrinsics.areEqual(this.vin, photosCommitted.vin) && Intrinsics.areEqual(this.inspectionType, photosCommitted.inspectionType) && this.totalCount == photosCommitted.totalCount && Intrinsics.areEqual(this.error, photosCommitted.error);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            public final int getTotalCount() {
                return this.totalCount;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = F$$ExternalSyntheticOutline0.m(this.totalCount, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
                ErrorDetails errorDetails = this.error;
                return iM + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                int i2 = this.totalCount;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhotosCommitted(sessionId=", str, ", vin=", str2, ", inspectionType=");
                F$$ExternalSyntheticOutline3.m(i2, str3, ", totalCount=", ", error=", sbM);
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PhotosCommittedByType;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload;", "sessionId", "", "vin", "inspectionType", "photoType", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "count", "", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;ILcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoType", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$PhotoType;", "getCount", "()I", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PhotosCommittedByType extends Upload {
            public static final int $stable = 0;
            private final int count;
            private final ErrorDetails error;
            private final String inspectionType;
            private final PhotoType photoType;
            private final String sessionId;
            private final String vin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PhotosCommittedByType(String str, String str2, String str3, PhotoType photoType, int i2, ErrorDetails errorDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.photoType = photoType;
                this.count = i2;
                this.error = errorDetails;
            }

            public /* synthetic */ PhotosCommittedByType(String str, String str2, String str3, PhotoType photoType, int i2, ErrorDetails errorDetails, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, photoType, i2, (i3 & 32) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ PhotosCommittedByType copy$default(PhotosCommittedByType photosCommittedByType, String str, String str2, String str3, PhotoType photoType, int i2, ErrorDetails errorDetails, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = photosCommittedByType.sessionId;
                }
                if ((i3 & 2) != 0) {
                    str2 = photosCommittedByType.vin;
                }
                if ((i3 & 4) != 0) {
                    str3 = photosCommittedByType.inspectionType;
                }
                if ((i3 & 8) != 0) {
                    photoType = photosCommittedByType.photoType;
                }
                if ((i3 & 16) != 0) {
                    i2 = photosCommittedByType.count;
                }
                if ((i3 & 32) != 0) {
                    errorDetails = photosCommittedByType.error;
                }
                int i4 = i2;
                ErrorDetails errorDetails2 = errorDetails;
                return photosCommittedByType.copy(str, str2, str3, photoType, i4, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final PhotosCommittedByType copy(String sessionId, String vin, String inspectionType, PhotoType photoType, int count, ErrorDetails error) {
                Intrinsics.checkNotNullParameter(photoType, "photoType");
                return new PhotosCommittedByType(sessionId, vin, inspectionType, photoType, count, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PhotosCommittedByType)) {
                    return false;
                }
                PhotosCommittedByType photosCommittedByType = (PhotosCommittedByType) other;
                return Intrinsics.areEqual(this.sessionId, photosCommittedByType.sessionId) && Intrinsics.areEqual(this.vin, photosCommittedByType.vin) && Intrinsics.areEqual(this.inspectionType, photosCommittedByType.inspectionType) && this.photoType == photosCommittedByType.photoType && this.count == photosCommittedByType.count && Intrinsics.areEqual(this.error, photosCommittedByType.error);
            }

            public final int getCount() {
                return this.count;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            public final PhotoType getPhotoType() {
                return this.photoType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iM = F$$ExternalSyntheticOutline0.m(this.count, (this.photoType.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31);
                ErrorDetails errorDetails = this.error;
                return iM + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                PhotoType photoType = this.photoType;
                int i2 = this.count;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhotosCommittedByType(sessionId=", str, ", vin=", str2, ", inspectionType=");
                sbM.append(str3);
                sbM.append(", photoType=");
                sbM.append(photoType);
                sbM.append(", count=");
                sbM.append(i2);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: DvicMetricEvent.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PresignedUrlRequested;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload;", "sessionId", "", "vin", "inspectionType", MadsConstants.DURATION_MS, "", "error", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)V", "getSessionId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getError", "()Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/rabbit/dvic/kmp/impl/metrics/ErrorDetails;)Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent$Upload$PresignedUrlRequested;", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PresignedUrlRequested extends Upload {
            public static final int $stable = 0;
            private final Long durationMs;
            private final ErrorDetails error;
            private final String inspectionType;
            private final String sessionId;
            private final String vin;

            public PresignedUrlRequested(String str, String str2, String str3, Long l2, ErrorDetails errorDetails) {
                super(null);
                this.sessionId = str;
                this.vin = str2;
                this.inspectionType = str3;
                this.durationMs = l2;
                this.error = errorDetails;
            }

            public /* synthetic */ PresignedUrlRequested(String str, String str2, String str3, Long l2, ErrorDetails errorDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? null : errorDetails);
            }

            public static /* synthetic */ PresignedUrlRequested copy$default(PresignedUrlRequested presignedUrlRequested, String str, String str2, String str3, Long l2, ErrorDetails errorDetails, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = presignedUrlRequested.sessionId;
                }
                if ((i2 & 2) != 0) {
                    str2 = presignedUrlRequested.vin;
                }
                if ((i2 & 4) != 0) {
                    str3 = presignedUrlRequested.inspectionType;
                }
                if ((i2 & 8) != 0) {
                    l2 = presignedUrlRequested.durationMs;
                }
                if ((i2 & 16) != 0) {
                    errorDetails = presignedUrlRequested.error;
                }
                ErrorDetails errorDetails2 = errorDetails;
                String str4 = str3;
                return presignedUrlRequested.copy(str, str2, str4, l2, errorDetails2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getInspectionType() {
                return this.inspectionType;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Long getDurationMs() {
                return this.durationMs;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ErrorDetails getError() {
                return this.error;
            }

            public final PresignedUrlRequested copy(String sessionId, String vin, String inspectionType, Long durationMs, ErrorDetails error) {
                return new PresignedUrlRequested(sessionId, vin, inspectionType, durationMs, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PresignedUrlRequested)) {
                    return false;
                }
                PresignedUrlRequested presignedUrlRequested = (PresignedUrlRequested) other;
                return Intrinsics.areEqual(this.sessionId, presignedUrlRequested.sessionId) && Intrinsics.areEqual(this.vin, presignedUrlRequested.vin) && Intrinsics.areEqual(this.inspectionType, presignedUrlRequested.inspectionType) && Intrinsics.areEqual(this.durationMs, presignedUrlRequested.durationMs) && Intrinsics.areEqual(this.error, presignedUrlRequested.error);
            }

            public final Long getDurationMs() {
                return this.durationMs;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public ErrorDetails getError() {
                return this.error;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getInspectionType() {
                return this.inspectionType;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getSessionId() {
                return this.sessionId;
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.DvicMetricEvent
            public String getVin() {
                return this.vin;
            }

            public int hashCode() {
                String str = this.sessionId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.vin;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.inspectionType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Long l2 = this.durationMs;
                int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
                ErrorDetails errorDetails = this.error;
                return iHashCode4 + (errorDetails != null ? errorDetails.hashCode() : 0);
            }

            public String toString() {
                String str = this.sessionId;
                String str2 = this.vin;
                String str3 = this.inspectionType;
                Long l2 = this.durationMs;
                ErrorDetails errorDetails = this.error;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PresignedUrlRequested(sessionId=", str, ", vin=", str2, ", inspectionType=");
                sbM.append(str3);
                sbM.append(", durationMs=");
                sbM.append(l2);
                sbM.append(", error=");
                sbM.append(errorDetails);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        private Upload() {
            super(null);
        }

        public /* synthetic */ Upload(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private DvicMetricEvent() {
    }

    public /* synthetic */ DvicMetricEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract ErrorDetails getError();

    public abstract String getInspectionType();

    public abstract String getSessionId();

    public abstract String getVin();
}
