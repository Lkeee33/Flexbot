package com.amazon.flex.scheduling.offers.common.text;

import android.content.Context;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.shared.models.AccessibilityFeature;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessibilityText.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toDisplayText", "", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityFeature;", "context", "Landroid/content/Context;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AccessibilityTextKt {
    public static final String toDisplayText(AccessibilityFeature accessibilityFeature, Context context) {
        Intrinsics.checkNotNullParameter(accessibilityFeature, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (accessibilityFeature instanceof AccessibilityFeature.FloorLevels) {
            AccessibilityFeature.FloorLevels floorLevels = (AccessibilityFeature.FloorLevels) accessibilityFeature;
            String quantityString = floorLevels.getHasMultipleLevels() ? context.getResources().getQuantityString(R.plurals.offer_details_multiple_floor_levels_accessibility_label, floorLevels.getLevels(), Integer.valueOf(floorLevels.getLevels())) : context.getString(R.string.offer_details_no_floor_levels_accessibility_label);
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }
        if (accessibilityFeature instanceof AccessibilityFeature.Elevator) {
            String string = context.getString(((AccessibilityFeature.Elevator) accessibilityFeature).isAvailable() ? R.string.offer_details_elevator_available_accessibility_label : R.string.offer_details_elevator_not_available_accessibility_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!(accessibilityFeature instanceof AccessibilityFeature.Ramp)) {
            throw new NoWhenBranchMatchedException();
        }
        String string2 = context.getString(((AccessibilityFeature.Ramp) accessibilityFeature).isAvailable() ? R.string.offer_details_ramp_available_accessibility_label : R.string.offer_details_ramp_not_available_accessibility_label);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }
}
