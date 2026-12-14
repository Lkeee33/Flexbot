package com.amazon.lux.api;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LuxComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u0012\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0007H&J*\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\t0\u0007\"\f\b\u0000\u0010\t*\u0006\u0012\u0002\b\u00030\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lux/api/LuxComponent;", "Lcom/amazon/lux/api/LuxInstrumentable;", "addLuxCollector", "", "luxCollector", "Lcom/amazon/lux/api/LuxCollector;", "getComponentCollectors", "", "findLuxCollectors", ExifInterface.GPS_DIRECTION_TRUE, "ofClass", "Ljava/lang/Class;", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LuxComponent extends LuxInstrumentable {
    void addLuxCollector(LuxCollector<?> luxCollector);

    <T extends LuxCollector<?>> List<T> findLuxCollectors(Class<T> ofClass);

    List<LuxCollector<?>> getComponentCollectors();
}
