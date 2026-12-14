package com.amazon.rabbit.android.presentation.geofence;

import android.view.View;
import com.amazon.rabbit.android.data.model.PhotoAttribute;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.m2.NewsFeedItemViewHolder;
import com.amazon.rabbit.communication.homescreen.common.data.NewsFeedRow;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class GeofenceActivity$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ GeofenceActivity$$ExternalSyntheticLambda12(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((GeofenceActivity) this.f$0).handleThumbnailClicked((ArrayList) this.f$1, (PhotoAttribute) this.f$2);
                break;
            default:
                NewsFeedItemViewHolder.setupReactionIndicators$lambda$0$2((NewsFeedItemViewHolder) this.f$0, (NewsFeedRow) this.f$1, (List) this.f$2, view);
                break;
        }
    }
}
