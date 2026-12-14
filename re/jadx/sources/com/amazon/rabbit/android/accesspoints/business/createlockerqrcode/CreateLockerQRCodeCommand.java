package com.amazon.rabbit.android.accesspoints.business.createlockerqrcode;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateLockerQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/createlockerqrcode/CreateLockerQRCodeCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/accesspoints/business/createlockerqrcode/CreateLockerQRCodeCommand$Complete;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CreateLockerQRCodeCommand {

    /* JADX INFO: compiled from: CreateLockerQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/createlockerqrcode/CreateLockerQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/createlockerqrcode/CreateLockerQRCodeCommand;", "qrCodes", "", "", "<init>", "(Ljava/util/List;)V", "getQrCodes$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends CreateLockerQRCodeCommand {
        private final List<String> qrCodes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(List<String> qrCodes) {
            super(null);
            Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
            this.qrCodes = qrCodes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Complete copy$default(Complete complete, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = complete.qrCodes;
            }
            return complete.copy(list);
        }

        public final List<String> component1$RabbitAndroidAccessPoints_release() {
            return this.qrCodes;
        }

        public final Complete copy(List<String> qrCodes) {
            Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
            return new Complete(qrCodes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.qrCodes, ((Complete) other).qrCodes);
        }

        public final List<String> getQrCodes$RabbitAndroidAccessPoints_release() {
            return this.qrCodes;
        }

        public int hashCode() {
            return this.qrCodes.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Complete(qrCodes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.qrCodes);
        }
    }

    private CreateLockerQRCodeCommand() {
    }

    public /* synthetic */ CreateLockerQRCodeCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
