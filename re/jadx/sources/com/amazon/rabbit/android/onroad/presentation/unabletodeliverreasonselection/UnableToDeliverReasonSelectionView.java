package com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.accessinformation.accessdialog.modal.UnlockGuardrailRdsModalFactoryImpl$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rabbit.android.shared.util.ResourceUtils;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.footer.RDSFooter;
import com.amazon.simplex.EventDispatcher;
import com.google.android.flexbox.FlexboxLayout;
import com.scandit.datacapture.id.internal.module.ui.MdocScanningView$$ExternalSyntheticLambda1;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverReasonSelectionView.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0!H\u0002J\u0018\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u001aH\u0002J\f\u0010-\u001a\u00020\u001c*\u00020\u0018H\u0002J&\u0010.\u001a\u00020\u001c*\u00020\u00182\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020&H\u0002J\f\u00104\u001a\u00020\u001c*\u000205H\u0002J\u0010\u00106\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u0018H\u0002J\f\u00107\u001a\u00020\u001c*\u00020\u0018H\u0002J\b\u00108\u001a\u00020\u001cH\u0002J\u0006\u00109\u001a\u00020\u001cR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent;", "getDispatcher$RabbitAndroidOnRoad_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitAndroidOnRoad_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "reasonListRoot", "Landroid/widget/LinearLayout;", "sectionsContainer", "continueFooter", "Lcom/amazon/rds/footer/RDSFooter;", "continueButton", "Lcom/amazon/meridian/button/MeridianButton;", "childContainer", "getChildContainer$RabbitAndroidOnRoad_release", "()Landroid/widget/FrameLayout;", "selectedChip", "Landroid/view/View;", "selectedOption", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;", "render", "", "viewState", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState;", "renderReasonList", "sections", "", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonSection;", "headerView", "Lcom/amazon/meridian/text/MeridianText;", "title", "", "chipFlow", "Lcom/google/android/flexbox/FlexboxLayout;", "options", "chip", "parent", "option", "addPressFeedback", "setUpIcon", "iconViewId", "", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", MetricsConstants.DESCRIPTION, "applyContentTint", "Lcom/amazon/meridian/icon/MeridianIcon;", "selectChip", "refreshIconTints", "showChildContainer", "showReasonList", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnableToDeliverReasonSelectionView extends FrameLayout {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float ICON_SCALE = 0.67f;

    @Deprecated
    public static final float PRESSED_SCALE = 0.95f;

    @Deprecated
    public static final long PRESS_ANIM_MS = 80;
    private final FrameLayout childContainer;
    private final MeridianButton continueButton;
    private final RDSFooter continueFooter;
    public EventDispatcher<? super UnableToDeliverReasonSelectionEvent> dispatcher;
    private final LinearLayout reasonListRoot;
    private final LinearLayout sectionsContainer;
    private View selectedChip;
    private ReasonOption selectedOption;

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionView$Companion;", "", "<init>", "()V", "ICON_SCALE", "", "PRESSED_SCALE", "PRESS_ANIM_MS", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnableToDeliverReasonSelectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_unable_to_deliver_reason_selection, this);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(ResourceUtils.getColorFromAttr$default(ResourceUtils.INSTANCE, context, R.attr.meridianThemeBackgroundPrimaryDefault, null, false, 12, null));
        View viewFindViewById = findViewById(R.id.reason_list_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.reasonListRoot = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.reason_sections_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        this.sectionsContainer = linearLayout;
        linearLayout.setMotionEventSplittingEnabled(false);
        View viewFindViewById3 = findViewById(R.id.reason_continue_footer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.continueFooter = (RDSFooter) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.reason_continue_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        MeridianButton meridianButton = (MeridianButton) viewFindViewById4;
        this.continueButton = meridianButton;
        View viewFindViewById5 = findViewById(R.id.child_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.childContainer = (FrameLayout) viewFindViewById5;
        meridianButton.setText(context.getString(R.string.continueButton));
        meridianButton.setOnClickListener(new MdocScanningView$$ExternalSyntheticLambda1(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(UnableToDeliverReasonSelectionView unableToDeliverReasonSelectionView, View view) {
        ReasonOption reasonOption = unableToDeliverReasonSelectionView.selectedOption;
        if (reasonOption == null) {
            return;
        }
        unableToDeliverReasonSelectionView.getDispatcher$RabbitAndroidOnRoad_release().dispatchEvent(new UnableToDeliverReasonSelectionEvent.ReasonSelected(reasonOption));
    }

    private final void addPressFeedback(View view) {
        view.setOnTouchListener(new UnableToDeliverReasonSelectionView$$ExternalSyntheticLambda2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addPressFeedback$lambda$0(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80L).start();
            return false;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return false;
        }
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
        return false;
    }

    private final void applyContentTint(MeridianIcon meridianIcon) {
        ColorStateList colorStateList = meridianIcon.getContext().getColorStateList(R.color.utd_reason_chip_label_color);
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(...)");
        int[] drawableState = meridianIcon.getDrawableState();
        Intrinsics.checkNotNullExpressionValue(drawableState, "getDrawableState(...)");
        meridianIcon.setTintStateList(colorStateList, drawableState);
    }

    private final View chip(FlexboxLayout parent, ReasonOption option) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.view_utd_reason_chip, (ViewGroup) parent, false);
        ((MeridianText) viewInflate.findViewById(R.id.utd_reason_chip_label)).setText(option.getDisplayText());
        Intrinsics.checkNotNull(viewInflate);
        int i2 = R.id.utd_reason_chip_leading_icon;
        MeridianIcon.Icon icon = MeridianIcon.Icon.LOCK;
        if (!option.isLocked()) {
            icon = null;
        }
        String string = getContext().getString(R.string.utd_reason_locked_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setUpIcon(viewInflate, i2, icon, string);
        int i3 = R.id.utd_reason_chip_trailing_icon;
        MeridianIcon.Icon icon2 = option.getShowCameraIcon() ? MeridianIcon.Icon.CAMERA : null;
        String string2 = getContext().getString(R.string.utd_reason_photo_required_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setUpIcon(viewInflate, i3, icon2, string2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.utd_reason_selection_spacing);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.flexbox.FlexboxLayout.LayoutParams");
        ((FlexboxLayout.LayoutParams) layoutParams).setMargins(0, 0, dimensionPixelSize, dimensionPixelSize);
        addPressFeedback(viewInflate);
        viewInflate.setOnClickListener(new UnlockGuardrailRdsModalFactoryImpl$$ExternalSyntheticLambda2(this, viewInflate, 1, option));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chip$lambda$2(UnableToDeliverReasonSelectionView unableToDeliverReasonSelectionView, View view, ReasonOption reasonOption, View view2) {
        Intrinsics.checkNotNull(view);
        unableToDeliverReasonSelectionView.selectChip(view);
        unableToDeliverReasonSelectionView.selectedOption = reasonOption;
        unableToDeliverReasonSelectionView.continueFooter.setVisibility(0);
    }

    private final FlexboxLayout chipFlow(List<ReasonOption> options) {
        FlexboxLayout flexboxLayout = new FlexboxLayout(getContext());
        flexboxLayout.setFlexWrap(1);
        flexboxLayout.setMotionEventSplittingEnabled(false);
        flexboxLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Iterator<T> it = options.iterator();
        while (it.hasNext()) {
            flexboxLayout.addView(chip(flexboxLayout, (ReasonOption) it.next()));
        }
        return flexboxLayout;
    }

    private final MeridianText headerView(String title) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MeridianText meridianText = new MeridianText(context, null, 0, 6, null);
        meridianText.setText(title);
        meridianText.setTypeface(meridianText.getTypeface(), 1);
        int dimensionPixelSize = meridianText.getResources().getDimensionPixelSize(R.dimen.utd_reason_selection_spacing);
        meridianText.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
        return meridianText;
    }

    private final void refreshIconTints(View view) {
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.utd_reason_chip_leading_icon), Integer.valueOf(R.id.utd_reason_chip_trailing_icon)}).iterator();
        while (it.hasNext()) {
            MeridianIcon meridianIcon = (MeridianIcon) view.findViewById(((Number) it.next()).intValue());
            if (meridianIcon != null) {
                if (meridianIcon.getVisibility() != 0) {
                    meridianIcon = null;
                }
                if (meridianIcon != null) {
                    applyContentTint(meridianIcon);
                }
            }
        }
    }

    private final void renderReasonList(List<ReasonSection> sections) {
        this.reasonListRoot.setVisibility(0);
        this.childContainer.setVisibility(8);
        this.selectedChip = null;
        this.selectedOption = null;
        this.continueFooter.setVisibility(8);
        this.sectionsContainer.removeAllViews();
        for (ReasonSection reasonSection : sections) {
            LinearLayout linearLayout = this.sectionsContainer;
            String string = getContext().getString(reasonSection.getCategory().getHeaderRes());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            linearLayout.addView(headerView(string));
            this.sectionsContainer.addView(chipFlow(reasonSection.getOptions()));
        }
    }

    private final void selectChip(View chip) {
        View view = this.selectedChip;
        if (view == chip) {
            return;
        }
        if (view != null) {
            view.setSelected(false);
            refreshIconTints(view);
        }
        chip.setSelected(true);
        refreshIconTints(chip);
        this.selectedChip = chip;
    }

    private final void setUpIcon(View view, int i2, MeridianIcon.Icon icon, String str) {
        MeridianIcon meridianIcon = (MeridianIcon) view.findViewById(i2);
        if (icon == null) {
            Intrinsics.checkNotNull(meridianIcon);
            meridianIcon.setVisibility(8);
            return;
        }
        meridianIcon.setIcon(icon);
        meridianIcon.setContentDescription(str);
        Intrinsics.checkNotNull(meridianIcon);
        applyContentTint(meridianIcon);
        meridianIcon.setScaleX(0.67f);
        meridianIcon.setScaleY(0.67f);
        meridianIcon.setVisibility(0);
    }

    private final void showChildContainer() {
        this.reasonListRoot.setVisibility(8);
        this.childContainer.setVisibility(0);
    }

    /* JADX INFO: renamed from: getChildContainer$RabbitAndroidOnRoad_release, reason: from getter */
    public final FrameLayout getChildContainer() {
        return this.childContainer;
    }

    public final EventDispatcher<UnableToDeliverReasonSelectionEvent> getDispatcher$RabbitAndroidOnRoad_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void render(UnableToDeliverReasonSelectionViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof UnableToDeliverReasonSelectionViewState.Loading) {
            return;
        }
        if (viewState instanceof UnableToDeliverReasonSelectionViewState.ReasonList) {
            renderReasonList(((UnableToDeliverReasonSelectionViewState.ReasonList) viewState).getSections());
        } else {
            if (!(viewState instanceof UnableToDeliverReasonSelectionViewState.ChildActive)) {
                throw new NoWhenBranchMatchedException();
            }
            showChildContainer();
        }
    }

    public final void setDispatcher$RabbitAndroidOnRoad_release(EventDispatcher<? super UnableToDeliverReasonSelectionEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }

    public final void showReasonList() {
        this.reasonListRoot.setVisibility(0);
        this.childContainer.setVisibility(8);
    }
}
