package com.swmansion.rnscreens;

import android.view.ViewGroup;
import com.facebook.react.uimanager.StateWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: FabricEnabledViewGroup.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/FabricEnabledViewGroup;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/uimanager/StateWrapper;", "wrapper", "", "setStateWrapper", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FabricEnabledViewGroup extends ViewGroup {
    public float lastHeaderHeight;
    public float lastHeight;
    public float lastWidth;
    public StateWrapper mStateWrapper;

    public final void setStateWrapper(StateWrapper wrapper) {
        this.mStateWrapper = wrapper;
    }
}
