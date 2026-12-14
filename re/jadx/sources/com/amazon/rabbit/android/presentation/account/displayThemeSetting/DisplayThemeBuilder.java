package com.amazon.rabbit.android.presentation.account.displayThemeSetting;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.brics.ViewBuilder;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayThemeBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeView;", "<init>", "()V", "WORKFLOW_NAME", "", "onCreateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeRouter;", "activity", "Landroidx/fragment/app/FragmentActivity;", "darkModeManager", "Lcom/amazon/rabbit/android/darkmode/business/RabbitDarkModeManager;", "rabbitEventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DisplayThemeBuilder implements ViewBuilder<DisplayThemeView> {
    public static final int $stable = 0;
    private final String WORKFLOW_NAME = "display_theme";

    @Inject
    public DisplayThemeBuilder() {
    }

    public DisplayThemeRouter build(FragmentActivity activity, RabbitDarkModeManager darkModeManager, IRabbitEventClient rabbitEventClient) {
        Intrinsics.checkNotNullParameter(darkModeManager, "darkModeManager");
        Intrinsics.checkNotNullParameter(rabbitEventClient, "rabbitEventClient");
        rabbitEventClient.record(new RabbitMetric(EventNames.USER_STARTED_WORKFLOW).addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_NAME).addSuccessMetric());
        return new DisplayThemeRouter(this, new DisplayThemeInteractor(activity, darkModeManager, rabbitEventClient));
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public DisplayThemeView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DisplayThemeView(context);
    }
}
