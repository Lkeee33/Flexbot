package com.amazon.rabbit.activityhub.presentation.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.databinding.WidgetActivityhubProgressBarV3Binding;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressBarV3View.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/activityhub/presentation/view/ProgressBarV3View;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/amazon/rabbit/activityhub/databinding/WidgetActivityhubProgressBarV3Binding;", "groupedSeekBar", "", "Landroid/widget/SeekBar;", "groupedProgressBarMaxValue", "", "progressBarSectionMaxValue", "progressValue", "progressMaxValue", "progressColorRes", "setProgress", "", "overallProgressValue", "overallProgressMaxValue", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "updateProgressBar", "progressBarIdx", "resetView", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProgressBarV3View extends LinearLayout {
    public static final int $stable = 8;
    private final WidgetActivityhubProgressBarV3Binding binding;
    private final int groupedProgressBarMaxValue;
    private final List<SeekBar> groupedSeekBar;
    private final int progressBarSectionMaxValue;
    private int progressColorRes;
    private int progressMaxValue;
    private int progressValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressBarV3View(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.groupedProgressBarMaxValue = getResources().getInteger(R.integer.activityHubGroupedProgressBarMax);
        this.progressBarSectionMaxValue = getResources().getInteger(R.integer.activityHubProgressBarSectionMax);
        WidgetActivityhubProgressBarV3Binding widgetActivityhubProgressBarV3BindingInflate = WidgetActivityhubProgressBarV3Binding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(widgetActivityhubProgressBarV3BindingInflate, "inflate(...)");
        this.binding = widgetActivityhubProgressBarV3BindingInflate;
        this.groupedSeekBar = CollectionsKt__CollectionsKt.listOf((Object[]) new SeekBar[]{widgetActivityhubProgressBarV3BindingInflate.activityHubSeekBar1of4View, widgetActivityhubProgressBarV3BindingInflate.activityHubSeekBar2of4View, widgetActivityhubProgressBarV3BindingInflate.activityHubSeekBar3of4View, widgetActivityhubProgressBarV3BindingInflate.activityHubSeekBar4of4View});
        resetView();
    }

    private final void resetView() {
        int size = this.groupedSeekBar.size();
        for (int i2 = 0; i2 < size; i2++) {
            updateProgressBar(i2, 0, R.color.activityHubEmptySlider);
            this.groupedSeekBar.get(i2).setOnTouchListener(new ProgressBarV3View$$ExternalSyntheticLambda0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resetView$lambda$0(View view, MotionEvent motionEvent) {
        return true;
    }

    private final void updateProgressBar(int progressBarIdx, int progressValue, int progressColorRes) {
        SeekBar seekBar = this.groupedSeekBar.get(progressBarIdx);
        seekBar.setProgressTintList(ColorStateList.valueOf(ContextCompat.getColor(getContext(), progressColorRes)));
        seekBar.setProgress(progressValue);
        seekBar.getThumb().setVisible(false, false);
    }

    public final void setProgress(Integer overallProgressValue, Integer overallProgressMaxValue, Integer progressColorRes) {
        if (overallProgressValue != null) {
            this.progressValue = overallProgressValue.intValue();
        }
        if (overallProgressMaxValue != null) {
            this.progressMaxValue = overallProgressMaxValue.intValue();
        }
        if (progressColorRes != null) {
            this.progressColorRes = progressColorRes.intValue();
        }
        if (overallProgressMaxValue != null && overallProgressMaxValue.intValue() == 0) {
            return;
        }
        int i2 = (this.progressValue * this.groupedProgressBarMaxValue) / this.progressMaxValue;
        int i3 = this.progressBarSectionMaxValue;
        int i4 = i2 / i3;
        int i5 = i2 % i3;
        int size = this.groupedSeekBar.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 < i4) {
                updateProgressBar(i6, this.progressBarSectionMaxValue, this.progressColorRes);
            } else if (i6 == i4) {
                updateProgressBar(i6, i5, this.progressColorRes);
            } else {
                updateProgressBar(i6, 0, this.progressColorRes);
            }
        }
    }
}
