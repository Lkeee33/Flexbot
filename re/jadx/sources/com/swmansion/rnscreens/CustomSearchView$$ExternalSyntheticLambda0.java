package com.swmansion.rnscreens;

import android.view.View;
import com.amazon.rabbit.android.compliance.medcard.review.MedCardPhotoReviewView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class CustomSearchView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CustomSearchView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                CustomSearchView._init_$lambda$0((CustomSearchView) obj, view);
                break;
            case 1:
                MedCardPhotoReviewView._init_$lambda$2((MedCardPhotoReviewView) obj, view);
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
