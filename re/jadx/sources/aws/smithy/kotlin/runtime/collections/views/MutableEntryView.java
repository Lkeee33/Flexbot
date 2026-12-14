package aws.smithy.kotlin.runtime.collections.views;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: MutableEntryView.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MutableEntryView<KSrc, KDest, VSrc, VDest> extends EntryView<KSrc, KDest, VSrc, VDest> implements KMutableMap.Entry {
    public final Function1<KSrc, KDest> kSrc2Dest;
    public final Map.Entry<KSrc, VSrc> src;
    public final Function1<VDest, VSrc> vDest2Src;
    public final Function1<VSrc, VDest> vSrc2Dest;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutableEntryView(Map.Entry<KSrc, VSrc> src, Function1<? super KSrc, ? extends KDest> kSrc2Dest, Function1<? super VSrc, ? extends VDest> vSrc2Dest, Function1<? super VDest, ? extends VSrc> vDest2Src) {
        super(src, kSrc2Dest, vSrc2Dest);
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(kSrc2Dest, "kSrc2Dest");
        Intrinsics.checkNotNullParameter(vSrc2Dest, "vSrc2Dest");
        Intrinsics.checkNotNullParameter(vDest2Src, "vDest2Src");
        this.src = src;
        this.kSrc2Dest = kSrc2Dest;
        this.vSrc2Dest = vSrc2Dest;
        this.vDest2Src = vDest2Src;
    }

    @Override // aws.smithy.kotlin.runtime.collections.views.EntryView, java.util.Map.Entry
    public final VDest setValue(VDest vdest) {
        return this.vSrc2Dest.invoke(this.src.setValue(this.vDest2Src.invoke(vdest)));
    }
}
