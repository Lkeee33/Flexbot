package com.withpersona.sdk2.inquiry.jpmynumber;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcScanResult.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult;", "Landroid/os/Parcelable;", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult$Failure;", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult$Success;", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JpMyNumberNfcScanResult implements Parcelable {

    /* JADX INFO: compiled from: JpMyNumberNfcScanResult.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult$Failure;", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult;", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failure extends JpMyNumberNfcScanResult {
        public static final Parcelable.Creator<Failure> CREATOR = new Creator();
        public final JpMyNumberNfcScanError error;
        public final String nonce;
        public final JpMyNumberNfcOperation operation;

        /* JADX INFO: compiled from: JpMyNumberNfcScanResult.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Failure> {
            @Override // android.os.Parcelable.Creator
            public final Failure createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Failure(JpMyNumberNfcOperation.valueOf(parcel.readString()), parcel.readString(), (JpMyNumberNfcScanError) parcel.readParcelable(Failure.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            public final Failure[] newArray(int i2) {
                return new Failure[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(JpMyNumberNfcOperation operation, String str, JpMyNumberNfcScanError error) {
            super(0);
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(error, "error");
            this.operation = operation;
            this.nonce = str;
            this.error = error;
        }

        public static Failure copy$default(Failure failure, JpMyNumberNfcOperation operation, String str, JpMyNumberNfcScanError error, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                operation = failure.operation;
            }
            if ((i2 & 2) != 0) {
                str = failure.nonce;
            }
            if ((i2 & 4) != 0) {
                error = failure.error;
            }
            failure.getClass();
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(operation, str, error);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) obj;
            return this.operation == failure.operation && Intrinsics.areEqual(this.nonce, failure.nonce) && Intrinsics.areEqual(this.error, failure.error);
        }

        @Override // com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcScanResult
        public final String getNonce() {
            return this.nonce;
        }

        @Override // com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcScanResult
        public final JpMyNumberNfcOperation getOperation() {
            return this.operation;
        }

        public final int hashCode() {
            int iHashCode = this.operation.hashCode() * 31;
            String str = this.nonce;
            return this.error.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "Failure(operation=" + this.operation + ", nonce=" + this.nonce + ", error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.operation.name());
            dest.writeString(this.nonce);
            dest.writeParcelable(this.error, i2);
        }
    }

    /* JADX INFO: compiled from: JpMyNumberNfcScanResult.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult$Success;", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcScanResult;", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Success extends JpMyNumberNfcScanResult {
        public static final Parcelable.Creator<Success> CREATOR = new Creator();
        public final JpMyNumberNfcScanData data;
        public final String nonce;
        public final JpMyNumberNfcOperation operation;

        /* JADX INFO: compiled from: JpMyNumberNfcScanResult.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Success> {
            @Override // android.os.Parcelable.Creator
            public final Success createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Success(JpMyNumberNfcOperation.valueOf(parcel.readString()), parcel.readString(), (JpMyNumberNfcScanData) parcel.readParcelable(Success.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            public final Success[] newArray(int i2) {
                return new Success[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(JpMyNumberNfcOperation operation, String str, JpMyNumberNfcScanData data) {
            super(0);
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(data, "data");
            this.operation = operation;
            this.nonce = str;
            this.data = data;
        }

        public static Success copy$default(Success success, JpMyNumberNfcOperation operation, String str, JpMyNumberNfcScanData data, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                operation = success.operation;
            }
            if ((i2 & 2) != 0) {
                str = success.nonce;
            }
            if ((i2 & 4) != 0) {
                data = success.data;
            }
            success.getClass();
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success(operation, str, data);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return this.operation == success.operation && Intrinsics.areEqual(this.nonce, success.nonce) && Intrinsics.areEqual(this.data, success.data);
        }

        @Override // com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcScanResult
        public final String getNonce() {
            return this.nonce;
        }

        @Override // com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcScanResult
        public final JpMyNumberNfcOperation getOperation() {
            return this.operation;
        }

        public final int hashCode() {
            int iHashCode = this.operation.hashCode() * 31;
            String str = this.nonce;
            return this.data.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "Success(operation=" + this.operation + ", nonce=" + this.nonce + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.operation.name());
            dest.writeString(this.nonce);
            dest.writeParcelable(this.data, i2);
        }
    }

    private JpMyNumberNfcScanResult() {
    }

    public /* synthetic */ JpMyNumberNfcScanResult(int i2) {
        this();
    }

    public abstract String getNonce();

    public abstract JpMyNumberNfcOperation getOperation();
}
