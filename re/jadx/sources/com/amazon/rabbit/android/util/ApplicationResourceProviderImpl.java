package com.amazon.rabbit.android.util;

import android.app.Activity;
import android.util.TypedValue;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.utils.ApplicationResourceProvider;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import com.amazon.rds.toolbar.RDSToolbar;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationResourceProviderImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/util/ApplicationResourceProviderImpl;", "Lcom/amazon/flex/scheduling/utils/ApplicationResourceProvider;", "mThemeManager", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "typedValue", "Landroid/util/TypedValue;", "<init>", "(Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;Landroid/util/TypedValue;)V", "upNavigationTheme", "", "getUpNavigationTheme", "()I", "applyBaseTheme", "", "activity", "Landroid/app/Activity;", "applyToolbarTheme", "toolbar", "Lcom/amazon/rds/toolbar/RDSToolbar;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplicationResourceProviderImpl implements ApplicationResourceProvider {
    public static final int $stable = 8;
    private final RabbitDarkModeManager mThemeManager;
    private final TypedValue typedValue;

    @Inject
    public ApplicationResourceProviderImpl(RabbitDarkModeManager mThemeManager, TypedValue typedValue) {
        Intrinsics.checkNotNullParameter(mThemeManager, "mThemeManager");
        Intrinsics.checkNotNullParameter(typedValue, "typedValue");
        this.mThemeManager = mThemeManager;
        this.typedValue = typedValue;
    }

    @Override // com.amazon.flex.scheduling.utils.ApplicationResourceProvider
    public void applyBaseTheme(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mThemeManager.applyMaskThemeToActivity(activity);
    }

    @Override // com.amazon.flex.scheduling.utils.ApplicationResourceProvider
    public void applyToolbarTheme(Activity activity, RDSToolbar toolbar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        activity.getTheme().resolveAttribute(R.attr.meridianThemeBackgroundAccentDefault, this.typedValue, true);
        toolbar.setBackgroundColor(this.typedValue.data);
    }

    @Override // com.amazon.flex.scheduling.utils.ApplicationResourceProvider
    public int getUpNavigationTheme() {
        return R.style.AppThemeWithWhiteHomeUpIndicator;
    }
}
