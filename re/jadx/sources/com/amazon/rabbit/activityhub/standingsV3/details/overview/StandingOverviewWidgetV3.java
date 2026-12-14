package com.amazon.rabbit.activityhub.standingsV3.details.overview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geospatial.ui.MapViewExpandableWidget$$ExternalSyntheticOutline0;
import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.databinding.WidgetActivityhubStandingV3OverviewBinding;
import com.amazon.rabbit.activityhub.standingsV3.performanceInsight.alert.PerformanceInsightCardEventHandler;
import com.amazon.rabbit.activityhub.standingsV3.performanceInsight.alert.PerformanceInsightWidget;
import com.amazon.rabbit.activityhub.standingsV3.performanceInsight.alert.PerformanceInsightWidgetViewState;
import com.amazon.rabbit.activityhub.utils.ImageUtils;
import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanView$$ExternalSyntheticLambda0;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;
import com.amazon.rabbit.lapin.presentation.view.ViewUtils;
import com.amazon.rabbit.lapin.stringservice.StringKeyV2;
import com.amazon.rabbit.lapin.stringservice.StringService;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: StandingOverviewWidgetV3.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010!\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0017\u0010%\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010'R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetV3;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "imageUtils", "Lcom/amazon/rabbit/activityhub/utils/ImageUtils;", "dispatcher", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/alert/PerformanceInsightCardEventHandler;", "binding", "Lcom/amazon/rabbit/activityhub/databinding/WidgetActivityhubStandingV3OverviewBinding;", "render", "", "viewState", "Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetViewStateV3;", "renderPerformanceInsights", "addTitleTextAnimations", "animatorSet", "Landroid/animation/AnimatorSet;", "renderTitleText", "addAtRiskAlertAnimations", "renderAtRiskAlert", "addSubtitleTextAnimations", "renderStandingsSubtitle", "addProgressBarAnimations", "getProgressBarSlideAnimator", "Landroid/animation/Animator;", "renderProgressBar", "setProgress", "progressValue", "(Ljava/lang/Integer;)V", "StringKey", "Companion", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StandingOverviewWidgetV3 extends LinearLayout {
    private static final long AT_RISK_ALERT_ANIMATION_DELAY = 1100;
    private static final int AT_RISK_RANGE_END = 3;
    private static final int AT_RISK_RANGE_START = 1;
    private static final long DEFAULT_ANIMATION_DURATION = 300;
    private static final int MAX_PROGRESS_VALUE = 12;
    private static final int NOT_AT_RISK_RANGE_END = 12;
    private static final int NOT_AT_RISK_RANGE_START = 4;
    private static final long PROGRESSBAR_ANIMATION_DELAY = 0;
    private static final int SLIDER_ANIMATION_DURATION = 600;
    private static final long STANDING_SUBTITLE_IN_ANIMATION_DELAY = 800;
    private static final long STANDING_TITLE_IN_ANIMATION_DELAY = 700;
    private static final long STANDING_TITLE_OUT_ANIMATION_DELAY = 300;
    private final WidgetActivityhubStandingV3OverviewBinding binding;
    private PerformanceInsightCardEventHandler dispatcher;
    private ImageUtils imageUtils;
    private StringService stringService;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final PathInterpolator LM_CURVE_1 = new PathInterpolator(0.4f, 0.0f, 0.3f, 1.0f);
    private static final PathInterpolator LM_CURVE_3 = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
    private static final PathInterpolator LM_CURVE_4 = new PathInterpolator(0.0f, 0.0f, 0.35f, 1.0f);

    /* JADX INFO: compiled from: StandingOverviewWidgetV3.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0014\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetV3$Companion;", "", "<init>", "()V", "MAX_PROGRESS_VALUE", "", "AT_RISK_RANGE_START", "AT_RISK_RANGE_END", "NOT_AT_RISK_RANGE_START", "NOT_AT_RISK_RANGE_END", "LM_CURVE_1", "Landroid/view/animation/PathInterpolator;", "getLM_CURVE_1$annotations", "LM_CURVE_3", "getLM_CURVE_3$annotations", "LM_CURVE_4", "getLM_CURVE_4$annotations", "SLIDER_ANIMATION_DURATION", "DEFAULT_ANIMATION_DURATION", "", "PROGRESSBAR_ANIMATION_DELAY", "STANDING_TITLE_OUT_ANIMATION_DELAY", "STANDING_TITLE_IN_ANIMATION_DELAY", "STANDING_SUBTITLE_IN_ANIMATION_DELAY", "AT_RISK_ALERT_ANIMATION_DELAY", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getLM_CURVE_1$annotations() {
        }

        private static /* synthetic */ void getLM_CURVE_3$annotations() {
        }

        private static /* synthetic */ void getLM_CURVE_4$annotations() {
        }
    }

    /* JADX INFO: compiled from: StandingOverviewWidgetV3.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/overview/StandingOverviewWidgetV3$StringKey;", "Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AT_RISK_ALERT", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum StringKey implements StringKeyV2 {
        AT_RISK_ALERT("StandingsV3_Widget_AtRisk_Description");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        StringKey(String str) {
            this.value = str;
        }

        public static EnumEntries<StringKey> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.rabbit.lapin.stringservice.StringKeyV2
        public String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandingOverviewWidgetV3(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        WidgetActivityhubStandingV3OverviewBinding widgetActivityhubStandingV3OverviewBindingInflate = WidgetActivityhubStandingV3OverviewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(widgetActivityhubStandingV3OverviewBindingInflate, "inflate(...)");
        this.binding = widgetActivityhubStandingV3OverviewBindingInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandingOverviewWidgetV3(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        WidgetActivityhubStandingV3OverviewBinding widgetActivityhubStandingV3OverviewBindingInflate = WidgetActivityhubStandingV3OverviewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(widgetActivityhubStandingV3OverviewBindingInflate, "inflate(...)");
        this.binding = widgetActivityhubStandingV3OverviewBindingInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandingOverviewWidgetV3(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        WidgetActivityhubStandingV3OverviewBinding widgetActivityhubStandingV3OverviewBindingInflate = WidgetActivityhubStandingV3OverviewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(widgetActivityhubStandingV3OverviewBindingInflate, "inflate(...)");
        this.binding = widgetActivityhubStandingV3OverviewBindingInflate;
    }

    private final void addAtRiskAlertAnimations(StandingOverviewWidgetViewStateV3 viewState, AnimatorSet animatorSet) {
        if (viewState.isAtRisk()) {
            MeridianAlert meridianAlert = this.binding.activityHubRewardsDetailsAtRiskBanner;
            StringService stringService = this.stringService;
            if (stringService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stringService");
                stringService = null;
            }
            meridianAlert.setMessage(stringService.getString(StringKey.AT_RISK_ALERT, new String[0]));
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            MeridianAlert activityHubRewardsDetailsAtRiskBanner = this.binding.activityHubRewardsDetailsAtRiskBanner;
            Intrinsics.checkNotNullExpressionValue(activityHubRewardsDetailsAtRiskBanner, "activityHubRewardsDetailsAtRiskBanner");
            int viewHeight = viewUtils.getViewHeight(activityHubRewardsDetailsAtRiskBanner, this.binding.standingDetailsV3StandingsLabelText.getWidth());
            this.binding.activityHubRewardsDetailsAtRiskBanner.getLayoutParams().height = 0;
            this.binding.activityHubRewardsDetailsAtRiskBanner.requestLayout();
            this.binding.activityHubRewardsDetailsAtRiskBanner.setVisibility(0);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, viewHeight);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(LM_CURVE_4);
            valueAnimatorOfInt.addUpdateListener(new LHYScanView$$ExternalSyntheticLambda0(this, 1));
            animatorSet.play(valueAnimatorOfInt).after(AT_RISK_ALERT_ANIMATION_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAtRiskAlertAnimations$lambda$1(StandingOverviewWidgetV3 standingOverviewWidgetV3, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = standingOverviewWidgetV3.binding.activityHubRewardsDetailsAtRiskBanner.getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        standingOverviewWidgetV3.binding.activityHubRewardsDetailsAtRiskBanner.requestLayout();
    }

    private final void addProgressBarAnimations(StandingOverviewWidgetViewStateV3 viewState, AnimatorSet animatorSet) {
        animatorSet.play(getProgressBarSlideAnimator(viewState)).after(0L);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.amazon.rabbit.activityhub.standingsV3.details.overview.StandingOverviewWidgetV3.addProgressBarAnimations.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                System.out.println((Object) "Animation ended");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
    }

    private final void addSubtitleTextAnimations(StandingOverviewWidgetViewStateV3 viewState, AnimatorSet animatorSet) {
        this.binding.standingDetailsV3StandingsSubtitleText.setText(viewState.getDriversNewStanding().getStandingSubtitleLabelText());
        MarkdownTextView standingDetailsV3StandingsSubtitleText = this.binding.standingDetailsV3StandingsSubtitleText;
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(standingDetailsV3StandingsSubtitleText, "standingDetailsV3StandingsSubtitleText");
        standingDetailsV3StandingsSubtitleText.setTranslationY(viewUtils.getViewHeight(standingDetailsV3StandingsSubtitleText, this.binding.standingDetailsV3StandingsLabelText.getWidth()));
        this.binding.standingDetailsV3StandingsSubtitleText.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.standingDetailsV3StandingsSubtitleText, (Property<MarkdownTextView, Float>) View.TRANSLATION_Y, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(LM_CURVE_4);
        animatorSet.play(objectAnimatorOfFloat).after(800L);
    }

    private final void addTitleTextAnimations(final StandingOverviewWidgetViewStateV3 viewState, AnimatorSet animatorSet) {
        this.binding.standingDetailsV3StandingsLabelText.setText(viewState.getDriversPreviousStanding().getStandingLabelText());
        MarkdownTextView markdownTextView = this.binding.standingDetailsV3StandingsLabelText;
        float[] fArr = {markdownTextView.getHeight()};
        Property property = View.TRANSLATION_Y;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(markdownTextView, (Property<MarkdownTextView, Float>) property, fArr);
        objectAnimatorOfFloat.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.amazon.rabbit.activityhub.standingsV3.details.overview.StandingOverviewWidgetV3$addTitleTextAnimations$lambda$0$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.this$0.binding.standingDetailsV3StandingsLabelText.setText(viewState.getDriversNewStanding().getStandingLabelText());
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.setInterpolator(LM_CURVE_3);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.binding.standingDetailsV3StandingsLabelText, (Property<MarkdownTextView, Float>) property, 0.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(LM_CURVE_4);
        animatorSet.play(objectAnimatorOfFloat).after(300L);
        animatorSet.play(objectAnimatorOfFloat2).after(700L);
    }

    private final Animator getProgressBarSlideAnimator(StandingOverviewWidgetViewStateV3 viewState) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(viewState.getDriversPreviousStanding().getProgressValue() * 600, viewState.getDriversNewStanding().getProgressValue() * 600);
        valueAnimatorOfInt.setDuration(600L);
        valueAnimatorOfInt.setInterpolator(LM_CURVE_1);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amazon.rabbit.activityhub.standingsV3.details.overview.StandingOverviewWidgetV3$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StandingOverviewWidgetV3.getProgressBarSlideAnimator$lambda$1(this.f$0, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getProgressBarSlideAnimator$lambda$1(StandingOverviewWidgetV3 standingOverviewWidgetV3, ValueAnimator valueAnimator) {
        standingOverviewWidgetV3.setProgress((Integer) MapViewExpandableWidget$$ExternalSyntheticOutline0.m(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int"));
    }

    private final void renderAtRiskAlert(StandingOverviewWidgetViewStateV3 viewState) {
        if (viewState.isAtRisk()) {
            this.binding.activityHubRewardsDetailsAtRiskBanner.setVisibility(0);
            MeridianAlert meridianAlert = this.binding.activityHubRewardsDetailsAtRiskBanner;
            StringService stringService = this.stringService;
            if (stringService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stringService");
                stringService = null;
            }
            meridianAlert.setMessage(stringService.getString(StringKey.AT_RISK_ALERT, new String[0]));
        }
    }

    private final void renderPerformanceInsights(StandingOverviewWidgetViewStateV3 viewState) {
        LinearLayout linearLayout = this.binding.standingDetailsV3OverviewPerformanceInsightCardContainer;
        PerformanceInsightWidgetViewState performanceInsightWidgetViewState = viewState.getPerformanceInsightWidgetViewState();
        if (performanceInsightWidgetViewState == null) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        linearLayout.removeAllViews();
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PerformanceInsightCardEventHandler performanceInsightCardEventHandler = this.dispatcher;
        ImageUtils imageUtils = null;
        if (performanceInsightCardEventHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
            performanceInsightCardEventHandler = null;
        }
        ImageUtils imageUtils2 = this.imageUtils;
        if (imageUtils2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageUtils");
        } else {
            imageUtils = imageUtils2;
        }
        PerformanceInsightWidget performanceInsightWidget = new PerformanceInsightWidget(context, performanceInsightCardEventHandler, imageUtils);
        linearLayout.addView(performanceInsightWidget);
        performanceInsightWidget.render(performanceInsightWidgetViewState);
    }

    private final void renderProgressBar(StandingOverviewWidgetViewStateV3 viewState) {
        int i2;
        int progressValue = viewState.getDriversNewStanding().getProgressValue();
        if (1 > progressValue || progressValue >= 4) {
            i2 = (4 > progressValue || progressValue >= 13) ? R.color.activityHubEmptySlider : R.color.activityHubDefaultStandingsV3Slider;
        } else {
            i2 = R.color.activityHubAtRiskV3Slider;
        }
        this.binding.standingDetailsV3ProgressBar.setProgress(Integer.valueOf(viewState.getDriversNewStanding().getProgressValue()), 12, Integer.valueOf(i2));
    }

    private final void renderStandingsSubtitle(StandingOverviewWidgetViewStateV3 viewState) {
        String standingSubtitleLabelText = viewState.getDriversNewStanding().getStandingSubtitleLabelText();
        if (standingSubtitleLabelText != null) {
            this.binding.standingDetailsV3StandingsSubtitleText.setVisibility(0);
            this.binding.standingDetailsV3StandingsSubtitleText.setText(standingSubtitleLabelText);
        }
    }

    private final void renderTitleText(StandingOverviewWidgetViewStateV3 viewState) {
        this.binding.standingDetailsV3StandingsLabelText.setText(viewState.getDriversNewStanding().getStandingLabelText());
    }

    private final void setProgress(Integer progressValue) {
        int i2;
        IntRange intRange = new IntRange(600, 1800, 1);
        if (progressValue == null || !intRange.contains(progressValue.intValue())) {
            i2 = (progressValue == null || !new IntRange(2400, LocationCadenceConstants.DEFAULT_MAX_BOOST_DURATION_SECONDS, 1).contains(progressValue.intValue())) ? R.color.activityHubEmptySlider : R.color.activityHubDefaultStandingsV3Slider;
        } else {
            i2 = R.color.activityHubAtRiskV3Slider;
        }
        this.binding.standingDetailsV3ProgressBar.setProgress(progressValue, Integer.valueOf(getResources().getInteger(R.integer.standingWidgetProgressBarDefaultMaxValue) * 600), Integer.valueOf(i2));
    }

    public final void render(StringService stringService, PerformanceInsightCardEventHandler dispatcher, StandingOverviewWidgetViewStateV3 viewState, ImageUtils imageUtils) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(imageUtils, "imageUtils");
        this.stringService = stringService;
        this.dispatcher = dispatcher;
        this.imageUtils = imageUtils;
        AnimatorSet animatorSet = new AnimatorSet();
        if (viewState.getShowStandingsChangeAnimation()) {
            addTitleTextAnimations(viewState, animatorSet);
            addAtRiskAlertAnimations(viewState, animatorSet);
        } else {
            renderTitleText(viewState);
            renderAtRiskAlert(viewState);
        }
        if (!viewState.getShowStandingSubtitleTextAnimation() || viewState.getDriversNewStanding().getStandingSubtitleLabelText() == null) {
            renderStandingsSubtitle(viewState);
        } else {
            addSubtitleTextAnimations(viewState, animatorSet);
        }
        if (viewState.getShowProgressAnimation()) {
            addProgressBarAnimations(viewState, animatorSet);
        } else {
            renderProgressBar(viewState);
        }
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
        if (!childAnimations.isEmpty()) {
            animatorSet.start();
        }
        renderPerformanceInsights(viewState);
    }
}
