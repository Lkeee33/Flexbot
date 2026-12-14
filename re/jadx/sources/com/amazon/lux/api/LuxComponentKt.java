package com.amazon.lux.api;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u000e\b\u0000\u0010\u0002\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0003*\u00020\u0004H\u0086\b\u001a\"\u0010\u0005\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"findLuxCollectors", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/lux/api/LuxCollector;", "Lcom/amazon/lux/api/LuxComponent;", "collectAttributes", "", "attributeSet", "(Lcom/amazon/lux/api/LuxComponent;Ljava/lang/Object;)V", "LuxAndroidMobileAnalytics_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LuxComponentKt {
    public static final /* synthetic */ <T> void collectAttributes(LuxComponent luxComponent, T t2) {
        Intrinsics.checkNotNullParameter(luxComponent, "<this>");
        List listFindLuxCollectors = luxComponent.findLuxCollectors(LuxCollector.class);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFindLuxCollectors, 10));
        Iterator<T> it = listFindLuxCollectors.iterator();
        while (it.hasNext()) {
            ((LuxCollector) it.next()).collect(t2);
            arrayList.add(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ <T extends LuxCollector<?>> List<T> findLuxCollectors(LuxComponent luxComponent) {
        Intrinsics.checkNotNullParameter(luxComponent, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return luxComponent.findLuxCollectors(LuxCollector.class);
    }
}
