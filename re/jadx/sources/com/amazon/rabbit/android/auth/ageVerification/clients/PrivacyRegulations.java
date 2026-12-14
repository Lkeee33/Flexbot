package com.amazon.rabbit.android.auth.ageVerification.clients;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPAgeSignalsClient.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u001d\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0007HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003Je\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/auth/ageVerification/clients/PrivacyRegulations;", "", "isAgeVerificationRequired", "", "ageGates", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "ageClassifications", "", "privacyScope", "", "<init>", "(ZLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/Map;)V", "()Z", "setAgeVerificationRequired", "(Z)V", "getAgeGates", "()Ljava/util/ArrayList;", "setAgeGates", "(Ljava/util/ArrayList;)V", "getAgeClassifications", "setAgeClassifications", "getPrivacyScope", "()Ljava/util/Map;", "setPrivacyScope", "(Ljava/util/Map;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrivacyRegulations {
    private ArrayList<String> ageClassifications;
    private ArrayList<Integer> ageGates;
    private boolean isAgeVerificationRequired;
    private Map<String, Boolean> privacyScope;

    public PrivacyRegulations() {
        this(false, null, null, null, 15, null);
    }

    public PrivacyRegulations(boolean z2, ArrayList<Integer> arrayList, ArrayList<String> arrayList2, Map<String, Boolean> privacyScope) {
        Intrinsics.checkNotNullParameter(privacyScope, "privacyScope");
        this.isAgeVerificationRequired = z2;
        this.ageGates = arrayList;
        this.ageClassifications = arrayList2;
        this.privacyScope = privacyScope;
    }

    public /* synthetic */ PrivacyRegulations(boolean z2, ArrayList arrayList, ArrayList arrayList2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? new ArrayList() : arrayList, (i2 & 4) != 0 ? new ArrayList() : arrayList2, (i2 & 8) != 0 ? new HashMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacyRegulations copy$default(PrivacyRegulations privacyRegulations, boolean z2, ArrayList arrayList, ArrayList arrayList2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = privacyRegulations.isAgeVerificationRequired;
        }
        if ((i2 & 2) != 0) {
            arrayList = privacyRegulations.ageGates;
        }
        if ((i2 & 4) != 0) {
            arrayList2 = privacyRegulations.ageClassifications;
        }
        if ((i2 & 8) != 0) {
            map = privacyRegulations.privacyScope;
        }
        return privacyRegulations.copy(z2, arrayList, arrayList2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAgeVerificationRequired() {
        return this.isAgeVerificationRequired;
    }

    public final ArrayList<Integer> component2() {
        return this.ageGates;
    }

    public final ArrayList<String> component3() {
        return this.ageClassifications;
    }

    public final Map<String, Boolean> component4() {
        return this.privacyScope;
    }

    public final PrivacyRegulations copy(boolean isAgeVerificationRequired, ArrayList<Integer> ageGates, ArrayList<String> ageClassifications, Map<String, Boolean> privacyScope) {
        Intrinsics.checkNotNullParameter(privacyScope, "privacyScope");
        return new PrivacyRegulations(isAgeVerificationRequired, ageGates, ageClassifications, privacyScope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyRegulations)) {
            return false;
        }
        PrivacyRegulations privacyRegulations = (PrivacyRegulations) other;
        return this.isAgeVerificationRequired == privacyRegulations.isAgeVerificationRequired && Intrinsics.areEqual(this.ageGates, privacyRegulations.ageGates) && Intrinsics.areEqual(this.ageClassifications, privacyRegulations.ageClassifications) && Intrinsics.areEqual(this.privacyScope, privacyRegulations.privacyScope);
    }

    public final ArrayList<String> getAgeClassifications() {
        return this.ageClassifications;
    }

    public final ArrayList<Integer> getAgeGates() {
        return this.ageGates;
    }

    public final Map<String, Boolean> getPrivacyScope() {
        return this.privacyScope;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAgeVerificationRequired) * 31;
        ArrayList<Integer> arrayList = this.ageGates;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.ageClassifications;
        return this.privacyScope.hashCode() + ((iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31);
    }

    public final boolean isAgeVerificationRequired() {
        return this.isAgeVerificationRequired;
    }

    public final void setAgeClassifications(ArrayList<String> arrayList) {
        this.ageClassifications = arrayList;
    }

    public final void setAgeGates(ArrayList<Integer> arrayList) {
        this.ageGates = arrayList;
    }

    public final void setAgeVerificationRequired(boolean z2) {
        this.isAgeVerificationRequired = z2;
    }

    public final void setPrivacyScope(Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.privacyScope = map;
    }

    public String toString() {
        return "PrivacyRegulations(isAgeVerificationRequired=" + this.isAgeVerificationRequired + ", ageGates=" + this.ageGates + ", ageClassifications=" + this.ageClassifications + ", privacyScope=" + this.privacyScope + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
