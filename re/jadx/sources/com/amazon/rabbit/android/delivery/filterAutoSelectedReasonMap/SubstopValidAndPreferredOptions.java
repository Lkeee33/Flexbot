package com.amazon.rabbit.android.delivery.filterAutoSelectedReasonMap;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ReasonCodeOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterAutoSelectedReasonMapTask.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/delivery/filterAutoSelectedReasonMap/SubstopValidAndPreferredOptions;", "", "substopId", "", "validOptions", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "validPreferredOptions", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getSubstopId", "()Ljava/lang/String;", "getValidOptions", "()Ljava/util/List;", "getValidPreferredOptions", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopValidAndPreferredOptions {
    private final String substopId;
    private final List<ReasonCodeOption> validOptions;
    private final List<ReasonCodeOption> validPreferredOptions;

    public SubstopValidAndPreferredOptions(String substopId, List<ReasonCodeOption> validOptions, List<ReasonCodeOption> validPreferredOptions) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(validOptions, "validOptions");
        Intrinsics.checkNotNullParameter(validPreferredOptions, "validPreferredOptions");
        this.substopId = substopId;
        this.validOptions = validOptions;
        this.validPreferredOptions = validPreferredOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopValidAndPreferredOptions copy$default(SubstopValidAndPreferredOptions substopValidAndPreferredOptions, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = substopValidAndPreferredOptions.substopId;
        }
        if ((i2 & 2) != 0) {
            list = substopValidAndPreferredOptions.validOptions;
        }
        if ((i2 & 4) != 0) {
            list2 = substopValidAndPreferredOptions.validPreferredOptions;
        }
        return substopValidAndPreferredOptions.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    public final List<ReasonCodeOption> component2() {
        return this.validOptions;
    }

    public final List<ReasonCodeOption> component3() {
        return this.validPreferredOptions;
    }

    public final SubstopValidAndPreferredOptions copy(String substopId, List<ReasonCodeOption> validOptions, List<ReasonCodeOption> validPreferredOptions) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(validOptions, "validOptions");
        Intrinsics.checkNotNullParameter(validPreferredOptions, "validPreferredOptions");
        return new SubstopValidAndPreferredOptions(substopId, validOptions, validPreferredOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopValidAndPreferredOptions)) {
            return false;
        }
        SubstopValidAndPreferredOptions substopValidAndPreferredOptions = (SubstopValidAndPreferredOptions) other;
        return Intrinsics.areEqual(this.substopId, substopValidAndPreferredOptions.substopId) && Intrinsics.areEqual(this.validOptions, substopValidAndPreferredOptions.validOptions) && Intrinsics.areEqual(this.validPreferredOptions, substopValidAndPreferredOptions.validPreferredOptions);
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public final List<ReasonCodeOption> getValidOptions() {
        return this.validOptions;
    }

    public final List<ReasonCodeOption> getValidPreferredOptions() {
        return this.validPreferredOptions;
    }

    public int hashCode() {
        return this.validPreferredOptions.hashCode() + B$$ExternalSyntheticOutline0.m(this.substopId.hashCode() * 31, 31, this.validOptions);
    }

    public String toString() {
        String str = this.substopId;
        List<ReasonCodeOption> list = this.validOptions;
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("SubstopValidAndPreferredOptions(substopId=", str, ", validOptions=", ", validPreferredOptions=", list), this.validPreferredOptions, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
