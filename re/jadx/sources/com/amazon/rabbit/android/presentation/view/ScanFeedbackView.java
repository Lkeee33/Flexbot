package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.view.ValidationFeedbackAnimationView;
import com.amazon.rabbit.databinding.ScanFeedbackViewBinding;

/* JADX INFO: loaded from: classes27.dex */
public class ScanFeedbackView extends RelativeLayout {
    protected static final int FADE_DURATION = 200;
    protected static final int FADE_OFFSET = 800;
    private Callbacks mCallbacks;
    FrameLayout mDirectiveOverlayLayout;
    MeridianText mDirectiveOverlayText;
    FrameLayout mFeedbackFrame;
    MeridianText mScanFeedbackTextView;
    protected boolean mShouldHideScanFeedbackView;
    protected ToolbarStyling mToolbarStyling;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.presentation.view.ScanFeedbackView$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType;

        static {
            int[] iArr = new int[ScanFeedbackType.values().length];
            $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType = iArr;
            try {
                iArr[ScanFeedbackType.POSITIVE_HANDLE_CONTAINER_WITH_CARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.NEGATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.NEGATIVE_LOCKERS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.WARNING_LOCKERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.PROCESSING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[ScanFeedbackType.RESET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface Callbacks {
        void onAnimationComplete();
    }

    public enum ScanFeedbackType {
        POSITIVE,
        POSITIVE_HANDLE_CONTAINER_WITH_CARE,
        PROCESSING,
        NEGATIVE,
        NEGATIVE_LOCKERS,
        WARNING,
        WARNING_LOCKERS,
        RESET,
        DEFAULT
    }

    public interface ToolbarStyling {
        void setNegativeToolbarStyle();

        void setPositiveToolbarStyle();

        void setRegularToolbarStyle();
    }

    public ScanFeedbackView(Context context) {
        super(context);
        this.mShouldHideScanFeedbackView = false;
        this.mToolbarStyling = new ToolbarStyling() { // from class: com.amazon.rabbit.android.presentation.view.ScanFeedbackView.1
            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setNegativeToolbarStyle() {
            }

            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setPositiveToolbarStyle() {
            }

            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setRegularToolbarStyle() {
            }
        };
        inflateView();
    }

    public ScanFeedbackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mShouldHideScanFeedbackView = false;
        this.mToolbarStyling = new ToolbarStyling() { // from class: com.amazon.rabbit.android.presentation.view.ScanFeedbackView.1
            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setNegativeToolbarStyle() {
            }

            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setPositiveToolbarStyle() {
            }

            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setRegularToolbarStyle() {
            }
        };
        inflateView();
    }

    public ScanFeedbackView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mShouldHideScanFeedbackView = false;
        this.mToolbarStyling = new ToolbarStyling() { // from class: com.amazon.rabbit.android.presentation.view.ScanFeedbackView.1
            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setNegativeToolbarStyle() {
            }

            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setPositiveToolbarStyle() {
            }

            @Override // com.amazon.rabbit.android.presentation.view.ScanFeedbackView.ToolbarStyling
            public void setRegularToolbarStyle() {
            }
        };
        inflateView();
    }

    private void displayNegativeAnimation(String str) {
        this.mScanFeedbackTextView.setText("");
        this.mScanFeedbackTextView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.error, 0, 0, 0);
        this.mToolbarStyling.setNegativeToolbarStyle();
        this.mScanFeedbackTextView.setVisibility(0);
        this.mDirectiveOverlayText.setText(str);
        this.mDirectiveOverlayLayout.setVisibility(0);
        this.mFeedbackFrame.setBackgroundColor(ValidationFeedbackAnimationView.adjustAlpha(getContext().getColor(R.color.meridianRed500), 100));
    }

    private void displayPositiveAnimation(String str) {
        this.mScanFeedbackTextView.setText(str);
        this.mScanFeedbackTextView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.confirm, 0, 0);
        this.mToolbarStyling.setPositiveToolbarStyle();
        this.mScanFeedbackTextView.setVisibility(0);
        this.mFeedbackFrame.setBackgroundColor(ValidationFeedbackAnimationView.adjustAlpha(getContext().getColor(R.color.meridianGreen500), 128));
    }

    private void displayWarningAnimation(String str) {
        this.mScanFeedbackTextView.setText("");
        this.mScanFeedbackTextView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.error, 0, 0, 0);
        this.mScanFeedbackTextView.setVisibility(0);
        this.mDirectiveOverlayText.setText(str);
        this.mDirectiveOverlayLayout.setVisibility(0);
        this.mFeedbackFrame.setBackgroundColor(getContext().getColor(R.color.banner_neutral));
    }

    private AlphaAnimation getFadeInAnimation(final ScanFeedbackType scanFeedbackType, final AlphaAnimation alphaAnimation) {
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(200L);
        alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.amazon.rabbit.android.presentation.view.ScanFeedbackView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                AlphaAnimation alphaAnimation3 = alphaAnimation;
                if (alphaAnimation3 != null) {
                    ScanFeedbackView.this.startAnimation(alphaAnimation3);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                ScanFeedbackView.this.styleScanFeedbackView(scanFeedbackType);
            }
        });
        return alphaAnimation2;
    }

    private AlphaAnimation getFadeOutAnimation(final ScanFeedbackType scanFeedbackType) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setStartOffset(800L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.amazon.rabbit.android.presentation.view.ScanFeedbackView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ScanFeedbackView.this.styleScanFeedbackView(scanFeedbackType);
                if (ScanFeedbackView.this.mCallbacks != null) {
                    ScanFeedbackView.this.mCallbacks.onAnimationComplete();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        return alphaAnimation;
    }

    public void inflateView() {
        ScanFeedbackViewBinding scanFeedbackViewBindingInflate = ScanFeedbackViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.mScanFeedbackTextView = scanFeedbackViewBindingInflate.scanfeedbackFeedbackTextview;
        this.mFeedbackFrame = scanFeedbackViewBindingInflate.scanfeedbackFeedbackFrameLayout;
        this.mDirectiveOverlayLayout = scanFeedbackViewBindingInflate.scanfeedbackOverlayLayout;
        this.mDirectiveOverlayText = scanFeedbackViewBindingInflate.scanfeedbackOverlayText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCallbacks(Fragment fragment) {
        this.mCallbacks = (Callbacks) fragment;
    }

    public void setShouldHideScanFeedbackView(boolean z2) {
        this.mShouldHideScanFeedbackView = z2;
    }

    public void setToolbarStyling(ToolbarStyling toolbarStyling) {
        this.mToolbarStyling = toolbarStyling;
    }

    public void startCompleteAnimation(ScanFeedbackType scanFeedbackType) {
        AlphaAnimation fadeOutAnimation = getFadeOutAnimation(ScanFeedbackType.RESET);
        AlphaAnimation fadeInAnimation = getFadeInAnimation(scanFeedbackType, fadeOutAnimation);
        fadeInAnimation.cancel();
        fadeOutAnimation.cancel();
        startAnimation(fadeInAnimation);
    }

    public void startFadeInAnimation(ScanFeedbackType scanFeedbackType) {
        AlphaAnimation fadeInAnimation = getFadeInAnimation(scanFeedbackType, null);
        fadeInAnimation.cancel();
        startAnimation(fadeInAnimation);
    }

    public void startFadeOutAnimation() {
        AlphaAnimation fadeOutAnimation = getFadeOutAnimation(ScanFeedbackType.DEFAULT);
        fadeOutAnimation.cancel();
        startAnimation(fadeOutAnimation);
    }

    public void styleScanFeedbackView(ScanFeedbackType scanFeedbackType) {
        switch (AnonymousClass4.$SwitchMap$com$amazon$rabbit$android$presentation$view$ScanFeedbackView$ScanFeedbackType[scanFeedbackType.ordinal()]) {
            case 1:
                displayPositiveAnimation(getResources().getString(R.string.handle_with_care_scan_feedback_msg));
                break;
            case 2:
                displayPositiveAnimation("");
                break;
            case 3:
                displayNegativeAnimation(getResources().getString(R.string.scan_feedback_wrong_barcode));
                break;
            case 4:
                displayNegativeAnimation(getResources().getString(R.string.lockers_scan_feedback_wrong_barcode));
                break;
            case 5:
                displayWarningAnimation(getResources().getString(R.string.scan_feedback_barcode_already_scanned));
                break;
            case 6:
                displayWarningAnimation(getResources().getString(R.string.lockers_scan_feedback_barcode_already_scanned));
                break;
            case 7:
                this.mScanFeedbackTextView.setText(getResources().getString(R.string.scan_barcode_scanned));
                this.mScanFeedbackTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                this.mScanFeedbackTextView.setVisibility(0);
                this.mFeedbackFrame.setBackgroundColor(getContext().getColor(R.color.banner_neutral));
                break;
            case 8:
                this.mToolbarStyling.setRegularToolbarStyle();
                this.mScanFeedbackTextView.setVisibility(8);
                this.mDirectiveOverlayLayout.setVisibility(8);
                this.mFeedbackFrame.setBackgroundColor(getContext().getColor(R.color.transparent));
                break;
            default:
                this.mScanFeedbackTextView.setVisibility(8);
                this.mDirectiveOverlayLayout.setVisibility(8);
                this.mFeedbackFrame.setBackgroundColor(getContext().getColor(R.color.transparent));
                break;
        }
    }
}
