package com.amazon.rabbit.android.presentation.reactnative;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactFragmentArguments.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\u0012\u0010\t\u001a\u00020\u0007*\u00020\b2\u0006\u0010\n\u001a\u00020\u000b\u001a\n\u0010\f\u001a\u00020\u000b*\u00020\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"ARG_INITIAL_ROUTE", "", "ARG_COMPONENT_NAME", "ARG_LAUNCH_OPTIONS", "PROP_INITIAL_ROUTE", "PROP_IS_FRESH_LAUNCH", "promoteInitialRouteToLaunchOptions", "", "Landroid/os/Bundle;", "setFreshLaunchOption", ReactFragmentArgumentsKt.PROP_IS_FRESH_LAUNCH, "", "hasFreshLaunchOption", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReactFragmentArgumentsKt {
    public static final String ARG_COMPONENT_NAME = "arg_component_name";
    public static final String ARG_INITIAL_ROUTE = "arg_initial_route";
    private static final String ARG_LAUNCH_OPTIONS = "arg_launch_options";
    private static final String PROP_INITIAL_ROUTE = "initialRoute";
    private static final String PROP_IS_FRESH_LAUNCH = "isFreshLaunch";

    public static final boolean hasFreshLaunchOption(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Bundle bundle2 = bundle.getBundle(ARG_LAUNCH_OPTIONS);
        return bundle2 != null && bundle2.containsKey(PROP_IS_FRESH_LAUNCH);
    }

    public static final void promoteInitialRouteToLaunchOptions(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString(ARG_INITIAL_ROUTE);
        if (string == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle(ARG_LAUNCH_OPTIONS);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putString(PROP_INITIAL_ROUTE, string);
        bundle.putBundle(ARG_LAUNCH_OPTIONS, bundle2);
    }

    public static final void setFreshLaunchOption(Bundle bundle, boolean z2) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Bundle bundle2 = bundle.getBundle(ARG_LAUNCH_OPTIONS);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putBoolean(PROP_IS_FRESH_LAUNCH, z2);
        bundle.putBundle(ARG_LAUNCH_OPTIONS, bundle2);
    }
}
