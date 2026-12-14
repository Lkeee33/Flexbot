package com.amazon.rabbit.android.presentation.scan.spoo;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpooVerifyBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyOutput;", "", "scannedScannableIds", "", "", "exceptionMarkedScannableIds", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getScannedScannableIds", "()Ljava/util/Set;", "getExceptionMarkedScannableIds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpooVerifyOutput {
    public static final int $stable = 8;
    private final Set<String> exceptionMarkedScannableIds;
    private final Set<String> scannedScannableIds;

    public SpooVerifyOutput(Set<String> scannedScannableIds, Set<String> exceptionMarkedScannableIds) {
        Intrinsics.checkNotNullParameter(scannedScannableIds, "scannedScannableIds");
        Intrinsics.checkNotNullParameter(exceptionMarkedScannableIds, "exceptionMarkedScannableIds");
        this.scannedScannableIds = scannedScannableIds;
        this.exceptionMarkedScannableIds = exceptionMarkedScannableIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpooVerifyOutput copy$default(SpooVerifyOutput spooVerifyOutput, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = spooVerifyOutput.scannedScannableIds;
        }
        if ((i2 & 2) != 0) {
            set2 = spooVerifyOutput.exceptionMarkedScannableIds;
        }
        return spooVerifyOutput.copy(set, set2);
    }

    public final Set<String> component1() {
        return this.scannedScannableIds;
    }

    public final Set<String> component2() {
        return this.exceptionMarkedScannableIds;
    }

    public final SpooVerifyOutput copy(Set<String> scannedScannableIds, Set<String> exceptionMarkedScannableIds) {
        Intrinsics.checkNotNullParameter(scannedScannableIds, "scannedScannableIds");
        Intrinsics.checkNotNullParameter(exceptionMarkedScannableIds, "exceptionMarkedScannableIds");
        return new SpooVerifyOutput(scannedScannableIds, exceptionMarkedScannableIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpooVerifyOutput)) {
            return false;
        }
        SpooVerifyOutput spooVerifyOutput = (SpooVerifyOutput) other;
        return Intrinsics.areEqual(this.scannedScannableIds, spooVerifyOutput.scannedScannableIds) && Intrinsics.areEqual(this.exceptionMarkedScannableIds, spooVerifyOutput.exceptionMarkedScannableIds);
    }

    public final Set<String> getExceptionMarkedScannableIds() {
        return this.exceptionMarkedScannableIds;
    }

    public final Set<String> getScannedScannableIds() {
        return this.scannedScannableIds;
    }

    public int hashCode() {
        return this.exceptionMarkedScannableIds.hashCode() + (this.scannedScannableIds.hashCode() * 31);
    }

    public String toString() {
        return "SpooVerifyOutput(scannedScannableIds=" + this.scannedScannableIds + ", exceptionMarkedScannableIds=" + this.exceptionMarkedScannableIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
