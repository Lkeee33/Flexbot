package com.amazon.rabbit.avd.presentation.scanid;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.avd.business.models.RecipientInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanIdInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand;", "", "<init>", "()V", "Complete", "Fail", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand$Complete;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand$Fail;", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanIdCommand {

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand$Complete;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand;", "result", "Lcom/amazon/rabbit/avd/business/models/RecipientInfo;", "<init>", "(Lcom/amazon/rabbit/avd/business/models/RecipientInfo;)V", "getResult", "()Lcom/amazon/rabbit/avd/business/models/RecipientInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ScanIdCommand {
        private final RecipientInfo result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(RecipientInfo result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, RecipientInfo recipientInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                recipientInfo = complete.result;
            }
            return complete.copy(recipientInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecipientInfo getResult() {
            return this.result;
        }

        public final Complete copy(RecipientInfo result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final RecipientInfo getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand$Fail;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdCommand;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Fail extends ScanIdCommand {
        public static final Fail INSTANCE = new Fail();

        private Fail() {
            super(null);
        }
    }

    private ScanIdCommand() {
    }

    public /* synthetic */ ScanIdCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
