package com.amazon.rabbit.pickup.purf.loadingguidance;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rds.bagid.RDSBagId;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u001eJ\u000e\u0010\u001f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bHÀ\u0003¢\u0006\u0002\b\"J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b$JE\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\tHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceBag;", "", "bagName", "", "bagColorCode", "Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "sortZone", "stopRange", "", "", "hwcDisplayText", "<init>", "(Ljava/lang/String;Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)V", "getBagName", "()Ljava/lang/String;", "setBagName", "(Ljava/lang/String;)V", "getBagColorCode$RabbitPickup_Kotlin_release", "()Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "setBagColorCode$RabbitPickup_Kotlin_release", "(Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;)V", "getSortZone$RabbitPickup_Kotlin_release", "getStopRange$RabbitPickup_Kotlin_release", "()Ljava/util/Set;", "setStopRange$RabbitPickup_Kotlin_release", "(Ljava/util/Set;)V", "getHwcDisplayText$RabbitPickup_Kotlin_release", "setHwcDisplayText$RabbitPickup_Kotlin_release", "component1", "component2", "component2$RabbitPickup_Kotlin_release", "component3", "component3$RabbitPickup_Kotlin_release", "component4", "component4$RabbitPickup_Kotlin_release", "component5", "component5$RabbitPickup_Kotlin_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceBag {
    private RDSBagId.BagIdColor bagColorCode;
    private String bagName;
    private String hwcDisplayText;
    private final String sortZone;
    private Set<Integer> stopRange;

    public LoadingGuidanceBag() {
        this(null, null, null, null, null, 31, null);
    }

    public LoadingGuidanceBag(String bagName, RDSBagId.BagIdColor bagIdColor, String sortZone, Set<Integer> stopRange, String str) {
        Intrinsics.checkNotNullParameter(bagName, "bagName");
        Intrinsics.checkNotNullParameter(sortZone, "sortZone");
        Intrinsics.checkNotNullParameter(stopRange, "stopRange");
        this.bagName = bagName;
        this.bagColorCode = bagIdColor;
        this.sortZone = sortZone;
        this.stopRange = stopRange;
        this.hwcDisplayText = str;
    }

    public /* synthetic */ LoadingGuidanceBag(String str, RDSBagId.BagIdColor bagIdColor, String str2, Set set, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : bagIdColor, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? SetsKt__SetsKt.emptySet() : set, (i2 & 16) != 0 ? null : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadingGuidanceBag copy$default(LoadingGuidanceBag loadingGuidanceBag, String str, RDSBagId.BagIdColor bagIdColor, String str2, Set set, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loadingGuidanceBag.bagName;
        }
        if ((i2 & 2) != 0) {
            bagIdColor = loadingGuidanceBag.bagColorCode;
        }
        if ((i2 & 4) != 0) {
            str2 = loadingGuidanceBag.sortZone;
        }
        if ((i2 & 8) != 0) {
            set = loadingGuidanceBag.stopRange;
        }
        if ((i2 & 16) != 0) {
            str3 = loadingGuidanceBag.hwcDisplayText;
        }
        String str4 = str3;
        String str5 = str2;
        return loadingGuidanceBag.copy(str, bagIdColor, str5, set, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBagName() {
        return this.bagName;
    }

    /* JADX INFO: renamed from: component2$RabbitPickup_Kotlin_release, reason: from getter */
    public final RDSBagId.BagIdColor getBagColorCode() {
        return this.bagColorCode;
    }

    /* JADX INFO: renamed from: component3$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getSortZone() {
        return this.sortZone;
    }

    public final Set<Integer> component4$RabbitPickup_Kotlin_release() {
        return this.stopRange;
    }

    /* JADX INFO: renamed from: component5$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getHwcDisplayText() {
        return this.hwcDisplayText;
    }

    public final LoadingGuidanceBag copy(String bagName, RDSBagId.BagIdColor bagColorCode, String sortZone, Set<Integer> stopRange, String hwcDisplayText) {
        Intrinsics.checkNotNullParameter(bagName, "bagName");
        Intrinsics.checkNotNullParameter(sortZone, "sortZone");
        Intrinsics.checkNotNullParameter(stopRange, "stopRange");
        return new LoadingGuidanceBag(bagName, bagColorCode, sortZone, stopRange, hwcDisplayText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceBag)) {
            return false;
        }
        LoadingGuidanceBag loadingGuidanceBag = (LoadingGuidanceBag) other;
        return Intrinsics.areEqual(this.bagName, loadingGuidanceBag.bagName) && this.bagColorCode == loadingGuidanceBag.bagColorCode && Intrinsics.areEqual(this.sortZone, loadingGuidanceBag.sortZone) && Intrinsics.areEqual(this.stopRange, loadingGuidanceBag.stopRange) && Intrinsics.areEqual(this.hwcDisplayText, loadingGuidanceBag.hwcDisplayText);
    }

    public final RDSBagId.BagIdColor getBagColorCode$RabbitPickup_Kotlin_release() {
        return this.bagColorCode;
    }

    public final String getBagName() {
        return this.bagName;
    }

    public final String getHwcDisplayText$RabbitPickup_Kotlin_release() {
        return this.hwcDisplayText;
    }

    public final String getSortZone$RabbitPickup_Kotlin_release() {
        return this.sortZone;
    }

    public final Set<Integer> getStopRange$RabbitPickup_Kotlin_release() {
        return this.stopRange;
    }

    public int hashCode() {
        int iHashCode = this.bagName.hashCode() * 31;
        RDSBagId.BagIdColor bagIdColor = this.bagColorCode;
        int iM = FtsTableInfo$$ExternalSyntheticOutline0.m(this.stopRange, c$$ExternalSyntheticOutline0.m((iHashCode + (bagIdColor == null ? 0 : bagIdColor.hashCode())) * 31, 31, this.sortZone), 31);
        String str = this.hwcDisplayText;
        return iM + (str != null ? str.hashCode() : 0);
    }

    public final void setBagColorCode$RabbitPickup_Kotlin_release(RDSBagId.BagIdColor bagIdColor) {
        this.bagColorCode = bagIdColor;
    }

    public final void setBagName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bagName = str;
    }

    public final void setHwcDisplayText$RabbitPickup_Kotlin_release(String str) {
        this.hwcDisplayText = str;
    }

    public final void setStopRange$RabbitPickup_Kotlin_release(Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stopRange = set;
    }

    public String toString() {
        String str = this.bagName;
        RDSBagId.BagIdColor bagIdColor = this.bagColorCode;
        String str2 = this.sortZone;
        Set<Integer> set = this.stopRange;
        String str3 = this.hwcDisplayText;
        StringBuilder sb = new StringBuilder("LoadingGuidanceBag(bagName=");
        sb.append(str);
        sb.append(", bagColorCode=");
        sb.append(bagIdColor);
        sb.append(", sortZone=");
        sb.append(str2);
        sb.append(", stopRange=");
        sb.append(set);
        sb.append(", hwcDisplayText=");
        return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
