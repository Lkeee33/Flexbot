package com.amazon.location.nativeinterfaces;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InferredLocationStreamStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus;", "", "<init>", "()V", "Inactive", "WaitingOnInputLocation", "Active", "Error", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$Active;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$Error;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$Inactive;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$WaitingOnInputLocation;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InferredLocationStreamStatus {

    /* JADX INFO: compiled from: InferredLocationStreamStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$Active;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Active extends InferredLocationStreamStatus {
        public static final Active INSTANCE = new Active();

        private Active() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Active);
        }

        public int hashCode() {
            return -1040207831;
        }

        public String toString() {
            return "ACTIVE";
        }
    }

    /* JADX INFO: compiled from: InferredLocationStreamStatus.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$Error;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus;", "error", "Lcom/amazon/location/nativeinterfaces/InferredLocationError;", "<init>", "(Lcom/amazon/location/nativeinterfaces/InferredLocationError;)V", "getError", "()Lcom/amazon/location/nativeinterfaces/InferredLocationError;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends InferredLocationStreamStatus {
        private final InferredLocationError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(InferredLocationError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, InferredLocationError inferredLocationError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inferredLocationError = error.error;
            }
            return error.copy(inferredLocationError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InferredLocationError getError() {
            return this.error;
        }

        public final Error copy(InferredLocationError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public final InferredLocationError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("ERROR: ", this.error.getMessage());
        }
    }

    /* JADX INFO: compiled from: InferredLocationStreamStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$Inactive;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Inactive extends InferredLocationStreamStatus {
        public static final Inactive INSTANCE = new Inactive();

        private Inactive() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Inactive);
        }

        public int hashCode() {
            return -1526673202;
        }

        public String toString() {
            return "INACTIVE";
        }
    }

    /* JADX INFO: compiled from: InferredLocationStreamStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus$WaitingOnInputLocation;", "Lcom/amazon/location/nativeinterfaces/InferredLocationStreamStatus;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WaitingOnInputLocation extends InferredLocationStreamStatus {
        public static final WaitingOnInputLocation INSTANCE = new WaitingOnInputLocation();

        private WaitingOnInputLocation() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof WaitingOnInputLocation);
        }

        public int hashCode() {
            return 339640086;
        }

        public String toString() {
            return "WAITING";
        }
    }

    private InferredLocationStreamStatus() {
    }

    public /* synthetic */ InferredLocationStreamStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
