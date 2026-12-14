package com.amazon.rabbit.android.onroad.reasoncode;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ReasonCodeOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetAvailableReasonCodeConfigsTask.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/reasoncode/GetAvailableReasonCodeOutput;", "", "reasonCodeConfigs", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "<init>", "(Ljava/util/List;)V", "getReasonCodeConfigs", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetAvailableReasonCodeOutput {
    private final List<ReasonCodeOption> reasonCodeConfigs;

    public GetAvailableReasonCodeOutput(List<ReasonCodeOption> reasonCodeConfigs) {
        Intrinsics.checkNotNullParameter(reasonCodeConfigs, "reasonCodeConfigs");
        this.reasonCodeConfigs = reasonCodeConfigs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetAvailableReasonCodeOutput copy$default(GetAvailableReasonCodeOutput getAvailableReasonCodeOutput, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = getAvailableReasonCodeOutput.reasonCodeConfigs;
        }
        return getAvailableReasonCodeOutput.copy(list);
    }

    public final List<ReasonCodeOption> component1() {
        return this.reasonCodeConfigs;
    }

    public final GetAvailableReasonCodeOutput copy(List<ReasonCodeOption> reasonCodeConfigs) {
        Intrinsics.checkNotNullParameter(reasonCodeConfigs, "reasonCodeConfigs");
        return new GetAvailableReasonCodeOutput(reasonCodeConfigs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetAvailableReasonCodeOutput) && Intrinsics.areEqual(this.reasonCodeConfigs, ((GetAvailableReasonCodeOutput) other).reasonCodeConfigs);
    }

    public final List<ReasonCodeOption> getReasonCodeConfigs() {
        return this.reasonCodeConfigs;
    }

    public int hashCode() {
        return this.reasonCodeConfigs.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("GetAvailableReasonCodeOutput(reasonCodeConfigs=", CrashDetailKeys.CLOSED_PARENTHESIS, this.reasonCodeConfigs);
    }
}
