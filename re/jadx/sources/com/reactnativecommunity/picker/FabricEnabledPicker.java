package com.reactnativecommunity.picker;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import com.facebook.react.uimanager.StateWrapper;

/* JADX INFO: loaded from: classes17.dex */
public abstract class FabricEnabledPicker extends AppCompatSpinner {
    public StateWrapper mStateWrapper;

    public FabricEnabledPicker(@NonNull Context context) {
        super(context);
        this.mStateWrapper = null;
    }

    public FabricEnabledPicker(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mStateWrapper = null;
    }

    public FabricEnabledPicker(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mStateWrapper = null;
    }

    public void setStateWrapper(StateWrapper stateWrapper) {
        this.mStateWrapper = stateWrapper;
    }
}
