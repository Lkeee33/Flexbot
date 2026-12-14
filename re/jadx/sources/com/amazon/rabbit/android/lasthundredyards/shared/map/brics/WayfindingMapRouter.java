package com.amazon.rabbit.android.lasthundredyards.shared.map.brics;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.geo.integration.walkingpreview.WalkingPreviewDestination;
import com.amazon.rabbit.android.lasthundredyards.shared.map.AddressPlaceInfo;
import com.amazon.rabbit.android.lasthundredyards.shared.map.HostFragmentInfo;
import com.amazon.rabbit.android.lasthundredyards.shared.map.MapPadding;
import com.amazon.rabbit.android.lasthundredyards.shared.map.MapPin;
import com.amazon.rabbit.android.lasthundredyards.shared.map.RestrictedCrossingCue;
import com.amazon.rabbit.brics.Builder;
import com.amazon.rabbit.brics.Interactor;
import com.amazon.rabbit.brics.ViewRouter;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingMapBRIC.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0017\u0012\u0006\u0010\u0006\u001a\u00028\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0016\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\u0016\u0010\u001a\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018H\u0016J\u0016\u0010\u001d\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018H\u0016¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/map/brics/WayfindingMapRouter;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "I", "Lcom/amazon/rabbit/brics/Interactor;", "Lcom/amazon/rabbit/brics/ViewRouter;", "interactor", "builder", "Lcom/amazon/rabbit/brics/Builder;", "<init>", "(Lcom/amazon/rabbit/brics/Interactor;Lcom/amazon/rabbit/brics/Builder;)V", "setMapPadding", "", ViewProps.PADDING, "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/MapPadding;", "setMapPins", "pins", "", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/MapPin;", "setHostFragmentInfo", "hostFragmentInfo", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/HostFragmentInfo;", "setBuildingOutline", "addressPlaceInfo", "", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/AddressPlaceInfo;", "setRestrictedCrossingCues", "cues", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/RestrictedCrossingCue;", "setWalkingPreviewDestinations", "destinations", "Lcom/amazon/geo/integration/walkingpreview/WalkingPreviewDestination;", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WayfindingMapRouter<V, I extends Interactor> extends ViewRouter<V, I> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WayfindingMapRouter(I interactor, Builder builder) {
        super(interactor, builder);
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public void setBuildingOutline(List<AddressPlaceInfo> addressPlaceInfo) {
        Intrinsics.checkNotNullParameter(addressPlaceInfo, "addressPlaceInfo");
    }

    public void setHostFragmentInfo(HostFragmentInfo hostFragmentInfo) {
        Intrinsics.checkNotNullParameter(hostFragmentInfo, "hostFragmentInfo");
    }

    public abstract void setMapPadding(MapPadding padding);

    public abstract void setMapPins(Set<MapPin> pins);

    public void setRestrictedCrossingCues(List<RestrictedCrossingCue> cues) {
        Intrinsics.checkNotNullParameter(cues, "cues");
    }

    public void setWalkingPreviewDestinations(List<WalkingPreviewDestination> destinations) {
        Intrinsics.checkNotNullParameter(destinations, "destinations");
    }
}
