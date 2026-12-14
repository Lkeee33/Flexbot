package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable;

import a.G$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.dvic.R;
import com.amazon.rabbit.android.dvic.business.avi.utils.ScanStateAVI;
import com.amazon.rabbit.android.dvic.business.avi.utils.TextSelectorAVI;
import com.amazon.rabbit.android.dvic.business.avi.utils.VehicleTypeSelector;
import com.amazon.rabbit.android.dvic.databinding.FragmentAviDefaultBinding;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.dialogs.avi.ScanDidNotWorkModal;
import com.amazon.rabbit.android.guidance.spotlight.bric.ShowSpotlightDialog$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.simplex.EventDispatcher;
import com.google.firebase.messaging.EnhancedIntentService$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AviAvailableView.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'J \u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020*2\u0006\u0010%\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020$2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010/\u001a\u00020$2\u0006\u0010,\u001a\u00020-H\u0002J\u0018\u00100\u001a\u00020$2\u0006\u0010%\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00101\u001a\u00020$2\u0006\u0010,\u001a\u00020-H\u0002J\u0018\u00102\u001a\u00020$2\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0002R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "getDispatcher$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitDriverToVehicle_Android_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "binding", "Lcom/amazon/rabbit/android/dvic/databinding/FragmentAviDefaultBinding;", "mainButton", "Lcom/amazon/meridian/button/MeridianButton;", "secondButton", "titleTextView", "Lcom/amazon/meridian/text/MeridianText;", "descriptionTextView", "vehicleImage", "Landroid/widget/ImageView;", "textSelectorAVI", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/TextSelectorAVI;", "imageSelector", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/VehicleTypeSelector;", "aviTitle", "aviDesc", "aviDescTwo", "aviDescThree", "confirmCheckBox", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "finishParkConfirmation", "Landroid/widget/LinearLayout;", "render", "", "viewState", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableViewState;", "render$RabbitDriverToVehicle_Android_release", "renderScreen", "contract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableContract;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableViewResources;", "scanStateAVI", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "setupMainButton", "setupSecondButton", "updateTextViews", "setupCheckboxForFinishPark", "updateVehicleImage", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AviAvailableView extends FrameLayout {
    public static final int $stable = 8;
    private final MeridianText aviDesc;
    private final MeridianText aviDescThree;
    private final MeridianText aviDescTwo;
    private final MeridianText aviTitle;
    private final FragmentAviDefaultBinding binding;
    private final MeridianCheckbox confirmCheckBox;
    private final MeridianText descriptionTextView;
    public EventDispatcher<? super AviAvailableEvent> dispatcher;
    private final LinearLayout finishParkConfirmation;
    private final VehicleTypeSelector imageSelector;
    private final MeridianButton mainButton;
    private final MeridianButton secondButton;
    private final TextSelectorAVI textSelectorAVI;
    private final MeridianText titleTextView;
    private final ImageView vehicleImage;

    /* JADX INFO: compiled from: AviAvailableView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanStateAVI.values().length];
            try {
                iArr[ScanStateAVI.SCAN_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanStateAVI.SCAN_DRIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanStateAVI.SCAN_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScanStateAVI.PARK_FIRST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AviAvailableView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentAviDefaultBinding fragmentAviDefaultBindingInflate = FragmentAviDefaultBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fragmentAviDefaultBindingInflate, "inflate(...)");
        this.binding = fragmentAviDefaultBindingInflate;
        MeridianButton aviFragmentDefaultBtnMain = fragmentAviDefaultBindingInflate.aviFragmentDefaultBtnMain;
        Intrinsics.checkNotNullExpressionValue(aviFragmentDefaultBtnMain, "aviFragmentDefaultBtnMain");
        this.mainButton = aviFragmentDefaultBtnMain;
        MeridianButton aviFragmentDefaultBtnThird = fragmentAviDefaultBindingInflate.aviFragmentDefaultBtnThird;
        Intrinsics.checkNotNullExpressionValue(aviFragmentDefaultBtnThird, "aviFragmentDefaultBtnThird");
        this.secondButton = aviFragmentDefaultBtnThird;
        MeridianText aviFragmentDefaultTitle = fragmentAviDefaultBindingInflate.aviFragmentDefaultTitle;
        Intrinsics.checkNotNullExpressionValue(aviFragmentDefaultTitle, "aviFragmentDefaultTitle");
        this.titleTextView = aviFragmentDefaultTitle;
        MeridianText aviFragmentDefaultDesc = fragmentAviDefaultBindingInflate.aviFragmentDefaultDesc;
        Intrinsics.checkNotNullExpressionValue(aviFragmentDefaultDesc, "aviFragmentDefaultDesc");
        this.descriptionTextView = aviFragmentDefaultDesc;
        ImageView aviFragmentDefaultImage = fragmentAviDefaultBindingInflate.aviFragmentDefaultImage;
        Intrinsics.checkNotNullExpressionValue(aviFragmentDefaultImage, "aviFragmentDefaultImage");
        this.vehicleImage = aviFragmentDefaultImage;
        this.textSelectorAVI = new TextSelectorAVI();
        this.imageSelector = new VehicleTypeSelector();
        MeridianText aviTitle = fragmentAviDefaultBindingInflate.aviTitle;
        Intrinsics.checkNotNullExpressionValue(aviTitle, "aviTitle");
        this.aviTitle = aviTitle;
        MeridianText aviDesc = fragmentAviDefaultBindingInflate.aviDesc;
        Intrinsics.checkNotNullExpressionValue(aviDesc, "aviDesc");
        this.aviDesc = aviDesc;
        MeridianText aviDesc2 = fragmentAviDefaultBindingInflate.aviDesc2;
        Intrinsics.checkNotNullExpressionValue(aviDesc2, "aviDesc2");
        this.aviDescTwo = aviDesc2;
        MeridianText aviDesc3 = fragmentAviDefaultBindingInflate.aviDesc3;
        Intrinsics.checkNotNullExpressionValue(aviDesc3, "aviDesc3");
        this.aviDescThree = aviDesc3;
        MeridianCheckbox confirmCheckbox = fragmentAviDefaultBindingInflate.confirmCheckbox;
        Intrinsics.checkNotNullExpressionValue(confirmCheckbox, "confirmCheckbox");
        this.confirmCheckBox = confirmCheckbox;
        LinearLayout parkFinishConfirm = fragmentAviDefaultBindingInflate.parkFinishConfirm;
        Intrinsics.checkNotNullExpressionValue(parkFinishConfirm, "parkFinishConfirm");
        this.finishParkConfirmation = parkFinishConfirm;
        confirmCheckbox.setOnCheckedChangeListener(new MeridianCheckbox.OnCheckedChangeListener() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable.AviAvailableView$checkBoxListener$1
            @Override // com.amazon.meridian.checkbox.MeridianCheckbox.OnCheckedChangeListener
            public void onCheckedChanged(MeridianCheckbox view, boolean isChecked) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0.mainButton.setEnabled(isChecked);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean render$lambda$0(View view, MotionEvent motionEvent) {
        return true;
    }

    private final void renderScreen(AviAvailableContract contract, AviAvailableViewResources viewState, ScanStateAVI scanStateAVI) {
        TextSelectorAVI textSelectorAVI = this.textSelectorAVI;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        G$$ExternalSyntheticOutline0.m("User loaded the ", textSelectorAVI.headerTextSelector(scanStateAVI, context), " screen", null, "AviAvailableView");
        setupMainButton(scanStateAVI);
        setupSecondButton(scanStateAVI);
        updateTextViews(viewState, scanStateAVI);
        updateVehicleImage(contract, scanStateAVI);
        setupCheckboxForFinishPark(scanStateAVI);
    }

    private final void setupCheckboxForFinishPark(ScanStateAVI scanStateAVI) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[scanStateAVI.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            this.finishParkConfirmation.setVisibility(8);
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.finishParkConfirmation.setVisibility(0);
        }
    }

    private final void setupMainButton(ScanStateAVI scanStateAVI) {
        MeridianButton meridianButton = this.mainButton;
        TextSelectorAVI textSelectorAVI = this.textSelectorAVI;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        meridianButton.setText(textSelectorAVI.btnTextSelector(scanStateAVI, context));
        this.mainButton.setEnabled(scanStateAVI != ScanStateAVI.PARK_FIRST || this.confirmCheckBox.getMChecked());
        this.mainButton.setOnClickListener(new ShowSpotlightDialog$$ExternalSyntheticLambda0(2, scanStateAVI, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMainButton$lambda$0(ScanStateAVI scanStateAVI, AviAvailableView aviAvailableView, View view) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[scanStateAVI.ordinal()];
        if (i2 == 1) {
            aviAvailableView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(new AviAvailableEvent.TransitionState(ScanStateAVI.PARK_FIRST));
            return;
        }
        if (i2 == 2) {
            aviAvailableView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(AviAvailableEvent.RestartInspection.INSTANCE);
            return;
        }
        if (i2 == 3) {
            RLog.i("AviAvailableView", "User started reduced inspection", (Throwable) null);
            aviAvailableView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(AviAvailableEvent.StartManualInspection.INSTANCE);
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            aviAvailableView.mainButton.setEnabled(false);
            aviAvailableView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(AviAvailableEvent.RestartInspection.INSTANCE);
        }
    }

    private final void setupSecondButton(final ScanStateAVI scanStateAVI) {
        boolean zContains = CollectionsKt__CollectionsKt.listOf((Object[]) new ScanStateAVI[]{ScanStateAVI.SCAN_FAILED, ScanStateAVI.SCAN_DRIVE}).contains(scanStateAVI);
        final MeridianButton meridianButton = this.secondButton;
        meridianButton.setVisibility(zContains ? 0 : 8);
        if (zContains) {
            TextSelectorAVI textSelectorAVI = this.textSelectorAVI;
            Context context = meridianButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            meridianButton.setText(textSelectorAVI.secondBtnTextSelector(scanStateAVI, context));
            meridianButton.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable.AviAvailableView$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AviAvailableView.setupSecondButton$lambda$0$0(scanStateAVI, this, meridianButton, view);
                }
            });
            meridianButton.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSecondButton$lambda$0$0(ScanStateAVI scanStateAVI, AviAvailableView aviAvailableView, MeridianButton meridianButton, View view) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[scanStateAVI.ordinal()];
        if (i2 == 1) {
            aviAvailableView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(new AviAvailableEvent.TransitionState(ScanStateAVI.SCAN_DRIVE));
            return;
        }
        if (i2 != 2) {
            if (i2 != 3 && i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            RLog.e("MeridianButton", "User clicked on second button in an unexpected state: " + scanStateAVI, (Throwable) null);
            return;
        }
        RLog.i("MeridianButton", "User started Full inspection with scanner not working", (Throwable) null);
        ScanDidNotWorkModal scanDidNotWorkModal = new ScanDidNotWorkModal();
        Context context = meridianButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ScanDidNotWorkModal.showModal$default(scanDidNotWorkModal, context, null, 2, null);
        aviAvailableView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(AviAvailableEvent.StartManualInspection.INSTANCE);
    }

    private final void updateTextViews(AviAvailableViewResources viewState, ScanStateAVI scanStateAVI) {
        String strSubTextSelector;
        MeridianText meridianText = this.titleTextView;
        TextSelectorAVI textSelectorAVI = this.textSelectorAVI;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        meridianText.setText(textSelectorAVI.headerTextSelector(scanStateAVI, context));
        MeridianText meridianText2 = this.descriptionTextView;
        int i2 = WhenMappings.$EnumSwitchMapping$0[scanStateAVI.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 4) {
            TextSelectorAVI textSelectorAVI2 = this.textSelectorAVI;
            Context context2 = meridianText2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            strSubTextSelector = textSelectorAVI2.subTextSelector(scanStateAVI, context2);
        } else {
            this.aviTitle.setVisibility(0);
            this.aviDesc.setVisibility(0);
            this.aviDescTwo.setVisibility(0);
            this.aviDescThree.setVisibility(0);
            if (viewState.getDescTextThree().length() > 0) {
                this.aviDesc.post(new EnhancedIntentService$$ExternalSyntheticLambda1(viewState, meridianText2, 1, this));
            } else {
                this.aviDesc.setText(viewState.getDescTextOne());
            }
            this.aviDescTwo.setText(viewState.getDescTextTwo());
            this.aviDescThree.setText(viewState.getDescTextThree());
            TextSelectorAVI textSelectorAVI3 = this.textSelectorAVI;
            Context context3 = meridianText2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            strSubTextSelector = textSelectorAVI3.subTextSelector(scanStateAVI, context3);
        }
        meridianText2.setText(strSubTextSelector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateTextViews$lambda$0$0(AviAvailableViewResources aviAvailableViewResources, MeridianText meridianText, AviAvailableView aviAvailableView) {
        SpannableString spannableString = new SpannableString(aviAvailableViewResources.getDescTextOne());
        spannableString.setSpan(new LeadingMarginSpan.Standard(0, meridianText.getResources().getDimensionPixelSize(R.dimen.margin_default)), 0, spannableString.length(), 17);
        aviAvailableView.aviDesc.setText(spannableString);
        aviAvailableView.aviDesc.requestLayout();
    }

    private final void updateVehicleImage(AviAvailableContract contract, ScanStateAVI scanStateAVI) {
        this.vehicleImage.setImageDrawable(ContextCompat.getDrawable(getContext(), this.imageSelector.getVehicleDrawable(contract.getVehicleType(), scanStateAVI)));
    }

    public final EventDispatcher<AviAvailableEvent> getDispatcher$RabbitDriverToVehicle_Android_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void render$RabbitDriverToVehicle_Android_release(AviAvailableViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        getRootView().setOnTouchListener(new AviAvailableView$$ExternalSyntheticLambda1());
        if (viewState instanceof AviAvailableViewState.Setup) {
            AviAvailableViewState.Setup setup = (AviAvailableViewState.Setup) viewState;
            renderScreen(setup.getAviAvailableContract(), setup.getResources(), setup.getScanState());
        }
    }

    public final void setDispatcher$RabbitDriverToVehicle_Android_release(EventDispatcher<? super AviAvailableEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}
