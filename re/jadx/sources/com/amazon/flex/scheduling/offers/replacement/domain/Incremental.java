package com.amazon.flex.scheduling.offers.replacement.domain;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Incremental.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/domain/Incremental;", "", "label", "Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "<init>", "(Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;)V", "getLabel", "()Lcom/amazon/flex/scheduling/offers/replacement/domain/StringModel;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Incremental {
    public static final int $stable = 8;
    private final StringModel label;

    public Incremental(StringModel label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
    }

    public static /* synthetic */ Incremental copy$default(Incremental incremental, StringModel stringModel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringModel = incremental.label;
        }
        return incremental.copy(stringModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringModel getLabel() {
        return this.label;
    }

    public final Incremental copy(StringModel label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new Incremental(label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Incremental) && Intrinsics.areEqual(this.label, ((Incremental) other).label);
    }

    public final StringModel getLabel() {
        return this.label;
    }

    public int hashCode() {
        return this.label.hashCode();
    }

    public String toString() {
        return "Incremental(label=" + this.label + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
