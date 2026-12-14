package com.amazon.flex.scheduling.offers.replacement.presentation;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReplacementPresentationDecision.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J;\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationContext;", "", "isFirstPartyNavForeground", "", "isAppInForeground", "isGatedOff", "isSuppressed", "forceBottomSheet", "<init>", "(ZZZZZ)V", "()Z", "getForceBottomSheet", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReplacementPresentationContext {
    public static final int $stable = 0;
    private final boolean forceBottomSheet;
    private final boolean isAppInForeground;
    private final boolean isFirstPartyNavForeground;
    private final boolean isGatedOff;
    private final boolean isSuppressed;

    public ReplacementPresentationContext(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.isFirstPartyNavForeground = z2;
        this.isAppInForeground = z3;
        this.isGatedOff = z4;
        this.isSuppressed = z5;
        this.forceBottomSheet = z6;
    }

    public /* synthetic */ ReplacementPresentationContext(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? true : z3, (i2 & 4) != 0 ? false : z4, (i2 & 8) != 0 ? false : z5, (i2 & 16) != 0 ? false : z6);
    }

    public static /* synthetic */ ReplacementPresentationContext copy$default(ReplacementPresentationContext replacementPresentationContext, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = replacementPresentationContext.isFirstPartyNavForeground;
        }
        if ((i2 & 2) != 0) {
            z3 = replacementPresentationContext.isAppInForeground;
        }
        if ((i2 & 4) != 0) {
            z4 = replacementPresentationContext.isGatedOff;
        }
        if ((i2 & 8) != 0) {
            z5 = replacementPresentationContext.isSuppressed;
        }
        if ((i2 & 16) != 0) {
            z6 = replacementPresentationContext.forceBottomSheet;
        }
        boolean z7 = z6;
        boolean z8 = z4;
        return replacementPresentationContext.copy(z2, z3, z8, z5, z7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsFirstPartyNavForeground() {
        return this.isFirstPartyNavForeground;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAppInForeground() {
        return this.isAppInForeground;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsGatedOff() {
        return this.isGatedOff;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSuppressed() {
        return this.isSuppressed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getForceBottomSheet() {
        return this.forceBottomSheet;
    }

    public final ReplacementPresentationContext copy(boolean isFirstPartyNavForeground, boolean isAppInForeground, boolean isGatedOff, boolean isSuppressed, boolean forceBottomSheet) {
        return new ReplacementPresentationContext(isFirstPartyNavForeground, isAppInForeground, isGatedOff, isSuppressed, forceBottomSheet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplacementPresentationContext)) {
            return false;
        }
        ReplacementPresentationContext replacementPresentationContext = (ReplacementPresentationContext) other;
        return this.isFirstPartyNavForeground == replacementPresentationContext.isFirstPartyNavForeground && this.isAppInForeground == replacementPresentationContext.isAppInForeground && this.isGatedOff == replacementPresentationContext.isGatedOff && this.isSuppressed == replacementPresentationContext.isSuppressed && this.forceBottomSheet == replacementPresentationContext.forceBottomSheet;
    }

    public final boolean getForceBottomSheet() {
        return this.forceBottomSheet;
    }

    public int hashCode() {
        return Boolean.hashCode(this.forceBottomSheet) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isFirstPartyNavForeground) * 31, 31, this.isAppInForeground), 31, this.isGatedOff), 31, this.isSuppressed);
    }

    public final boolean isAppInForeground() {
        return this.isAppInForeground;
    }

    public final boolean isFirstPartyNavForeground() {
        return this.isFirstPartyNavForeground;
    }

    public final boolean isGatedOff() {
        return this.isGatedOff;
    }

    public final boolean isSuppressed() {
        return this.isSuppressed;
    }

    public String toString() {
        boolean z2 = this.isFirstPartyNavForeground;
        boolean z3 = this.isAppInForeground;
        boolean z4 = this.isGatedOff;
        boolean z5 = this.isSuppressed;
        boolean z6 = this.forceBottomSheet;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("ReplacementPresentationContext(isFirstPartyNavForeground=", ", isAppInForeground=", ", isGatedOff=", z2, z3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", isSuppressed=", z5, ", forceBottomSheet=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
