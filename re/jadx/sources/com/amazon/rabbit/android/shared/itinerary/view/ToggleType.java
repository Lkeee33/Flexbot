package com.amazon.rabbit.android.shared.itinerary.view;

import android.content.res.Resources;
import android.util.TypedValue;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryTogglesView.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\nR\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\b2\n\u0010\t\u001a\u00060\nR\u00020\u000bH\u0002J\u0014\u0010\u0012\u001a\u00020\b2\n\u0010\t\u001a\u00060\nR\u00020\u000bH\u0002J\u001c\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\n\u0010\t\u001a\u00060\nR\u00020\u000bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\bH\u0002j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/shared/itinerary/view/ToggleType;", "", "<init>", "(Ljava/lang/String;I)V", "LIST", "MAP", "SUMMARY", "getDrawable", "", RabbitGeoStudioLaunchContext.PARAM_THEME, "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "useThemeDrawables", "", "isToggleSelected", "toggleWorkFlowType", "Lcom/amazon/rabbit/android/shared/itinerary/view/ToggleWorkFlowType;", "getThemedSelectedDrawable", "getThemedUnselectedDrawable", "getDrawableFromTheme", "attrs", "getDefaultSelectedDrawable", "getDefaultUnselectedDrawable", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ToggleType {
    LIST,
    MAP,
    SUMMARY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: ItineraryTogglesView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToggleType.values().length];
            try {
                iArr[ToggleType.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleType.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleType.SUMMARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final int getDefaultSelectedDrawable() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return R.drawable.itinerary_selected_list_toggle;
        }
        if (i2 == 2) {
            return R.drawable.itinerary_selected_map_toggle;
        }
        if (i2 == 3) {
            return R.drawable.itinerary_selected_summary_toggle;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int getDefaultUnselectedDrawable() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return R.drawable.itinerary_unselected_list_toggle;
        }
        if (i2 == 2) {
            return R.drawable.itinerary_unselected_map_toggle;
        }
        if (i2 == 3) {
            return R.drawable.itinerary_unselected_summary_toggle;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int getDrawableFromTheme(int attrs, Resources.Theme theme) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(attrs, typedValue, true);
        return typedValue.resourceId;
    }

    public static EnumEntries<ToggleType> getEntries() {
        return $ENTRIES;
    }

    private final int getThemedSelectedDrawable(Resources.Theme theme) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return getDrawableFromTheme(R.attr.itineraryListSelected, theme);
        }
        if (i2 == 2) {
            return getDrawableFromTheme(R.attr.itineraryMapSelected, theme);
        }
        if (i2 == 3) {
            return getDrawableFromTheme(R.attr.itinerarySummarySelected, theme);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int getThemedUnselectedDrawable(Resources.Theme theme) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return getDrawableFromTheme(R.attr.itineraryListUnselected, theme);
        }
        if (i2 == 2) {
            return getDrawableFromTheme(R.attr.itineraryMapUnselected, theme);
        }
        if (i2 == 3) {
            return getDrawableFromTheme(R.attr.itinerarySummaryUnselected, theme);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getDrawable(Resources.Theme theme, boolean useThemeDrawables, boolean isToggleSelected, ToggleWorkFlowType toggleWorkFlowType) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(toggleWorkFlowType, "toggleWorkFlowType");
        if (useThemeDrawables) {
            return (toggleWorkFlowType == ToggleWorkFlowType.ITINERARY && isToggleSelected) ? getThemedSelectedDrawable(theme) : getThemedUnselectedDrawable(theme);
        }
        return (toggleWorkFlowType == ToggleWorkFlowType.ITINERARY && isToggleSelected) ? getDefaultSelectedDrawable() : getDefaultUnselectedDrawable();
    }
}
