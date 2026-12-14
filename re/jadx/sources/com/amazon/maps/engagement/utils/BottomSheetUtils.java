package com.amazon.maps.engagement.utils;

import android.content.Context;
import android.view.View;
import com.amazon.maps.engagement.sdk.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: BottomSheetUtils.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u001d\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\rJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000f"}, d2 = {"Lcom/amazon/maps/engagement/utils/BottomSheetUtils;", "", "<init>", "()V", "calculateSheetHeightForContent", "", "context", "Landroid/content/Context;", "contentView", "Landroid/view/View;", "calculateSheetHeightForContent$MapsEngagementAndroidSDK_release", "calculateSheetHeightPercentage", "sheetHeight", "calculateSheetHeightPercentage$MapsEngagementAndroidSDK_release", "calculateContentHeight", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetUtils {
    public static final BottomSheetUtils INSTANCE = new BottomSheetUtils();

    private BottomSheetUtils() {
    }

    private final int calculateContentHeight(Context context, View contentView) {
        contentView.measure(View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return contentView.getMeasuredHeight();
    }

    public final int calculateSheetHeightForContent$MapsEngagementAndroidSDK_release(Context context, View contentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        return context.getResources().getDimensionPixelSize(R.dimen.bottom_sheet_header_height) + calculateContentHeight(context, contentView);
    }

    public final int calculateSheetHeightPercentage$MapsEngagementAndroidSDK_release(Context context, int sheetHeight) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) RangesKt___RangesKt.coerceIn((sheetHeight / context.getResources().getDisplayMetrics().heightPixels) * 100, 0.0f, 100.0f);
    }
}
