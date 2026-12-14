package com.amazon.rabbit.android.reporting;

import android.app.Application;
import androidx.compose.material3.DatePickerColors$$ExternalSyntheticLambda0;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.error.reporting.api.BugsnagConfiguration;
import com.amazon.rabbit.R;
import com.amazon.rabbit.platform.properties.AppProperties;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BugsnagConfigurationComponent.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/reporting/BugsnagConfigurationComponent;", "", "providesBugsnagConfiguration", "Lcom/amazon/lastmile/error/reporting/api/BugsnagConfiguration;", "bugsnagGate", "Lcom/amazon/rabbit/android/reporting/BugsnagGate;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BugsnagConfigurationComponent {

    /* JADX INFO: compiled from: BugsnagConfigurationComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static BugsnagConfiguration providesBugsnagConfiguration(BugsnagConfigurationComponent bugsnagConfigurationComponent, BugsnagGate bugsnagGate, AppProperties appProperties, Application application) {
            Intrinsics.checkNotNullParameter(bugsnagGate, "bugsnagGate");
            Intrinsics.checkNotNullParameter(appProperties, "appProperties");
            Intrinsics.checkNotNullParameter(application, "application");
            return BugsnagConfigurationComponent.super.providesBugsnagConfiguration(bugsnagGate, appProperties, application);
        }
    }

    default BugsnagConfiguration providesBugsnagConfiguration(BugsnagGate bugsnagGate, AppProperties appProperties, Application application) {
        Intrinsics.checkNotNullParameter(bugsnagGate, "bugsnagGate");
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        Intrinsics.checkNotNullParameter(application, "application");
        String string = application.getString(R.string.bugsnag_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = application.getString(R.string.bugsnag_env);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new BugsnagConfiguration(string, appProperties.getFlavor(), GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("https://session.", string2, ".bugsnag.bunny.last-mile.amazon.dev"), GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("https://event.", string2, ".bugsnag.bunny.last-mile.amazon.dev"), GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("https://trace.", string2, ".bugsnag.bunny.last-mile.amazon.dev/v1/traces"), bugsnagGate.isBugsnagPerformanceEnabled(), bugsnagGate.performanceData(), bugsnagGate.errorGrouping(), bugsnagGate.isBackgroundInitializationDisabled(), bugsnagGate.isWeblabFeatureFlagsEnabled() ? new DatePickerColors$$ExternalSyntheticLambda0(bugsnagGate, 9) : null, bugsnagGate.appHangThresholdMillis(), bugsnagGate.isThermalStatusEnabled());
    }
}
