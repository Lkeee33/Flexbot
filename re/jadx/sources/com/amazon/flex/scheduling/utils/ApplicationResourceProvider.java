package com.amazon.flex.scheduling.utils;

import android.app.Activity;
import com.amazon.rds.toolbar.RDSToolbar;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationResourceProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH&R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/utils/ApplicationResourceProvider;", "", "upNavigationTheme", "", "getUpNavigationTheme$annotations", "()V", "getUpNavigationTheme", "()I", "applyBaseTheme", "", "activity", "Landroid/app/Activity;", "applyToolbarTheme", "toolbar", "Lcom/amazon/rds/toolbar/RDSToolbar;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ApplicationResourceProvider {

    /* JADX INFO: compiled from: ApplicationResourceProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void applyBaseTheme(ApplicationResourceProvider applicationResourceProvider, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ApplicationResourceProvider.super.applyBaseTheme(activity);
        }

        @Deprecated
        public static /* synthetic */ void getUpNavigationTheme$annotations() {
        }
    }

    default void applyBaseTheme(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.setTheme(getUpNavigationTheme());
    }

    void applyToolbarTheme(Activity activity, RDSToolbar toolbar);

    int getUpNavigationTheme();
}
