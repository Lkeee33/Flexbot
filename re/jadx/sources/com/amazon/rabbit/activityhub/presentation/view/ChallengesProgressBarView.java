package com.amazon.rabbit.activityhub.presentation.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.databinding.ViewActivityhubChallengesProgressBarBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesProgressBarView.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J \u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/presentation/view/ChallengesProgressBarView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/amazon/rabbit/activityhub/databinding/ViewActivityhubChallengesProgressBarBinding;", "groupedSeekBar", "", "Landroid/widget/SeekBar;", "progress", "", TypedValues.AttributesType.S_TARGET, "tintColor", "setProgress", "", "showSingleBarProgress", "showMultiBarProgress", "updateProgressBar", "progressBarIdx", "progressValue", "progressColorRes", "resetView", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChallengesProgressBarView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewActivityhubChallengesProgressBarBinding binding;
    private final List<SeekBar> groupedSeekBar;
    private int progress;
    private int target;
    private int tintColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengesProgressBarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.tintColor = R.color.activityHubChallengesSlider;
        ViewActivityhubChallengesProgressBarBinding viewActivityhubChallengesProgressBarBindingInflate = ViewActivityhubChallengesProgressBarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewActivityhubChallengesProgressBarBindingInflate, "inflate(...)");
        this.binding = viewActivityhubChallengesProgressBarBindingInflate;
        this.groupedSeekBar = CollectionsKt__CollectionsKt.listOf((Object[]) new SeekBar[]{viewActivityhubChallengesProgressBarBindingInflate.activityHubSeekBar1of5View, viewActivityhubChallengesProgressBarBindingInflate.activityHubSeekBar2of5View, viewActivityhubChallengesProgressBarBindingInflate.activityHubSeekBar3of5View, viewActivityhubChallengesProgressBarBindingInflate.activityHubSeekBar4of5View, viewActivityhubChallengesProgressBarBindingInflate.activityHubSeekBar5of5View});
        resetView();
    }

    private final void resetView() {
        int size = this.groupedSeekBar.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.groupedSeekBar.get(i2).setVisibility(0);
            this.groupedSeekBar.get(i2).setMax(100);
            updateProgressBar(i2, 0, R.color.activityHubEmptySlider);
        }
    }

    public static /* synthetic */ void setProgress$default(ChallengesProgressBarView challengesProgressBarView, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i4 = R.color.activityHubChallengesSlider;
        }
        challengesProgressBarView.setProgress(i2, i3, i4);
    }

    private final void showMultiBarProgress(int progress, int target) {
        int size = this.groupedSeekBar.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 < progress) {
                updateProgressBar(i2, 100, this.tintColor);
            } else if (i2 < target) {
                updateProgressBar(i2, 0, this.tintColor);
            } else {
                this.groupedSeekBar.get(i2).setVisibility(8);
            }
        }
    }

    private final void showSingleBarProgress(int progress, int target) {
        int size = this.groupedSeekBar.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 == 0) {
                updateProgressBar(i2, (progress * 100) / target, this.tintColor);
            } else {
                this.groupedSeekBar.get(i2).setVisibility(8);
            }
        }
    }

    private final void updateProgressBar(int progressBarIdx, int progressValue, int progressColorRes) {
        this.groupedSeekBar.get(progressBarIdx).setProgressTintList(ColorStateList.valueOf(ContextCompat.getColor(getContext(), progressColorRes)));
        this.groupedSeekBar.get(progressBarIdx).setProgress(progressValue);
        this.groupedSeekBar.get(progressBarIdx).setThumb(getContext().getDrawable(R.color.transparent));
        this.groupedSeekBar.get(progressBarIdx).getThumb().setLevel(0);
        this.groupedSeekBar.get(progressBarIdx).setEnabled(false);
    }

    public final void setProgress(int progress, int target, int tintColor) {
        this.progress = progress;
        this.target = target;
        this.tintColor = tintColor;
        if (target > this.groupedSeekBar.size()) {
            showSingleBarProgress(progress, target);
        } else {
            showMultiBarProgress(progress, target);
        }
    }
}
