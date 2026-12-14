package com.amazon.visualnav.internal.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.shared.takephoto.TakePhotoCameraXView;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.articleDisplaySpotlight.ArticleDisplaySpotlightView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda43 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda43(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NavigationViewV2.initListeners$lambda$0((NavigationViewV2) obj, view);
                break;
            case 1:
                DspAccountHomeFragment.onViewCreated$lambda$2((DspAccountHomeFragment) obj, view);
                break;
            case 2:
                ((TakePhotoCameraXView) obj).toggleCameraXLight$RabbitAndroidCommon_release();
                break;
            default:
                ((ArticleDisplaySpotlightView) obj).handleSpotlightOverlayAdvance();
                break;
        }
    }
}
