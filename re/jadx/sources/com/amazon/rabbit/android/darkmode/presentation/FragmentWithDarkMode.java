package com.amazon.rabbit.android.darkmode.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentWithDarkMode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/darkmode/presentation/FragmentWithDarkMode;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "rabbitDarkModeManager", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "getRabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease", "()Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "setRabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease", "(Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onGetLayoutInflater", "Landroid/view/LayoutInflater;", "RabbitAndroidDarkMode_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FragmentWithDarkMode extends Fragment {

    @Inject
    public RabbitDarkModeManager rabbitDarkModeManager;

    public final RabbitDarkModeManager getRabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease() {
        RabbitDarkModeManager rabbitDarkModeManager = this.rabbitDarkModeManager;
        if (rabbitDarkModeManager != null) {
            return rabbitDarkModeManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rabbitDarkModeManager");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DaggerAndroid.inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle savedInstanceState) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
        RabbitDarkModeManager rabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease = getRabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return rabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease.inflaterByTheme(fragmentActivityRequireActivity, this, layoutInflaterOnGetLayoutInflater);
    }

    public final void setRabbitDarkModeManager$RabbitAndroidDarkMode_ProdRelease(RabbitDarkModeManager rabbitDarkModeManager) {
        Intrinsics.checkNotNullParameter(rabbitDarkModeManager, "<set-?>");
        this.rabbitDarkModeManager = rabbitDarkModeManager;
    }
}
