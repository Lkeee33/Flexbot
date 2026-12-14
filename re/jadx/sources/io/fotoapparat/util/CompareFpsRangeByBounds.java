package io.fotoapparat.util;

import io.fotoapparat.parameter.FpsRange;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompareFpsRangeByBounds.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/fotoapparat/util/CompareFpsRangeByBounds;", "Ljava/util/Comparator;", "Lio/fotoapparat/parameter/FpsRange;", "<init>", "()V", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class CompareFpsRangeByBounds implements Comparator<FpsRange> {
    public static final CompareFpsRangeByBounds INSTANCE = new CompareFpsRangeByBounds();

    private CompareFpsRangeByBounds() {
    }

    @Override // java.util.Comparator
    public final int compare(FpsRange fpsRange, FpsRange fpsRange2) {
        FpsRange fpsRange1 = fpsRange;
        FpsRange fpsRange3 = fpsRange2;
        Intrinsics.checkParameterIsNotNull(fpsRange1, "fpsRange1");
        Intrinsics.checkParameterIsNotNull(fpsRange3, "fpsRange2");
        int iCompare = Intrinsics.compare(fpsRange1.min, fpsRange3.min);
        return iCompare != 0 ? iCompare : Intrinsics.compare(fpsRange1.max, fpsRange3.max);
    }
}
