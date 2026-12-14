package com.amazon.geo.mapsv2.internal.mapbox;

import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.smithy.kotlin.runtime.http.engine.internal.HttpClientMetrics;
import aws.smithy.kotlin.runtime.telemetry.metrics.AsyncMeasurement;
import com.amazon.flex.scheduling.dashboard.ui.InstantOffersSectionKt;
import com.amazon.flex.scheduling.offers.offerdetails.OfferDetailsView;
import com.amazon.lastmile.mobile.workflow.migration.JsonArrayBuilder;
import com.amazon.rabbit.onroad.workflow.StopExecutionFilterSelectedFulfillmentDataWorkflowV2;
import com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart.AutoAssignRouteReadyWithoutCartInteractor;
import com.withpersona.sdk2.inquiry.governmentid.autoClassification.BasicSelectCountryAndIdClassViewController;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapDelegate$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapDelegate$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return Integer.valueOf(MapDelegate.onOptionalBottomContainerLayoutChange$lambda$0((View) obj2, ((Float) obj).floatValue()));
            case 1:
                return SnapshotStateObserver.readObserver$lambda$0((SnapshotStateObserver) obj2, obj);
            case 2:
                return HttpClientMetrics.connectionLimitHandle$lambda$0((HttpClientMetrics) obj2, (AsyncMeasurement) obj);
            case 3:
                return InstantOffersSectionKt.InstantOffersSection$lambda$1$0$0$1$0((String) obj2, (SemanticsPropertyReceiver) obj);
            case 4:
                return OfferDetailsView.setupDeliveryRequestViewClickListener$lambda$0((OfferDetailsView) obj2, (View) obj);
            case 5:
                return StopExecutionFilterSelectedFulfillmentDataWorkflowV2.SetPackagesFilterInput.before$lambda$0$0((StopExecutionFilterSelectedFulfillmentDataWorkflowV2.SetPackagesFilterInput) obj2, (JsonArrayBuilder) obj);
            case 6:
                return AutoAssignRouteReadyWithoutCartInteractor.determineRouteOverviewEligibility$lambda$1$0((AutoAssignRouteReadyWithoutCartInteractor) obj2, ((Boolean) obj).booleanValue());
            case 7:
                return BasicSelectCountryAndIdClassViewController.showInputSelectBottomSheet$lambda$14((Function1) obj2, (List) obj);
            default:
                return AbstractJsonTreeEncoder.beginStructure$lambda$2((AbstractJsonTreeEncoder) obj2, (JsonElement) obj);
        }
    }
}
