package com.amazon.meridian.badge;

import com.amazon.geospatial.offline.visualtile.StylesheetResourceManager;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.ItemListWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.QuestionsInformation;
import com.amazon.lastmile.mobile.services.discovery.ServiceMetaData;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.ActualResourceCollectorsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianBadge$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MeridianBadge$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MeridianBadge.mIntegerFormatter_delegate$lambda$0();
            case 1:
                return StylesheetResourceManager.parser_delegate$lambda$0();
            case 2:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_consumerImpl_$lambda$0$2$1();
            case 3:
                return ItemListWorkflowConstruct._childSerializers$_anonymous_();
            case 4:
                return QuestionsInformation._childSerializers$_anonymous_();
            case 5:
                return ServiceMetaData._childSerializers$_anonymous_();
            case 6:
                return LocationSystemStatusManager.clear$lambda$0();
            case 7:
                return Unit.INSTANCE;
            case 8:
                return Drawable0_commonMainKt.ic_dvcr_cab_stepvan_delegate$lambda$0();
            default:
                return ActualResourceCollectorsKt.allPluralStringResources_delegate$lambda$0();
        }
    }
}
