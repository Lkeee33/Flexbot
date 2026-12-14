package com.amazon.flex.scheduling.instantoffers.reach;

import android.content.Context;
import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationSettingsOpener.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationSettingsOpener;", "", "openAppSettings", "", "context", "Landroid/content/Context;", "openLocationSettings", FSMConstants.SNOW_APP_HOST, "action", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFixAction;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationSettingsOpener {

    /* JADX INFO: compiled from: LocationSettingsOpener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void open(LocationSettingsOpener locationSettingsOpener, LocationHealthFixAction action, Context context) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(context, "context");
            LocationSettingsOpener.super.open(action, context);
        }
    }

    /* JADX INFO: compiled from: LocationSettingsOpener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationHealthFixAction.values().length];
            try {
                iArr[LocationHealthFixAction.OPEN_APP_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationHealthFixAction.OPEN_LOCATION_SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    default void open(LocationHealthFixAction action, Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i2 == 1) {
            openAppSettings(context);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            openLocationSettings(context);
        }
    }

    void openAppSettings(Context context);

    void openLocationSettings(Context context);
}
