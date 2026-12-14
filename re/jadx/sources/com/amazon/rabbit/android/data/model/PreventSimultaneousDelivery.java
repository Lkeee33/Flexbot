package com.amazon.rabbit.android.data.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreventSimultaneousDelivery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PreventSimultaneousDelivery;", "", "isRecommended", "", "rationale", "", "Lcom/amazon/rabbit/android/data/model/SimultaneousDeliveryRiskRationale;", "<init>", "(ZLjava/util/List;)V", "()Z", "getRationale", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreventSimultaneousDelivery {
    private final boolean isRecommended;
    private final List<SimultaneousDeliveryRiskRationale> rationale;

    /* JADX WARN: Multi-variable type inference failed */
    public PreventSimultaneousDelivery() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreventSimultaneousDelivery(boolean z2, List<? extends SimultaneousDeliveryRiskRationale> rationale) {
        Intrinsics.checkNotNullParameter(rationale, "rationale");
        this.isRecommended = z2;
        this.rationale = rationale;
    }

    public /* synthetic */ PreventSimultaneousDelivery(boolean z2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreventSimultaneousDelivery copy$default(PreventSimultaneousDelivery preventSimultaneousDelivery, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = preventSimultaneousDelivery.isRecommended;
        }
        if ((i2 & 2) != 0) {
            list = preventSimultaneousDelivery.rationale;
        }
        return preventSimultaneousDelivery.copy(z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRecommended() {
        return this.isRecommended;
    }

    public final List<SimultaneousDeliveryRiskRationale> component2() {
        return this.rationale;
    }

    public final PreventSimultaneousDelivery copy(boolean isRecommended, List<? extends SimultaneousDeliveryRiskRationale> rationale) {
        Intrinsics.checkNotNullParameter(rationale, "rationale");
        return new PreventSimultaneousDelivery(isRecommended, rationale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreventSimultaneousDelivery)) {
            return false;
        }
        PreventSimultaneousDelivery preventSimultaneousDelivery = (PreventSimultaneousDelivery) other;
        return this.isRecommended == preventSimultaneousDelivery.isRecommended && Intrinsics.areEqual(this.rationale, preventSimultaneousDelivery.rationale);
    }

    public final List<SimultaneousDeliveryRiskRationale> getRationale() {
        return this.rationale;
    }

    public int hashCode() {
        return this.rationale.hashCode() + (Boolean.hashCode(this.isRecommended) * 31);
    }

    public final boolean isRecommended() {
        return this.isRecommended;
    }

    public String toString() {
        return "PreventSimultaneousDelivery(isRecommended=" + this.isRecommended + ", rationale=" + this.rationale + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
