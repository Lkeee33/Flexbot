package y;

import android.content.Context;
import com.amazon.flex.scheduling.offers.reserveoffers.ReserveOffersView;
import com.amazon.geo.mapsv2.internal.mapbox.LocationFinderButton;
import com.amazon.meridian.sidemenu.MeridianSideMenu;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.android.data.sync.broadcast.DataLifecycleEventObserverImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlocksuccess.LockboxUnlockSuccessView;
import com.amazon.rabbit.android.payments.sdk.presentation.cashcollection.CashCollectionContentView;
import com.amazon.rabbit.android.presentation.autoassign.confirmscan.AutoAssignConfirmScanRouter;
import com.amazon.rabbit.android.presentation.maps.FuelStopPoiHelper;
import com.amazon.rabbit.android.presentation.scan.spoo.SpooVerificationActivity;
import com.amazon.rabbit.android.react.IndigoWidgetVisibilityRegistrar;
import com.amazon.rabbit.doorstepservices.presentation.view.CashOnDeliveryInfoView;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioStopSelection;
import com.amazon.rabbit.geostudio.presentation.GeoStudioWidgetLauncher;
import com.amazon.rabbit.platform.tasks.presenter.PresenterAdapterBuilder;
import com.amazon.safeguard.enforcementprovider.provider.TedpEnforcementProviderServiceImpl;
import com.facebook.react.uimanager.ViewManagerRegistry;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class a$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ a$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return AbstractC3774a.b((Function0) obj);
            case 1:
                return ReserveOffersView.outAnimation_delegate$lambda$0((ReserveOffersView) obj);
            case 2:
                return LocationFinderButton.toggleState$lambda$0((LocationFinderButton) obj);
            case 3:
                return MeridianSideMenu.mHeaderCloseView_delegate$lambda$0((MeridianSideMenu) obj);
            case 4:
                return InjectRabbitAppComponent._get_jJRemoteConfigManager_$lambda$0$0$0$0((InjectRabbitAppComponent) obj);
            case 5:
                return DataLifecycleEventObserverImpl.onLogout$lambda$1((DataLifecycleEventObserverImpl) obj);
            case 6:
                return Integer.valueOf(LockboxUnlockSuccessView.progressRedColor_delegate$lambda$0((Context) obj));
            case 7:
                return CashCollectionContentView.amazonPayLayout_delegate$lambda$0((CashCollectionContentView) obj);
            case 8:
                return AutoAssignConfirmScanRouter.handleCommand$lambda$0((AutoAssignConfirmScanRouter) obj);
            case 9:
                return FuelStopPoiHelper.onPoiDeselected$lambda$0((FuelStopPoiHelper) obj);
            case 10:
                return SpooVerificationActivity.onBackPressed$lambda$0((SpooVerificationActivity) obj);
            case 11:
                return Boolean.valueOf(IndigoWidgetVisibilityRegistrar.register$lambda$6((IndigoWidgetVisibilityRegistrar) obj));
            case 12:
                return CashOnDeliveryInfoView.svaChangeText_delegate$lambda$0((CashOnDeliveryInfoView) obj);
            case 13:
                return GeoStudioWidgetLauncher.launch$lambda$10$0((RabbitGeoStudioStopSelection) obj);
            case 14:
                return PresenterAdapterBuilder.component_delegate$lambda$0((PresenterAdapterBuilder) obj);
            case 15:
                return TedpEnforcementProviderServiceImpl.onEnterScope$lambda$1((TedpEnforcementProviderServiceImpl) obj);
            default:
                return ViewManagerRegistry.onTrimMemory$lambda$12((ArrayList) obj);
        }
    }
}
