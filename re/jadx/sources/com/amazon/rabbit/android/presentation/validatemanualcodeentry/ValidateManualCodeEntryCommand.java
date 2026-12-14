package com.amazon.rabbit.android.presentation.validatemanualcodeentry;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryCommand$Complete;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ValidateManualCodeEntryCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryCommand;", "result", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryResult;", EzetapConstants.CODE, "", "<init>", "(Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryResult;Ljava/lang/String;)V", "getResult", "()Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryResult;", "getCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ValidateManualCodeEntryCommand {
        public static final int $stable = 0;
        private final String code;
        private final ValidateManualCodeEntryResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ValidateManualCodeEntryResult result, String code) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(code, "code");
            this.result = result;
            this.code = code;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ValidateManualCodeEntryResult validateManualCodeEntryResult, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                validateManualCodeEntryResult = complete.result;
            }
            if ((i2 & 2) != 0) {
                str = complete.code;
            }
            return complete.copy(validateManualCodeEntryResult, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ValidateManualCodeEntryResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final Complete copy(ValidateManualCodeEntryResult result, String code) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(code, "code");
            return new Complete(result, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return this.result == complete.result && Intrinsics.areEqual(this.code, complete.code);
        }

        public final String getCode() {
            return this.code;
        }

        public final ValidateManualCodeEntryResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.code.hashCode() + (this.result.hashCode() * 31);
        }

        public String toString() {
            return "Complete(result=" + this.result + ", code=" + this.code + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ValidateManualCodeEntryCommand() {
    }

    public /* synthetic */ ValidateManualCodeEntryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
