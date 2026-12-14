package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0010J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceOVPackageStopSection;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceRowItem;", "startStop", "", "endStop", "<init>", "(II)V", "getStartStop$app_StandaloneDefaultPermProdRelease", "()I", "setStartStop$app_StandaloneDefaultPermProdRelease", "(I)V", "getEndStop$app_StandaloneDefaultPermProdRelease", "setEndStop$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceOVPackageStopSection extends LoadingGuidanceRowItem {
    public static final int $stable = 8;
    private int endStop;
    private int startStop;

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingGuidanceOVPackageStopSection() {
        int i2 = 0;
        this(i2, i2, 3, null);
    }

    public LoadingGuidanceOVPackageStopSection(int i2, int i3) {
        super(null);
        this.startStop = i2;
        this.endStop = i3;
    }

    public /* synthetic */ LoadingGuidanceOVPackageStopSection(int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public static /* synthetic */ LoadingGuidanceOVPackageStopSection copy$default(LoadingGuidanceOVPackageStopSection loadingGuidanceOVPackageStopSection, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = loadingGuidanceOVPackageStopSection.startStop;
        }
        if ((i4 & 2) != 0) {
            i3 = loadingGuidanceOVPackageStopSection.endStop;
        }
        return loadingGuidanceOVPackageStopSection.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getStartStop() {
        return this.startStop;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getEndStop() {
        return this.endStop;
    }

    public final LoadingGuidanceOVPackageStopSection copy(int startStop, int endStop) {
        return new LoadingGuidanceOVPackageStopSection(startStop, endStop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceOVPackageStopSection)) {
            return false;
        }
        LoadingGuidanceOVPackageStopSection loadingGuidanceOVPackageStopSection = (LoadingGuidanceOVPackageStopSection) other;
        return this.startStop == loadingGuidanceOVPackageStopSection.startStop && this.endStop == loadingGuidanceOVPackageStopSection.endStop;
    }

    public final int getEndStop$app_StandaloneDefaultPermProdRelease() {
        return this.endStop;
    }

    public final int getStartStop$app_StandaloneDefaultPermProdRelease() {
        return this.startStop;
    }

    public int hashCode() {
        return Integer.hashCode(this.endStop) + (Integer.hashCode(this.startStop) * 31);
    }

    public final void setEndStop$app_StandaloneDefaultPermProdRelease(int i2) {
        this.endStop = i2;
    }

    public final void setStartStop$app_StandaloneDefaultPermProdRelease(int i2) {
        this.startStop = i2;
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("LoadingGuidanceOVPackageStopSection(startStop=", this.startStop, ", endStop=", this.endStop, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
