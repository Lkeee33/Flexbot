package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.AndroidPokedexLibraryStateMachineSynchronizer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Weblabs.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "", "isAEMIntegrationFeatureEnabled", "", AndroidPokedexLibraryStateMachineSynchronizer.IS_PLP_ON_AEM_FEATURE_ENABLED, "isFeedbackFeatureEnabled", "isMultiLanguageFeatureEnabled", "isALMFeatureEnabled", AndroidPokedexLibraryStateMachineSynchronizer.IS_ONBOARDING_USER, "<init>", "(ZZZZZLjava/lang/Boolean;)V", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZZZZZLjava/lang/Boolean;)Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "equals", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Weblabs {
    private final boolean isAEMIntegrationFeatureEnabled;
    private final boolean isALMFeatureEnabled;
    private final boolean isFeedbackFeatureEnabled;
    private final boolean isMultiLanguageFeatureEnabled;
    private final Boolean isOnboardingUser;
    private final boolean isPLPOnAEMFeatureEnabled;

    public Weblabs(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Boolean bool) {
        this.isAEMIntegrationFeatureEnabled = z2;
        this.isPLPOnAEMFeatureEnabled = z3;
        this.isFeedbackFeatureEnabled = z4;
        this.isMultiLanguageFeatureEnabled = z5;
        this.isALMFeatureEnabled = z6;
        this.isOnboardingUser = bool;
    }

    public static /* synthetic */ Weblabs copy$default(Weblabs weblabs, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = weblabs.isAEMIntegrationFeatureEnabled;
        }
        if ((i2 & 2) != 0) {
            z3 = weblabs.isPLPOnAEMFeatureEnabled;
        }
        if ((i2 & 4) != 0) {
            z4 = weblabs.isFeedbackFeatureEnabled;
        }
        if ((i2 & 8) != 0) {
            z5 = weblabs.isMultiLanguageFeatureEnabled;
        }
        if ((i2 & 16) != 0) {
            z6 = weblabs.isALMFeatureEnabled;
        }
        if ((i2 & 32) != 0) {
            bool = weblabs.isOnboardingUser;
        }
        boolean z7 = z6;
        Boolean bool2 = bool;
        return weblabs.copy(z2, z3, z4, z5, z7, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAEMIntegrationFeatureEnabled() {
        return this.isAEMIntegrationFeatureEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPLPOnAEMFeatureEnabled() {
        return this.isPLPOnAEMFeatureEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsFeedbackFeatureEnabled() {
        return this.isFeedbackFeatureEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMultiLanguageFeatureEnabled() {
        return this.isMultiLanguageFeatureEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsALMFeatureEnabled() {
        return this.isALMFeatureEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsOnboardingUser() {
        return this.isOnboardingUser;
    }

    public final Weblabs copy(boolean isAEMIntegrationFeatureEnabled, boolean isPLPOnAEMFeatureEnabled, boolean isFeedbackFeatureEnabled, boolean isMultiLanguageFeatureEnabled, boolean isALMFeatureEnabled, Boolean isOnboardingUser) {
        return new Weblabs(isAEMIntegrationFeatureEnabled, isPLPOnAEMFeatureEnabled, isFeedbackFeatureEnabled, isMultiLanguageFeatureEnabled, isALMFeatureEnabled, isOnboardingUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Weblabs)) {
            return false;
        }
        Weblabs weblabs = (Weblabs) other;
        return this.isAEMIntegrationFeatureEnabled == weblabs.isAEMIntegrationFeatureEnabled && this.isPLPOnAEMFeatureEnabled == weblabs.isPLPOnAEMFeatureEnabled && this.isFeedbackFeatureEnabled == weblabs.isFeedbackFeatureEnabled && this.isMultiLanguageFeatureEnabled == weblabs.isMultiLanguageFeatureEnabled && this.isALMFeatureEnabled == weblabs.isALMFeatureEnabled && Intrinsics.areEqual(this.isOnboardingUser, weblabs.isOnboardingUser);
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isAEMIntegrationFeatureEnabled) * 31, 31, this.isPLPOnAEMFeatureEnabled), 31, this.isFeedbackFeatureEnabled), 31, this.isMultiLanguageFeatureEnabled), 31, this.isALMFeatureEnabled);
        Boolean bool = this.isOnboardingUser;
        return iM + (bool == null ? 0 : bool.hashCode());
    }

    public final boolean isAEMIntegrationFeatureEnabled() {
        return this.isAEMIntegrationFeatureEnabled;
    }

    public final boolean isALMFeatureEnabled() {
        return this.isALMFeatureEnabled;
    }

    public final boolean isFeedbackFeatureEnabled() {
        return this.isFeedbackFeatureEnabled;
    }

    public final boolean isMultiLanguageFeatureEnabled() {
        return this.isMultiLanguageFeatureEnabled;
    }

    public final Boolean isOnboardingUser() {
        return this.isOnboardingUser;
    }

    public final boolean isPLPOnAEMFeatureEnabled() {
        return this.isPLPOnAEMFeatureEnabled;
    }

    public String toString() {
        boolean z2 = this.isAEMIntegrationFeatureEnabled;
        boolean z3 = this.isPLPOnAEMFeatureEnabled;
        boolean z4 = this.isFeedbackFeatureEnabled;
        boolean z5 = this.isMultiLanguageFeatureEnabled;
        boolean z6 = this.isALMFeatureEnabled;
        Boolean bool = this.isOnboardingUser;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("Weblabs(isAEMIntegrationFeatureEnabled=", ", isPLPOnAEMFeatureEnabled=", ", isFeedbackFeatureEnabled=", z2, z3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", isMultiLanguageFeatureEnabled=", z5, ", isALMFeatureEnabled=");
        sbM.append(z6);
        sbM.append(", isOnboardingUser=");
        sbM.append(bool);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
