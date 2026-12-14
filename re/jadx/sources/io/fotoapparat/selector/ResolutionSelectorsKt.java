package io.fotoapparat.selector;

import io.fotoapparat.parameter.Resolution;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolutionSelectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ResolutionSelectorsKt {
    public static final Function1<Iterable<Resolution>, Resolution> highestResolution() {
        return new Function1<Iterable<? extends Resolution>, Resolution>() { // from class: io.fotoapparat.selector.ResolutionSelectorsKt.highestResolution.1
            @Override // kotlin.jvm.functions.Function1
            public final Resolution invoke(Iterable<? extends Resolution> iterable) {
                Resolution resolution;
                Iterable<? extends Resolution> receiver$0 = iterable;
                Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
                Iterator<? extends Resolution> it = receiver$0.iterator();
                if (it.hasNext()) {
                    Resolution next = it.next();
                    int area = next.getArea();
                    while (it.hasNext()) {
                        Resolution next2 = it.next();
                        int area2 = next2.getArea();
                        if (area < area2) {
                            next = next2;
                            area = area2;
                        }
                    }
                    resolution = next;
                } else {
                    resolution = null;
                }
                return resolution;
            }
        };
    }

    public static final Function1<Iterable<Resolution>, Resolution> lowestResolution() {
        return new Function1<Iterable<? extends Resolution>, Resolution>() { // from class: io.fotoapparat.selector.ResolutionSelectorsKt.lowestResolution.1
            @Override // kotlin.jvm.functions.Function1
            public final Resolution invoke(Iterable<? extends Resolution> iterable) {
                Resolution resolution;
                Iterable<? extends Resolution> receiver$0 = iterable;
                Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
                Iterator<? extends Resolution> it = receiver$0.iterator();
                if (it.hasNext()) {
                    Resolution next = it.next();
                    int area = next.getArea();
                    while (it.hasNext()) {
                        Resolution next2 = it.next();
                        int area2 = next2.getArea();
                        if (area > area2) {
                            next = next2;
                            area = area2;
                        }
                    }
                    resolution = next;
                } else {
                    resolution = null;
                }
                return resolution;
            }
        };
    }
}
