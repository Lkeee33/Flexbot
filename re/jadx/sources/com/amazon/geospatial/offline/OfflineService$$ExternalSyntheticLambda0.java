package com.amazon.geospatial.offline;

import aws.smithy.kotlin.runtime.telemetry.logging.slf4j.Slf4j1xLogRecordBuilderAdapter;
import com.amazon.lastmile.itinerary.models.DecisionTree;
import com.amazon.lastmile.mobile.network.ble.AndroidBluetoothCentralManagerKt;
import com.amazon.rabbit.android.mapsinterface.RabbitStateMachineFeatureAdapter;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.Questionnaire;
import com.amazon.rabbit.remoteconfig.model.RabbitRemoteConfigManifest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class OfflineService$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OfflineService$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OfflineService.offlineMutex_delegate$lambda$0();
            case 1:
                return Slf4j1xLogRecordBuilderAdapter.kvp_delegate$lambda$0();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return DecisionTree._childSerializers$_anonymous_();
            case 4:
                return AndroidBluetoothCentralManagerKt.getBluetoothCentralManager();
            case 5:
                return RabbitStateMachineFeatureAdapter.lambda$0$0();
            case 6:
                return Drawable0_commonMainKt.ic_dvcr_front_boxtruck_delegate$lambda$0();
            case 7:
                return String1_commonMainKt.vsa_grounding_return_to_station_button_delegate$lambda$0();
            case 8:
                return Questionnaire._childSerializers$_anonymous_$2();
            default:
                return RabbitRemoteConfigManifest._childSerializers$_anonymous_();
        }
    }
}
