package com.amazon.geospatial.ui;

import android.view.View;
import androidx.compose.material3.SearchBarDefaults$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.communication.iris.media.attachmedia.AttachMediaView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlockinformation.LockboxUnlockInformationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewExpandableWidget$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewExpandableWidget$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MapViewExpandableWidget) obj).onStepClicked(1);
                break;
            case 1:
                ((SearchBarDefaults$$ExternalSyntheticLambda1) obj).invoke(view);
                break;
            case 2:
                AttachMediaView._init_$lambda$1((AttachMediaView) obj, view);
                break;
            default:
                LockboxUnlockInformationView.lambda$0$0((LockboxUnlockInformationView) obj, view);
                break;
        }
    }
}
