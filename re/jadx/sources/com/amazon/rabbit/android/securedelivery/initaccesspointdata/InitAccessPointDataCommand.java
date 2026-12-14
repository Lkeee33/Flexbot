package com.amazon.rabbit.android.securedelivery.initaccesspointdata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitAccessPointDataInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand;", "", "<init>", "()V", "Complete", "ReportNoDeviceAttributes", "ReportUnsupportedAccessType", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand$Complete;", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand$ReportNoDeviceAttributes;", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand$ReportUnsupportedAccessType;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InitAccessPointDataCommand {

    /* JADX INFO: compiled from: InitAccessPointDataInteractor.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand$Complete;", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand;", "accessPointData", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/AccessPointData;", "deliveryData", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;", "metricValues", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/AccessPointData;Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;)V", "getAccessPointData", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/AccessPointData;", "getDeliveryData", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;", "getMetricValues", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends InitAccessPointDataCommand {
        private final AccessPointData accessPointData;
        private final DeliveryData deliveryData;
        private final MetricValues metricValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(AccessPointData accessPointData, DeliveryData deliveryData, MetricValues metricValues) {
            super(null);
            Intrinsics.checkNotNullParameter(accessPointData, "accessPointData");
            Intrinsics.checkNotNullParameter(deliveryData, "deliveryData");
            Intrinsics.checkNotNullParameter(metricValues, "metricValues");
            this.accessPointData = accessPointData;
            this.deliveryData = deliveryData;
            this.metricValues = metricValues;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, AccessPointData accessPointData, DeliveryData deliveryData, MetricValues metricValues, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                accessPointData = complete.accessPointData;
            }
            if ((i2 & 2) != 0) {
                deliveryData = complete.deliveryData;
            }
            if ((i2 & 4) != 0) {
                metricValues = complete.metricValues;
            }
            return complete.copy(accessPointData, deliveryData, metricValues);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessPointData getAccessPointData() {
            return this.accessPointData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DeliveryData getDeliveryData() {
            return this.deliveryData;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MetricValues getMetricValues() {
            return this.metricValues;
        }

        public final Complete copy(AccessPointData accessPointData, DeliveryData deliveryData, MetricValues metricValues) {
            Intrinsics.checkNotNullParameter(accessPointData, "accessPointData");
            Intrinsics.checkNotNullParameter(deliveryData, "deliveryData");
            Intrinsics.checkNotNullParameter(metricValues, "metricValues");
            return new Complete(accessPointData, deliveryData, metricValues);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return Intrinsics.areEqual(this.accessPointData, complete.accessPointData) && Intrinsics.areEqual(this.deliveryData, complete.deliveryData) && Intrinsics.areEqual(this.metricValues, complete.metricValues);
        }

        public final AccessPointData getAccessPointData() {
            return this.accessPointData;
        }

        public final DeliveryData getDeliveryData() {
            return this.deliveryData;
        }

        public final MetricValues getMetricValues() {
            return this.metricValues;
        }

        public int hashCode() {
            return this.metricValues.hashCode() + ((this.deliveryData.hashCode() + (this.accessPointData.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "Complete(accessPointData=" + this.accessPointData + ", deliveryData=" + this.deliveryData + ", metricValues=" + this.metricValues + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: InitAccessPointDataInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand$ReportNoDeviceAttributes;", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand;", "deliveryData", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;", "metricValues", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;)V", "getDeliveryData$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;", "getMetricValues$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReportNoDeviceAttributes extends InitAccessPointDataCommand {
        private final DeliveryData deliveryData;
        private final MetricValues metricValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReportNoDeviceAttributes(DeliveryData deliveryData, MetricValues metricValues) {
            super(null);
            Intrinsics.checkNotNullParameter(deliveryData, "deliveryData");
            Intrinsics.checkNotNullParameter(metricValues, "metricValues");
            this.deliveryData = deliveryData;
            this.metricValues = metricValues;
        }

        public /* synthetic */ ReportNoDeviceAttributes(DeliveryData deliveryData, MetricValues metricValues, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new DeliveryData("", "NOT_DETERMINED") : deliveryData, metricValues);
        }

        public static /* synthetic */ ReportNoDeviceAttributes copy$default(ReportNoDeviceAttributes reportNoDeviceAttributes, DeliveryData deliveryData, MetricValues metricValues, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                deliveryData = reportNoDeviceAttributes.deliveryData;
            }
            if ((i2 & 2) != 0) {
                metricValues = reportNoDeviceAttributes.metricValues;
            }
            return reportNoDeviceAttributes.copy(deliveryData, metricValues);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final DeliveryData getDeliveryData() {
            return this.deliveryData;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final MetricValues getMetricValues() {
            return this.metricValues;
        }

        public final ReportNoDeviceAttributes copy(DeliveryData deliveryData, MetricValues metricValues) {
            Intrinsics.checkNotNullParameter(deliveryData, "deliveryData");
            Intrinsics.checkNotNullParameter(metricValues, "metricValues");
            return new ReportNoDeviceAttributes(deliveryData, metricValues);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReportNoDeviceAttributes)) {
                return false;
            }
            ReportNoDeviceAttributes reportNoDeviceAttributes = (ReportNoDeviceAttributes) other;
            return Intrinsics.areEqual(this.deliveryData, reportNoDeviceAttributes.deliveryData) && Intrinsics.areEqual(this.metricValues, reportNoDeviceAttributes.metricValues);
        }

        public final DeliveryData getDeliveryData$RabbitAndroidSecureDelivery_release() {
            return this.deliveryData;
        }

        public final MetricValues getMetricValues$RabbitAndroidSecureDelivery_release() {
            return this.metricValues;
        }

        public int hashCode() {
            return this.metricValues.hashCode() + (this.deliveryData.hashCode() * 31);
        }

        public String toString() {
            return "ReportNoDeviceAttributes(deliveryData=" + this.deliveryData + ", metricValues=" + this.metricValues + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: InitAccessPointDataInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand$ReportUnsupportedAccessType;", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/InitAccessPointDataCommand;", "deliveryData", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;", "metricValues", "Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;)V", "getDeliveryData$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/DeliveryData;", "getMetricValues$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReportUnsupportedAccessType extends InitAccessPointDataCommand {
        private final DeliveryData deliveryData;
        private final MetricValues metricValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReportUnsupportedAccessType(DeliveryData deliveryData, MetricValues metricValues) {
            super(null);
            Intrinsics.checkNotNullParameter(deliveryData, "deliveryData");
            Intrinsics.checkNotNullParameter(metricValues, "metricValues");
            this.deliveryData = deliveryData;
            this.metricValues = metricValues;
        }

        public static /* synthetic */ ReportUnsupportedAccessType copy$default(ReportUnsupportedAccessType reportUnsupportedAccessType, DeliveryData deliveryData, MetricValues metricValues, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                deliveryData = reportUnsupportedAccessType.deliveryData;
            }
            if ((i2 & 2) != 0) {
                metricValues = reportUnsupportedAccessType.metricValues;
            }
            return reportUnsupportedAccessType.copy(deliveryData, metricValues);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final DeliveryData getDeliveryData() {
            return this.deliveryData;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final MetricValues getMetricValues() {
            return this.metricValues;
        }

        public final ReportUnsupportedAccessType copy(DeliveryData deliveryData, MetricValues metricValues) {
            Intrinsics.checkNotNullParameter(deliveryData, "deliveryData");
            Intrinsics.checkNotNullParameter(metricValues, "metricValues");
            return new ReportUnsupportedAccessType(deliveryData, metricValues);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReportUnsupportedAccessType)) {
                return false;
            }
            ReportUnsupportedAccessType reportUnsupportedAccessType = (ReportUnsupportedAccessType) other;
            return Intrinsics.areEqual(this.deliveryData, reportUnsupportedAccessType.deliveryData) && Intrinsics.areEqual(this.metricValues, reportUnsupportedAccessType.metricValues);
        }

        public final DeliveryData getDeliveryData$RabbitAndroidSecureDelivery_release() {
            return this.deliveryData;
        }

        public final MetricValues getMetricValues$RabbitAndroidSecureDelivery_release() {
            return this.metricValues;
        }

        public int hashCode() {
            return this.metricValues.hashCode() + (this.deliveryData.hashCode() * 31);
        }

        public String toString() {
            return "ReportUnsupportedAccessType(deliveryData=" + this.deliveryData + ", metricValues=" + this.metricValues + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private InitAccessPointDataCommand() {
    }

    public /* synthetic */ InitAccessPointDataCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
