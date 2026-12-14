package com.amazon.rabbit.android.scanner.id;

import a.F$$ExternalSyntheticOutline2;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scandit.datacapture.id.data.CapturedId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdScannerListener.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Rejected", "Failed", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType$Failed;", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType$Rejected;", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType$Success;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IdScanResultType {

    /* JADX INFO: compiled from: IdScannerListener.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScanResultType$Failed;", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed extends IdScanResultType {
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = failed.throwable;
            }
            return failed.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Failed copy(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new Failed(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.throwable, ((Failed) other).throwable);
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        public String toString() {
            return F$$ExternalSyntheticOutline2.m("Failed(throwable=", this.throwable, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: IdScannerListener.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScanResultType$Rejected;", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;", "id", "Lcom/scandit/datacapture/id/data/CapturedId;", "<init>", "(Lcom/scandit/datacapture/id/data/CapturedId;)V", "getId", "()Lcom/scandit/datacapture/id/data/CapturedId;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Rejected extends IdScanResultType {
        private final CapturedId id;

        public Rejected(CapturedId capturedId) {
            super(null);
            this.id = capturedId;
        }

        public static /* synthetic */ Rejected copy$default(Rejected rejected, CapturedId capturedId, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                capturedId = rejected.id;
            }
            return rejected.copy(capturedId);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CapturedId getId() {
            return this.id;
        }

        public final Rejected copy(CapturedId id) {
            return new Rejected(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rejected) && Intrinsics.areEqual(this.id, ((Rejected) other).id);
        }

        public final CapturedId getId() {
            return this.id;
        }

        public int hashCode() {
            CapturedId capturedId = this.id;
            if (capturedId == null) {
                return 0;
            }
            return capturedId.hashCode();
        }

        public String toString() {
            return "Rejected(id=" + this.id + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IdScannerListener.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScanResultType$Success;", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;", "id", "Lcom/scandit/datacapture/id/data/CapturedId;", "<init>", "(Lcom/scandit/datacapture/id/data/CapturedId;)V", "getId", "()Lcom/scandit/datacapture/id/data/CapturedId;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends IdScanResultType {
        private final CapturedId id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(CapturedId id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ Success copy$default(Success success, CapturedId capturedId, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                capturedId = success.id;
            }
            return success.copy(capturedId);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CapturedId getId() {
            return this.id;
        }

        public final Success copy(CapturedId id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Success(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.id, ((Success) other).id);
        }

        public final CapturedId getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Success(id=" + this.id + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private IdScanResultType() {
    }

    public /* synthetic */ IdScanResultType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
