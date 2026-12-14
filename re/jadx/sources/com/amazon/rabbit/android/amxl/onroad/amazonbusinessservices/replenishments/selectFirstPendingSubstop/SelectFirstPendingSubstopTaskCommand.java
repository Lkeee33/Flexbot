package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.selectFirstPendingSubstop;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFirstPendingSubstopTaskInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand;", "", "<init>", "()V", "Error", "Complete", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand$Complete;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand$Error;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectFirstPendingSubstopTaskCommand {

    /* JADX INFO: compiled from: SelectFirstPendingSubstopTaskInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand$Complete;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand;", "result", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskResult;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskResult;)V", "getResult$RabbitAMXLOnroad_Kotlin_release", "()Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskResult;", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends SelectFirstPendingSubstopTaskCommand {
        private final SelectFirstPendingSubstopTaskResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(SelectFirstPendingSubstopTaskResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, SelectFirstPendingSubstopTaskResult selectFirstPendingSubstopTaskResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectFirstPendingSubstopTaskResult = complete.result;
            }
            return complete.copy(selectFirstPendingSubstopTaskResult);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final SelectFirstPendingSubstopTaskResult getResult() {
            return this.result;
        }

        public final Complete copy(SelectFirstPendingSubstopTaskResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final SelectFirstPendingSubstopTaskResult getResult$RabbitAMXLOnroad_Kotlin_release() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectFirstPendingSubstopTaskInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand$Error;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/selectFirstPendingSubstop/SelectFirstPendingSubstopTaskCommand;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends SelectFirstPendingSubstopTaskCommand {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public final String getMessage$RabbitAMXLOnroad_Kotlin_release() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Error(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SelectFirstPendingSubstopTaskCommand() {
    }

    public /* synthetic */ SelectFirstPendingSubstopTaskCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
