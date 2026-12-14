package com.amazon.rabbit.pickup.purf.loadingguidance;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÀ\u0003¢\u0006\u0002\b\u001dJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÀ\u0003¢\u0006\u0002\b\u001fJ=\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001J\u0014\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "", "enablesCompletion", "", "shouldDisplayAsFIFO", "bags", "", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceBag;", "ovPackages", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceOVPackage;", "<init>", "(ZZLjava/util/List;Ljava/util/List;)V", "getEnablesCompletion$RabbitPickup_Kotlin_release", "()Z", "setEnablesCompletion$RabbitPickup_Kotlin_release", "(Z)V", "getShouldDisplayAsFIFO$RabbitPickup_Kotlin_release", "setShouldDisplayAsFIFO$RabbitPickup_Kotlin_release", "getBags$RabbitPickup_Kotlin_release", "()Ljava/util/List;", "setBags$RabbitPickup_Kotlin_release", "(Ljava/util/List;)V", "getOvPackages$RabbitPickup_Kotlin_release", "setOvPackages$RabbitPickup_Kotlin_release", "component1", "component1$RabbitPickup_Kotlin_release", "component2", "component2$RabbitPickup_Kotlin_release", "component3", "component3$RabbitPickup_Kotlin_release", "component4", "component4$RabbitPickup_Kotlin_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceContract {
    private List<LoadingGuidanceBag> bags;
    private boolean enablesCompletion;
    private List<LoadingGuidanceOVPackage> ovPackages;
    private boolean shouldDisplayAsFIFO;

    public LoadingGuidanceContract() {
        this(false, false, null, null, 15, null);
    }

    public LoadingGuidanceContract(boolean z2, boolean z3, List<LoadingGuidanceBag> bags, List<LoadingGuidanceOVPackage> ovPackages) {
        Intrinsics.checkNotNullParameter(bags, "bags");
        Intrinsics.checkNotNullParameter(ovPackages, "ovPackages");
        this.enablesCompletion = z2;
        this.shouldDisplayAsFIFO = z3;
        this.bags = bags;
        this.ovPackages = ovPackages;
    }

    public /* synthetic */ LoadingGuidanceContract(boolean z2, boolean z3, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? new ArrayList() : list, (i2 & 8) != 0 ? new ArrayList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadingGuidanceContract copy$default(LoadingGuidanceContract loadingGuidanceContract, boolean z2, boolean z3, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = loadingGuidanceContract.enablesCompletion;
        }
        if ((i2 & 2) != 0) {
            z3 = loadingGuidanceContract.shouldDisplayAsFIFO;
        }
        if ((i2 & 4) != 0) {
            list = loadingGuidanceContract.bags;
        }
        if ((i2 & 8) != 0) {
            list2 = loadingGuidanceContract.ovPackages;
        }
        return loadingGuidanceContract.copy(z2, z3, list, list2);
    }

    /* JADX INFO: renamed from: component1$RabbitPickup_Kotlin_release, reason: from getter */
    public final boolean getEnablesCompletion() {
        return this.enablesCompletion;
    }

    /* JADX INFO: renamed from: component2$RabbitPickup_Kotlin_release, reason: from getter */
    public final boolean getShouldDisplayAsFIFO() {
        return this.shouldDisplayAsFIFO;
    }

    public final List<LoadingGuidanceBag> component3$RabbitPickup_Kotlin_release() {
        return this.bags;
    }

    public final List<LoadingGuidanceOVPackage> component4$RabbitPickup_Kotlin_release() {
        return this.ovPackages;
    }

    public final LoadingGuidanceContract copy(boolean enablesCompletion, boolean shouldDisplayAsFIFO, List<LoadingGuidanceBag> bags, List<LoadingGuidanceOVPackage> ovPackages) {
        Intrinsics.checkNotNullParameter(bags, "bags");
        Intrinsics.checkNotNullParameter(ovPackages, "ovPackages");
        return new LoadingGuidanceContract(enablesCompletion, shouldDisplayAsFIFO, bags, ovPackages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceContract)) {
            return false;
        }
        LoadingGuidanceContract loadingGuidanceContract = (LoadingGuidanceContract) other;
        return this.enablesCompletion == loadingGuidanceContract.enablesCompletion && this.shouldDisplayAsFIFO == loadingGuidanceContract.shouldDisplayAsFIFO && Intrinsics.areEqual(this.bags, loadingGuidanceContract.bags) && Intrinsics.areEqual(this.ovPackages, loadingGuidanceContract.ovPackages);
    }

    public final List<LoadingGuidanceBag> getBags$RabbitPickup_Kotlin_release() {
        return this.bags;
    }

    public final boolean getEnablesCompletion$RabbitPickup_Kotlin_release() {
        return this.enablesCompletion;
    }

    public final List<LoadingGuidanceOVPackage> getOvPackages$RabbitPickup_Kotlin_release() {
        return this.ovPackages;
    }

    public final boolean getShouldDisplayAsFIFO$RabbitPickup_Kotlin_release() {
        return this.shouldDisplayAsFIFO;
    }

    public int hashCode() {
        return this.ovPackages.hashCode() + B$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.enablesCompletion) * 31, 31, this.shouldDisplayAsFIFO), 31, this.bags);
    }

    public final void setBags$RabbitPickup_Kotlin_release(List<LoadingGuidanceBag> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bags = list;
    }

    public final void setEnablesCompletion$RabbitPickup_Kotlin_release(boolean z2) {
        this.enablesCompletion = z2;
    }

    public final void setOvPackages$RabbitPickup_Kotlin_release(List<LoadingGuidanceOVPackage> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.ovPackages = list;
    }

    public final void setShouldDisplayAsFIFO$RabbitPickup_Kotlin_release(boolean z2) {
        this.shouldDisplayAsFIFO = z2;
    }

    public String toString() {
        boolean z2 = this.enablesCompletion;
        boolean z3 = this.shouldDisplayAsFIFO;
        return ArraySet$$ExternalSyntheticOutline0.m(SavedStateReader$$ExternalSyntheticOutline0.m("LoadingGuidanceContract(enablesCompletion=", ", shouldDisplayAsFIFO=", ", bags=", z2, z3), this.bags, ", ovPackages=", this.ovPackages, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
