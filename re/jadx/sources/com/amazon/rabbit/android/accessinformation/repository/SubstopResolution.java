package com.amazon.rabbit.android.accessinformation.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LhySubstopRepository.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/SubstopResolution;", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "source", "Lcom/amazon/rabbit/android/accessinformation/repository/SubstopSource;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/repository/SubstopSource;)V", "getSubstops", "()Ljava/util/List;", "getSource", "()Lcom/amazon/rabbit/android/accessinformation/repository/SubstopSource;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopResolution {
    public static final int $stable = 8;
    private final SubstopSource source;
    private final List<Substop> substops;

    /* JADX WARN: Multi-variable type inference failed */
    public SubstopResolution(List<? extends Substop> substops, SubstopSource source) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(source, "source");
        this.substops = substops;
        this.source = source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopResolution copy$default(SubstopResolution substopResolution, List list, SubstopSource substopSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = substopResolution.substops;
        }
        if ((i2 & 2) != 0) {
            substopSource = substopResolution.source;
        }
        return substopResolution.copy(list, substopSource);
    }

    public final List<Substop> component1() {
        return this.substops;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SubstopSource getSource() {
        return this.source;
    }

    public final SubstopResolution copy(List<? extends Substop> substops, SubstopSource source) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(source, "source");
        return new SubstopResolution(substops, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopResolution)) {
            return false;
        }
        SubstopResolution substopResolution = (SubstopResolution) other;
        return Intrinsics.areEqual(this.substops, substopResolution.substops) && this.source == substopResolution.source;
    }

    public final SubstopSource getSource() {
        return this.source;
    }

    public final List<Substop> getSubstops() {
        return this.substops;
    }

    public int hashCode() {
        return this.source.hashCode() + (this.substops.hashCode() * 31);
    }

    public String toString() {
        return "SubstopResolution(substops=" + this.substops + ", source=" + this.source + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
