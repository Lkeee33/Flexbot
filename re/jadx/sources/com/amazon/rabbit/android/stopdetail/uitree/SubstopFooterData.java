package com.amazon.rabbit.android.stopdetail.uitree;

import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.Stop;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopHierarchyComponent.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopFooterData;", "", "primaryStop", "Lcom/amazon/rabbit/lasthundredyards/models/Stop;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/Stop;Ljava/util/List;)V", "getPrimaryStop", "()Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "getSubstops", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopFooterData {
    private final Stop primaryStop;
    private final List<Substop> substops;

    /* JADX WARN: Multi-variable type inference failed */
    public SubstopFooterData(Stop primaryStop, List<? extends Substop> substops) {
        Intrinsics.checkNotNullParameter(primaryStop, "primaryStop");
        Intrinsics.checkNotNullParameter(substops, "substops");
        this.primaryStop = primaryStop;
        this.substops = substops;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopFooterData copy$default(SubstopFooterData substopFooterData, Stop stop, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = substopFooterData.primaryStop;
        }
        if ((i2 & 2) != 0) {
            list = substopFooterData.substops;
        }
        return substopFooterData.copy(stop, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Stop getPrimaryStop() {
        return this.primaryStop;
    }

    public final List<Substop> component2() {
        return this.substops;
    }

    public final SubstopFooterData copy(Stop primaryStop, List<? extends Substop> substops) {
        Intrinsics.checkNotNullParameter(primaryStop, "primaryStop");
        Intrinsics.checkNotNullParameter(substops, "substops");
        return new SubstopFooterData(primaryStop, substops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopFooterData)) {
            return false;
        }
        SubstopFooterData substopFooterData = (SubstopFooterData) other;
        return Intrinsics.areEqual(this.primaryStop, substopFooterData.primaryStop) && Intrinsics.areEqual(this.substops, substopFooterData.substops);
    }

    public final Stop getPrimaryStop() {
        return this.primaryStop;
    }

    public final List<Substop> getSubstops() {
        return this.substops;
    }

    public int hashCode() {
        return this.substops.hashCode() + (this.primaryStop.hashCode() * 31);
    }

    public String toString() {
        return "SubstopFooterData(primaryStop=" + this.primaryStop + ", substops=" + this.substops + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
