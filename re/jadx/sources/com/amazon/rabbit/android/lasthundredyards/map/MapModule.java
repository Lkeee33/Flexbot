package com.amazon.rabbit.android.lasthundredyards.map;

import com.amazon.rabbit.android.lasthundredyards.shared.map.WayfindingMapFragmentFactory;
import com.amazon.rabbit.android.lasthundredyards.shared.map.brics.WayfindingMapBuilder;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\r\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/map/MapModule;", "", "<init>", "()V", "provideMapHandler", "Lcom/amazon/rabbit/android/lasthundredyards/map/MapHandler;", "impl", "Lcom/amazon/rabbit/android/lasthundredyards/map/MapHandlerImpl;", "provideMapHandler$LastHundredYardsAndroid_release", "provideWayfindingMapFragmentFactory", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/WayfindingMapFragmentFactory;", "provideWayfindingMapFragmentFactory$LastHundredYardsAndroid_release", "provideWayfindingMapBuilder", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/brics/WayfindingMapBuilder;", "Lcom/amazon/rabbit/android/lasthundredyards/map/ShimMapBuilder;", "provideWayfindingMapBuilder$LastHundredYardsAndroid_release", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {MapFragment.class}, library = true)
public final class MapModule {
    @Provides
    @Singleton
    public final MapHandler provideMapHandler$LastHundredYardsAndroid_release(MapHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    public final WayfindingMapBuilder provideWayfindingMapBuilder$LastHundredYardsAndroid_release(ShimMapBuilder impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    public final WayfindingMapFragmentFactory provideWayfindingMapFragmentFactory$LastHundredYardsAndroid_release() {
        return new MapFragmentFactory();
    }
}
