package com.amazon.meridian.alert;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.TakePhotoView;
import com.amazon.rabbit.android.onroad.presentation.watchvideo.WatchVideoView;
import com.amazon.rabbit.android.presentation.stops.removal.ReturnItemsFragment;
import com.amazon.rabbit.android.shared.view.VideoViewLayout;
import com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianAlert$$ExternalSyntheticLambda26 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianAlert$$ExternalSyntheticLambda26(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MeridianAlert.updateCta$lambda$0((MeridianAlert) obj, view);
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                TakePhotoView._init_$lambda$3((TakePhotoView) obj, view);
                break;
            case 3:
                WatchVideoView._init_$lambda$2((WatchVideoView) obj, view);
                break;
            case 4:
                ((ReturnItemsFragment) obj).lambda$onCreateView$3(view);
                break;
            case 5:
                VideoViewLayout.setVideo$lambda$0$0((VideoViewLayout) obj, view);
                break;
            default:
                ((InputSelectBottomSheetController) obj).close();
                break;
        }
    }
}
