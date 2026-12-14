package com.amazon.rabbit.activityhub.rewards.marketplace.view;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsMarketplaceCategoryViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceCategoryViewState;", "", "nameId", "", "image", "isNew", "", "isActive", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getNameId", "()Ljava/lang/String;", "getImage", "()Z", "setNew", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsMarketplaceCategoryViewState {
    public static final int $stable = 8;
    private final String image;
    private final boolean isActive;
    private boolean isNew;
    private final String nameId;

    public RewardsMarketplaceCategoryViewState(String nameId, String image, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(image, "image");
        this.nameId = nameId;
        this.image = image;
        this.isNew = z2;
        this.isActive = z3;
    }

    public static /* synthetic */ RewardsMarketplaceCategoryViewState copy$default(RewardsMarketplaceCategoryViewState rewardsMarketplaceCategoryViewState, String str, String str2, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rewardsMarketplaceCategoryViewState.nameId;
        }
        if ((i2 & 2) != 0) {
            str2 = rewardsMarketplaceCategoryViewState.image;
        }
        if ((i2 & 4) != 0) {
            z2 = rewardsMarketplaceCategoryViewState.isNew;
        }
        if ((i2 & 8) != 0) {
            z3 = rewardsMarketplaceCategoryViewState.isActive;
        }
        return rewardsMarketplaceCategoryViewState.copy(str, str2, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final RewardsMarketplaceCategoryViewState copy(String nameId, String image, boolean isNew, boolean isActive) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(image, "image");
        return new RewardsMarketplaceCategoryViewState(nameId, image, isNew, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsMarketplaceCategoryViewState)) {
            return false;
        }
        RewardsMarketplaceCategoryViewState rewardsMarketplaceCategoryViewState = (RewardsMarketplaceCategoryViewState) other;
        return Intrinsics.areEqual(this.nameId, rewardsMarketplaceCategoryViewState.nameId) && Intrinsics.areEqual(this.image, rewardsMarketplaceCategoryViewState.image) && this.isNew == rewardsMarketplaceCategoryViewState.isNew && this.isActive == rewardsMarketplaceCategoryViewState.isActive;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isActive) + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.nameId.hashCode() * 31, 31, this.image), 31, this.isNew);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final void setNew(boolean z2) {
        this.isNew = z2;
    }

    public String toString() {
        String str = this.nameId;
        String str2 = this.image;
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(MetricSchema$$ExternalSyntheticOutline2.m("RewardsMarketplaceCategoryViewState(nameId=", str, ", image=", str2, ", isNew="), this.isNew, ", isActive=", this.isActive, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
