package com.amazon.rabbit.dvic.kmp.impl.resources;

import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.issuecenter.view.viewmodel.IssueCenterViewModel;
import com.amazon.rabbit.platform.tasks.presenter.PresenterAdapterBuilder;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda49 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda49(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.dot_please_confirm_delegate$lambda$0();
            case 1:
                return UUID.randomUUID();
            case 2:
                return MediaAnnotationController.setupShapeButtons$lambda$1();
            case 3:
                return IssueCenterViewModel.isChatWithSupportEnabled$lambda$1();
            case 4:
                return PresenterAdapterBuilder.PresenterAdapterComponent.initializeRegistry$lambda$0();
            case 5:
                return ContextualNavigationPointsManagerV3.getIconSourceId$lambda$0();
            default:
                return AmplifyOutputsDataImpl.Auth.Oauth._childSerializers$_anonymous_$3();
        }
    }
}
