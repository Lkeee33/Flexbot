package com.amazon.rabbit.android.accessinformation.accessdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.accessinformation.distance.DistanceThresholds;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.protocol.HTTP;

/* JADX INFO: compiled from: AccessModels.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u000b2\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint;", "", "distance", "", "<init>", "(I)V", "getDistance", "()I", HTTP.CONN_CLOSE, "Mid", "Far", "Companion", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Close;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Far;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Mid;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AccessDistanceFromAccessPoint {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int distance;

    /* JADX INFO: compiled from: AccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Close;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint;", "distance", "", "<init>", "(I)V", "getDistance", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Close extends AccessDistanceFromAccessPoint {
        public static final int $stable = 0;
        private final int distance;

        public Close(int i2) {
            super(i2, null);
            this.distance = i2;
        }

        public static /* synthetic */ Close copy$default(Close close, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = close.distance;
            }
            return close.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDistance() {
            return this.distance;
        }

        public final Close copy(int distance) {
            return new Close(distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Close) && this.distance == ((Close) other).distance;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.AccessDistanceFromAccessPoint
        public int getDistance() {
            return this.distance;
        }

        public int hashCode() {
            return Integer.hashCode(this.distance);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.distance, "Close(distance=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AccessModels.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Companion;", "", "<init>", "()V", "fromDistance", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint;", "distance", "", "thresholds", "Lcom/amazon/rabbit/android/accessinformation/distance/DistanceThresholds;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessDistanceFromAccessPoint fromDistance(int distance, DistanceThresholds thresholds) {
            Intrinsics.checkNotNullParameter(thresholds, "thresholds");
            if (distance <= thresholds.getClose()) {
                return new Close(distance);
            }
            return distance <= thresholds.getMid() ? new Mid(distance) : new Far(distance);
        }
    }

    /* JADX INFO: compiled from: AccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Far;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint;", "distance", "", "<init>", "(I)V", "getDistance", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Far extends AccessDistanceFromAccessPoint {
        public static final int $stable = 0;
        private final int distance;

        public Far(int i2) {
            super(i2, null);
            this.distance = i2;
        }

        public static /* synthetic */ Far copy$default(Far far, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = far.distance;
            }
            return far.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDistance() {
            return this.distance;
        }

        public final Far copy(int distance) {
            return new Far(distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Far) && this.distance == ((Far) other).distance;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.AccessDistanceFromAccessPoint
        public int getDistance() {
            return this.distance;
        }

        public int hashCode() {
            return Integer.hashCode(this.distance);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.distance, "Far(distance=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint$Mid;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessDistanceFromAccessPoint;", "distance", "", "<init>", "(I)V", "getDistance", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Mid extends AccessDistanceFromAccessPoint {
        public static final int $stable = 0;
        private final int distance;

        public Mid(int i2) {
            super(i2, null);
            this.distance = i2;
        }

        public static /* synthetic */ Mid copy$default(Mid mid, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = mid.distance;
            }
            return mid.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDistance() {
            return this.distance;
        }

        public final Mid copy(int distance) {
            return new Mid(distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Mid) && this.distance == ((Mid) other).distance;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.AccessDistanceFromAccessPoint
        public int getDistance() {
            return this.distance;
        }

        public int hashCode() {
            return Integer.hashCode(this.distance);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.distance, "Mid(distance=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private AccessDistanceFromAccessPoint(int i2) {
        this.distance = i2;
    }

    public /* synthetic */ AccessDistanceFromAccessPoint(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }

    public int getDistance() {
        return this.distance;
    }
}
