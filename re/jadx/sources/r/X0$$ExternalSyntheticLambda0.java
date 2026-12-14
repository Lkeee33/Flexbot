package r;

import aws.smithy.kotlin.runtime.http.operation.OperationHandler;
import com.amazon.eva.core.interfaces.eventTypes.AtStopBackguardNotification;
import com.amazon.geospatial.itinerary.model.Address;
import com.amazon.lastmile.mobile.cache.Asset;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.mobile.attestation.AttestationHttpInterceptorKt;
import com.amazon.rabbit.dvic.kmp.contract.VsaGroundingTriggerType;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amplifyframework.predictions.aws.models.liveness.FreshnessColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class X0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ X0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return X0.a();
            case 1:
                return OperationHandler.call$lambda$0();
            case 2:
                return AtStopBackguardNotification._childSerializers$_anonymous_();
            case 3:
                return Address._childSerializers$_anonymous_$3();
            case 4:
                return Asset.State._init_$_anonymous_();
            case 5:
                return MajixPlatformModule.logManager_delegate$lambda$0();
            case 6:
                return Boolean.valueOf(AttestationHttpInterceptorKt.AttestationHttpInterceptorFactory$lambda$1());
            case 7:
                return VsaGroundingTriggerType._init_$_anonymous_();
            case 8:
                return String0_commonMainKt.new_summary_page_full_report_delegate$lambda$0();
            case 9:
                return FreshnessColor._childSerializers$_anonymous_();
            default:
                return Unit.INSTANCE;
        }
    }
}
