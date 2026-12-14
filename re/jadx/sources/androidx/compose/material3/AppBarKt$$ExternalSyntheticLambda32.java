package androidx.compose.material3;

import androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt;
import aws.sdk.kotlin.runtime.auth.credentials.SystemPropertyCredentialsProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneTrafficLightNotification;
import com.amazon.geospatial.itinerary.model.Substop;
import com.amazon.lastmile.incidentreport.models.TransporterType;
import com.amazon.lastmile.routepause.models.RoutePauseEnforcementStatus;
import com.amazon.maps.engagement.cache.AssetCacheImpl;
import com.amazon.mobile.attestation.AttestationManagerInternal;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda32 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda32(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DefaultSingleRowTopAppBarOverride.INSTANCE;
            case 1:
                return ReceiveContentConfigurationKt.ModifierLocalReceiveContent$lambda$0();
            case 2:
                return SystemPropertyCredentialsProvider.resolve$lambda$0();
            case 3:
                return AtStopNetradyneTrafficLightNotification._childSerializers$_anonymous_();
            case 4:
                return Substop._childSerializers$_anonymous_$2();
            case 5:
                return TransporterType._init_$_anonymous_();
            case 6:
                return RoutePauseEnforcementStatus._init_$_anonymous_();
            case 7:
                return AssetCacheImpl.initialize$lambda$0();
            case 8:
                return Boolean.valueOf(AttestationManagerInternal._init_$lambda$2());
            case 9:
                return GroceryRouteAutoAssignRequirement.launchRouteUnassignedActivity$lambda$0();
            default:
                return String0_commonMainKt.reinspect_default_message_delegate$lambda$0();
        }
    }
}
