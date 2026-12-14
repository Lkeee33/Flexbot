package com.amazon.rabbit.android.reusablephotocomponent.capturephoto.confirmphoto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand;", "", "<init>", "()V", "Complete", "Failed", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand$Complete;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand$Failed;", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConfirmPhotoOnDeliveryCommand {

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand$Complete;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand;", "result", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoResult;", "<init>", "(Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoResult;)V", "getResult$RabbitReusablePhotoComponent_Kotlin_release", "()Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoResult;", "component1", "component1$RabbitReusablePhotoComponent_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ConfirmPhotoOnDeliveryCommand {
        private final ConfirmPhotoResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ConfirmPhotoResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ConfirmPhotoResult confirmPhotoResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                confirmPhotoResult = complete.result;
            }
            return complete.copy(confirmPhotoResult);
        }

        /* JADX INFO: renamed from: component1$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
        public final ConfirmPhotoResult getResult() {
            return this.result;
        }

        public final Complete copy(ConfirmPhotoResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ConfirmPhotoResult getResult$RabbitReusablePhotoComponent_Kotlin_release() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ConfirmPhotoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand$Failed;", "Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/confirmphoto/ConfirmPhotoOnDeliveryCommand;", "<init>", "()V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Failed extends ConfirmPhotoOnDeliveryCommand {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super(null);
        }
    }

    private ConfirmPhotoOnDeliveryCommand() {
    }

    public /* synthetic */ ConfirmPhotoOnDeliveryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
