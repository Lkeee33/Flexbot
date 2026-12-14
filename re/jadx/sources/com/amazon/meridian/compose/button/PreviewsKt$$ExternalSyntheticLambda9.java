package com.amazon.meridian.compose.button;

import com.amazon.flex.scheduling.dashboard.presentation.TodayDashboardFragment;
import com.amazon.lastmile.itinerary.models.itemquestions.QuestionSet;
import com.amazon.majixplatform.internal.SharedPreferenceConstants;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.issuecenter.view.viewmodel.IssueCenterViewModel;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda9(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                return TodayDashboardFragment.resolveViewModel$lambda$1();
            case 2:
                return QuestionSet._childSerializers$_anonymous_();
            case 3:
                return SharedPreferenceConstants.configsOverrideSharedPrefs_delegate$lambda$0();
            case 4:
                return String0_commonMainKt.dot_navi_title_delegate$lambda$0();
            case 5:
                return IssueCenterViewModel.openBlock$lambda$0();
            case 6:
                return HTTPURLConnectionSigner._init_$lambda$6();
            case 7:
                return ContextualNavigationPointsManagerV3.buildContextualPointFeatures$lambda$0$0();
            default:
                return AmplifyOutputsDataImpl.Auth.Oauth._childSerializers$_anonymous_$0();
        }
    }
}
