package com.swmansion.rnscreens;

import android.net.Uri;
import androidx.activity.result.ActivityResultCallback;
import androidx.appcompat.widget.SearchView;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.amazon.maps.engagement.fragment.BaseMediaSheetFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SearchBarView$$ExternalSyntheticLambda2 implements DoubleFunction, Interpolator, ActivityResultCallback, SearchView.OnCloseListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SearchBarView$$ExternalSyntheticLambda2(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f2) {
        return Transition.lambda$getInterpolator$0((String) this.f$0, f2);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return Rgb.Companion.generateOetf$lambda$3((TransferParameters) this.f$0, d2);
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        BaseMediaSheetFragment.galleryLauncher$lambda$0((BaseMediaSheetFragment) this.f$0, (Uri) obj);
    }

    @Override // androidx.appcompat.widget.SearchView.OnCloseListener
    public boolean onClose() {
        return SearchBarView.setSearchViewListeners$lambda$1((SearchBarView) this.f$0);
    }
}
