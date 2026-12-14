package com.swmansion.rnscreens;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.ReactContext;
import java.util.List;

/* JADX INFO: compiled from: ScreenFragmentWrapper.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ScreenFragmentWrapper {
    void addChildScreenContainer(ScreenContainer screenContainer);

    List<ScreenContainer> getChildScreenContainers();

    Fragment getFragment();

    Screen getScreen();

    boolean isTranslucent();

    void onContainerUpdate();

    void removeChildScreenContainer(ScreenContainer screenContainer);

    Activity tryGetActivity();

    ReactContext tryGetContext();
}
