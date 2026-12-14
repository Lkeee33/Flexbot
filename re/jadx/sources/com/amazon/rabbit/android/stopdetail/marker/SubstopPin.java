package com.amazon.rabbit.android.stopdetail.marker;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SubstopPinFactory.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin;", "", "<init>", "()V", "latitude", "", "getLatitude", "()D", "longitude", "getLongitude", GuidanceActions.COMPLETED, "Pending", "CurrentStopPending", "Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin$Completed;", "Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin$CurrentStopPending;", "Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin$Pending;", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SubstopPin {

    /* JADX INFO: compiled from: SubstopPinFactory.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin$Completed;", "Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin;", "latitude", "", "longitude", "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Completed extends SubstopPin {
        private final double latitude;
        private final double longitude;

        public Completed(double d2, double d3) {
            super(null);
            this.latitude = d2;
            this.longitude = d3;
        }

        public static /* synthetic */ Completed copy$default(Completed completed, double d2, double d3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                d2 = completed.latitude;
            }
            if ((i2 & 2) != 0) {
                d3 = completed.longitude;
            }
            return completed.copy(d2, d3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        public final Completed copy(double latitude, double longitude) {
            return new Completed(latitude, longitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Completed)) {
                return false;
            }
            Completed completed = (Completed) other;
            return Double.compare(this.latitude, completed.latitude) == 0 && Double.compare(this.longitude, completed.longitude) == 0;
        }

        @Override // com.amazon.rabbit.android.stopdetail.marker.SubstopPin
        public double getLatitude() {
            return this.latitude;
        }

        @Override // com.amazon.rabbit.android.stopdetail.marker.SubstopPin
        public double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return Double.hashCode(this.longitude) + (Double.hashCode(this.latitude) * 31);
        }

        public String toString() {
            double d2 = this.latitude;
            return zzbe$$ExternalSyntheticOutline0.m(BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Completed(latitude=", ", longitude="), this.longitude, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SubstopPinFactory.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin$CurrentStopPending;", "Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin;", "latitude", "", "longitude", "index", "", "<init>", "(DDI)V", "getLatitude", "()D", "getLongitude", "getIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CurrentStopPending extends SubstopPin {
        private final int index;
        private final double latitude;
        private final double longitude;

        public CurrentStopPending(double d2, double d3, int i2) {
            super(null);
            this.latitude = d2;
            this.longitude = d3;
            this.index = i2;
        }

        public static /* synthetic */ CurrentStopPending copy$default(CurrentStopPending currentStopPending, double d2, double d3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                d2 = currentStopPending.latitude;
            }
            double d4 = d2;
            if ((i3 & 2) != 0) {
                d3 = currentStopPending.longitude;
            }
            double d5 = d3;
            if ((i3 & 4) != 0) {
                i2 = currentStopPending.index;
            }
            return currentStopPending.copy(d4, d5, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final CurrentStopPending copy(double latitude, double longitude, int index) {
            return new CurrentStopPending(latitude, longitude, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentStopPending)) {
                return false;
            }
            CurrentStopPending currentStopPending = (CurrentStopPending) other;
            return Double.compare(this.latitude, currentStopPending.latitude) == 0 && Double.compare(this.longitude, currentStopPending.longitude) == 0 && this.index == currentStopPending.index;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.amazon.rabbit.android.stopdetail.marker.SubstopPin
        public double getLatitude() {
            return this.latitude;
        }

        @Override // com.amazon.rabbit.android.stopdetail.marker.SubstopPin
        public double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, Double.hashCode(this.latitude) * 31, 31);
        }

        public String toString() {
            double d2 = this.latitude;
            double d3 = this.longitude;
            int i2 = this.index;
            StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "CurrentStopPending(latitude=", ", longitude=");
            sbM.append(d3);
            sbM.append(", index=");
            sbM.append(i2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: SubstopPinFactory.kt */
    @Deprecated
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin$Pending;", "Lcom/amazon/rabbit/android/stopdetail/marker/SubstopPin;", "latitude", "", "longitude", "index", "", "<init>", "(DDI)V", "getLatitude", "()D", "getLongitude", "getIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Pending extends SubstopPin {
        private final int index;
        private final double latitude;
        private final double longitude;

        public Pending(double d2, double d3, int i2) {
            super(null);
            this.latitude = d2;
            this.longitude = d3;
            this.index = i2;
        }

        public static /* synthetic */ Pending copy$default(Pending pending, double d2, double d3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                d2 = pending.latitude;
            }
            double d4 = d2;
            if ((i3 & 2) != 0) {
                d3 = pending.longitude;
            }
            double d5 = d3;
            if ((i3 & 4) != 0) {
                i2 = pending.index;
            }
            return pending.copy(d4, d5, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final Pending copy(double latitude, double longitude, int index) {
            return new Pending(latitude, longitude, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) other;
            return Double.compare(this.latitude, pending.latitude) == 0 && Double.compare(this.longitude, pending.longitude) == 0 && this.index == pending.index;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.amazon.rabbit.android.stopdetail.marker.SubstopPin
        public double getLatitude() {
            return this.latitude;
        }

        @Override // com.amazon.rabbit.android.stopdetail.marker.SubstopPin
        public double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, Double.hashCode(this.latitude) * 31, 31);
        }

        public String toString() {
            double d2 = this.latitude;
            double d3 = this.longitude;
            int i2 = this.index;
            StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Pending(latitude=", ", longitude=");
            sbM.append(d3);
            sbM.append(", index=");
            sbM.append(i2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    private SubstopPin() {
    }

    public /* synthetic */ SubstopPin(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract double getLatitude();

    public abstract double getLongitude();
}
