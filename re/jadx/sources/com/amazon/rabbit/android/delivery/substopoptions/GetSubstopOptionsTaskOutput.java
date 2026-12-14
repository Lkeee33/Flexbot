package com.amazon.rabbit.android.delivery.substopoptions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetSubstopOptionsTask.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/delivery/substopoptions/GetSubstopOptionsTaskOutput;", "", "preferredOptions", "", "Lcom/amazon/rabbit/android/delivery/substopoptions/SubstopSuccessOptions;", "successOptions", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getPreferredOptions", "()Ljava/util/Set;", "getSuccessOptions", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetSubstopOptionsTaskOutput {
    private final Set<SubstopSuccessOptions> preferredOptions;
    private final Set<SubstopSuccessOptions> successOptions;

    public GetSubstopOptionsTaskOutput(Set<SubstopSuccessOptions> preferredOptions, Set<SubstopSuccessOptions> successOptions) {
        Intrinsics.checkNotNullParameter(preferredOptions, "preferredOptions");
        Intrinsics.checkNotNullParameter(successOptions, "successOptions");
        this.preferredOptions = preferredOptions;
        this.successOptions = successOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetSubstopOptionsTaskOutput copy$default(GetSubstopOptionsTaskOutput getSubstopOptionsTaskOutput, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = getSubstopOptionsTaskOutput.preferredOptions;
        }
        if ((i2 & 2) != 0) {
            set2 = getSubstopOptionsTaskOutput.successOptions;
        }
        return getSubstopOptionsTaskOutput.copy(set, set2);
    }

    public final Set<SubstopSuccessOptions> component1() {
        return this.preferredOptions;
    }

    public final Set<SubstopSuccessOptions> component2() {
        return this.successOptions;
    }

    public final GetSubstopOptionsTaskOutput copy(Set<SubstopSuccessOptions> preferredOptions, Set<SubstopSuccessOptions> successOptions) {
        Intrinsics.checkNotNullParameter(preferredOptions, "preferredOptions");
        Intrinsics.checkNotNullParameter(successOptions, "successOptions");
        return new GetSubstopOptionsTaskOutput(preferredOptions, successOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetSubstopOptionsTaskOutput)) {
            return false;
        }
        GetSubstopOptionsTaskOutput getSubstopOptionsTaskOutput = (GetSubstopOptionsTaskOutput) other;
        return Intrinsics.areEqual(this.preferredOptions, getSubstopOptionsTaskOutput.preferredOptions) && Intrinsics.areEqual(this.successOptions, getSubstopOptionsTaskOutput.successOptions);
    }

    public final Set<SubstopSuccessOptions> getPreferredOptions() {
        return this.preferredOptions;
    }

    public final Set<SubstopSuccessOptions> getSuccessOptions() {
        return this.successOptions;
    }

    public int hashCode() {
        return this.successOptions.hashCode() + (this.preferredOptions.hashCode() * 31);
    }

    public String toString() {
        return "GetSubstopOptionsTaskOutput(preferredOptions=" + this.preferredOptions + ", successOptions=" + this.successOptions + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
