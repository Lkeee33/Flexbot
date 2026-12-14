package com.amazon.rabbit.android.securedelivery.performreturnsproximitycheck;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.caverock.androidsvg.SVGParser;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformReturnsProximityCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState;", "", "<init>", "()V", "InProgress", "ProximityCheckInRange", "Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState$ProximityCheckInRange;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformReturnsProximityCheckViewState {

    /* JADX INFO: compiled from: PerformReturnsProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState;", "title", "", "status", ExtendedNewsfeedRow.BODY, SVGParser.XML_STYLESHEET_ATTR_MEDIA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getStatus", "getBody", "getMedia", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InProgress extends PerformReturnsProximityCheckViewState {
        private final String body;
        private final String media;
        private final String status;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InProgress(String title, String status, String body, String media) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(media, "media");
            this.title = title;
            this.status = status;
            this.body = body;
            this.media = media;
        }

        public static /* synthetic */ InProgress copy$default(InProgress inProgress, String str, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inProgress.title;
            }
            if ((i2 & 2) != 0) {
                str2 = inProgress.status;
            }
            if ((i2 & 4) != 0) {
                str3 = inProgress.body;
            }
            if ((i2 & 8) != 0) {
                str4 = inProgress.media;
            }
            return inProgress.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMedia() {
            return this.media;
        }

        public final InProgress copy(String title, String status, String body, String media) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(media, "media");
            return new InProgress(title, status, body, media);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) other;
            return Intrinsics.areEqual(this.title, inProgress.title) && Intrinsics.areEqual(this.status, inProgress.status) && Intrinsics.areEqual(this.body, inProgress.body) && Intrinsics.areEqual(this.media, inProgress.media);
        }

        public final String getBody() {
            return this.body;
        }

        public final String getMedia() {
            return this.media;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.media.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.status), 31, this.body);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.status;
            return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("InProgress(title=", str, ", status=", str2, ", body="), this.body, ", media=", this.media, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PerformReturnsProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState$ProximityCheckInRange;", "Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProximityCheckInRange extends PerformReturnsProximityCheckViewState {
        public static final ProximityCheckInRange INSTANCE = new ProximityCheckInRange();

        private ProximityCheckInRange() {
            super(null);
        }
    }

    private PerformReturnsProximityCheckViewState() {
    }

    public /* synthetic */ PerformReturnsProximityCheckViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
