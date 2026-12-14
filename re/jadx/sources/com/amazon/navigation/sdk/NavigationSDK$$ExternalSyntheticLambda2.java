package com.amazon.navigation.sdk;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.lastmile.itinerary.models.Address;
import com.amazon.lastmile.vehicletelemetryservice.models.KeyfobProximityState;
import com.amazon.maps.engagement.security.AndroidKeyStoreKeyProvider;
import com.amazon.rabbit.android.presentation.wayfinding.scan.WayfindingScanRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.BlocksData;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import com.amazon.visualnav.internal.ui.views.NavigationViewPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class NavigationSDK$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NavigationSDK$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return NavigationSDK.context_delegate$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassSplitPlaceholderRuleValid$lambda$11());
            case 2:
                return GeospatialModule.gsonParser_delegate$lambda$0();
            case 3:
                return Address._childSerializers$_anonymous_$2();
            case 4:
                return KeyfobProximityState.Immediate._init_$_anonymous_();
            case 5:
                return AndroidKeyStoreKeyProvider.getKey$lambda$1();
            case 6:
                return WayfindingScanRouter.onAttach$lambda$1();
            case 7:
                return String1_commonMainKt.vehicle_inspection_summary_checklist_item_delegate$lambda$0();
            case 8:
                return BlocksData._childSerializers$_anonymous_();
            case 9:
                return Unit.INSTANCE;
            case 10:
                return NavigationViewV2.initMapConsumer$lambda$1$0();
            default:
                return NavigationViewPager.resubscribe$lambda$0$1();
        }
    }
}
