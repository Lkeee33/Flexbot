package com.amazon.flex.scheduling.instantoffers.ui;

import android.content.Context;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StationClosedView.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/StationClosedView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "reopenTime", "Lcom/amazon/meridian/text/MeridianText;", "setReopenTime", "", "timeInMillis", "", "sntpNowTime", "formatReopenTime", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StationClosedView extends LinearLayout {
    public static final int $stable = 8;
    private final MeridianText reopenTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StationClosedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.station_closed_view, this);
        View viewFindViewById = findViewById(R.id.station_closed_reopen_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.reopenTime = (MeridianText) viewFindViewById;
    }

    public /* synthetic */ StationClosedView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final String formatReopenTime(long timeInMillis, long sntpNowTime) {
        String dateTime = DateUtils.formatDateTime(getContext(), timeInMillis, 1);
        long j2 = timeInMillis - sntpNowTime;
        if (j2 <= 86400000 && j2 >= 0) {
            String string = getContext().getString(R.string.io_station_info_closed_status_reopen_desc, dateTime);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getContext().getString(R.string.io_station_info_closed_status_reopen_desc_full_date_time, DateUtils.formatDateTime(getContext(), timeInMillis, 24), dateTime);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void setReopenTime(long timeInMillis, long sntpNowTime) {
        this.reopenTime.setText(formatReopenTime(timeInMillis, sntpNowTime));
    }
}
