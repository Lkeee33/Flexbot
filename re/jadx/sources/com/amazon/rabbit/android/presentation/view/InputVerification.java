package com.amazon.rabbit.android.presentation.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.presentation.delivery.OVDIDPinActivity;
import com.amazon.rabbit.android.shared.R;
import com.facebook.react.uimanager.ViewProps;
import com.jayway.jsonpath.internal.function.text.Length;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputVerification.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001bB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0015J\u000e\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020\u0015J\u000e\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\u0015J\u000e\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u001cJ\u000e\u00102\u001a\u00020*2\u0006\u00103\u001a\u00020\u001cJ\u000e\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020\u001cJ\u000e\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u001cJ\u000e\u00108\u001a\u00020*2\u0006\u0010\b\u001a\u00020\tJ\u0006\u00109\u001a\u00020*J\u0006\u0010:\u001a\u00020\u0013J\b\u0010;\u001a\u00020*H\u0002J\b\u0010<\u001a\u00020*H\u0002J\u001a\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00152\b\b\u0002\u0010@\u001a\u00020\u001cH\u0002J\u0010\u0010A\u001a\u00020*2\u0006\u0010B\u001a\u00020\u000fH\u0002J\u0010\u0010C\u001a\u00020*2\u0006\u0010B\u001a\u00020\u000fH\u0002J\u0010\u0010D\u001a\u00020*2\u0006\u0010B\u001a\u00020\u000fH\u0002J\u0010\u0010E\u001a\u00020*2\u0006\u0010B\u001a\u00020\u000fH\u0002J\b\u0010F\u001a\u00020*H\u0002J\u0010\u0010G\u001a\u00020*2\u0006\u0010H\u001a\u00020\u0013H\u0002J\b\u0010I\u001a\u00020*H\u0002J\b\u0010J\u001a\u00020*H\u0002J\b\u0010K\u001a\u00020*H\u0002J\b\u0010L\u001a\u00020*H\u0002J\b\u0010M\u001a\u00020*H\u0002J\u0018\u0010N\u001a\u00020*2\u0006\u0010O\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u0015H\u0014J\u0010\u0010Q\u001a\u00020*2\u0006\u0010R\u001a\u00020\u0015H\u0002J\u0018\u0010S\u001a\u00020*2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u0015H\u0014J\b\u0010W\u001a\u00020*H\u0014J\u0010\u0010X\u001a\u00020(2\u0006\u0010Y\u001a\u00020ZH\u0016J\b\u0010[\u001a\u00020(H\u0017J\b\u0010\\\u001a\u00020*H\u0016J\u0018\u0010]\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0015H\u0003J\u0018\u0010^\u001a\u00020_2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0015H\u0003J\u0016\u0010`\u001a\u00020\u0015*\u00020\u00032\b\b\u0001\u0010a\u001a\u00020\u0015H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/InputVerification;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "inputVerificationListener", "Lcom/amazon/rabbit/android/presentation/view/InputVerification$InputVerificationListener;", "linearLayout", "Landroid/widget/LinearLayout;", "relativeLayouts", "", "textViews", "Landroid/widget/TextView;", "editText", "Landroid/widget/EditText;", "verificationCodes", "", "defaultVerificationCodeLength", "", "verificationCodeLength", "defaultVerificationCodeType", "verificationCodeType", "defaultVerificationCodeTextColor", "verificationCodeTextColor", "defaultVerificationCodeTextSize", "", "verificationCodeTextSize", "defaultStrokeWidth", "strokeWidth", "defaultStrokeHeight", "strokeHeight", "defaultStrokeMargin", "strokeMargin", "strokeDefaultBackground", "Landroid/graphics/drawable/Drawable;", "stokeFocusBackground", "downTouch", "", "setVerificationCodeLength", "", Length.TOKEN_NAME, "setInputType", "type", "setVerificationCodeTextColor", "color", "setVerificationCodeTextSize", MetricsConfigurationConstants.SIZE_KEY, "setStrokeWidth", "width", "setStrokeHeight", "height", "setStrokeMargin", ViewProps.MARGIN, "setInputVerificationListener", "clearVerificationCode", "getVerificationCode", "initLinearLayout", "updateLinearLayoutChildViews", "getStrokeLayoutParams", "Landroid/widget/LinearLayout$LayoutParams;", "index", "strokeMaxMargin", "initTextView", "textView", "updateTextColor", "updateTextSize", "updateInputType", "initEditText", "setVerificationCode", OVDIDPinActivity.VERIFICATION_CODE, "showVerificationCode", "setStrokeDefaultBackground", "setStokeFocusedBackground", "setCallBack", "hideKeyboard", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "updateStrokePadding", "viewWidth", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "onDetachedFromWindow", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "performClick", "clearFocus", "inputBorderDrawable", "borderDrawable", "Landroid/graphics/drawable/GradientDrawable;", "themeColor", "attrRes", "InputVerificationListener", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InputVerification extends RelativeLayout {
    public static final int $stable = 8;
    private final float defaultStrokeHeight;
    private final float defaultStrokeMargin;
    private final float defaultStrokeWidth;
    private final int defaultVerificationCodeLength;
    private final int defaultVerificationCodeTextColor;
    private final float defaultVerificationCodeTextSize;
    private final int defaultVerificationCodeType;
    private boolean downTouch;
    private final EditText editText;
    private InputVerificationListener inputVerificationListener;
    private final LinearLayout linearLayout;
    private List<RelativeLayout> relativeLayouts;
    private Drawable stokeFocusBackground;
    private Drawable strokeDefaultBackground;
    private float strokeHeight;
    private float strokeMargin;
    private float strokeWidth;
    private List<TextView> textViews;
    private int verificationCodeLength;
    private int verificationCodeTextColor;
    private float verificationCodeTextSize;
    private int verificationCodeType;
    private List<String> verificationCodes;

    /* JADX INFO: compiled from: InputVerification.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/InputVerification$InputVerificationListener;", "", "onInputCompleted", "", OVDIDPinActivity.VERIFICATION_CODE, "", "onInputChanged", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface InputVerificationListener {
        void onInputChanged();

        void onInputCompleted(String verificationCode);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputVerification(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        this.linearLayout = linearLayout;
        this.relativeLayouts = new ArrayList();
        this.textViews = new ArrayList();
        EditText editText = new EditText(context);
        this.editText = editText;
        this.verificationCodes = new ArrayList();
        this.defaultVerificationCodeLength = 6;
        this.verificationCodeLength = 6;
        this.defaultVerificationCodeType = 1;
        this.verificationCodeType = 1;
        this.defaultVerificationCodeTextColor = -16777216;
        this.verificationCodeTextColor = -16777216;
        this.defaultVerificationCodeTextSize = 16.0f;
        this.verificationCodeTextSize = 16.0f;
        this.defaultStrokeWidth = 30.0f;
        this.strokeWidth = 30.0f;
        this.defaultStrokeHeight = 48.0f;
        this.strokeHeight = 48.0f;
        this.defaultStrokeMargin = 8.0f;
        this.strokeMargin = 8.0f;
        this.strokeDefaultBackground = inputBorderDrawable(context, 0);
        this.stokeFocusBackground = inputBorderDrawable(context, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.InputVerification);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.InputVerification_verificationCodeLength, 6);
        this.verificationCodeLength = integer;
        if (integer < 1) {
            this.verificationCodeLength = 6;
        }
        this.verificationCodeType = typedArrayObtainStyledAttributes.getInt(R.styleable.InputVerification_android_inputType, 1);
        this.verificationCodeTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.InputVerification_verificationCodeTextColor, -16777216);
        this.verificationCodeTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.InputVerification_verificationCodeTextSize, 16.0f);
        this.strokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.InputVerification_strokeWidth, 30.0f);
        this.strokeHeight = typedArrayObtainStyledAttributes.getDimension(R.styleable.InputVerification_strokeHeight, 48.0f);
        this.strokeMargin = typedArrayObtainStyledAttributes.getDimension(R.styleable.InputVerification_strokeMargin, 8.0f);
        typedArrayObtainStyledAttributes.recycle();
        initLinearLayout();
        addView(linearLayout);
        initEditText();
        addView(editText);
        setStrokeDefaultBackground();
        setFocusableInTouchMode(true);
    }

    public /* synthetic */ InputVerification(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    @SuppressLint({"PrivateResource"})
    private final GradientDrawable borderDrawable(Context context, int type) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (type == 0) {
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSelectOptionListBorderWidth), themeColor(context, R.attr.meridianInputBorderDefault));
            return gradientDrawable;
        }
        if (type != 1) {
            return gradientDrawable;
        }
        gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianFocusRingWidth), themeColor(context, R.attr.meridianFocusRingFocus));
        return gradientDrawable;
    }

    private final LinearLayout.LayoutParams getStrokeLayoutParams(int index, float strokeMaxMargin) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.strokeWidth, (int) this.strokeHeight);
        float f2 = this.strokeMargin;
        int i2 = f2 > strokeMaxMargin ? (int) (strokeMaxMargin / 2) : (int) (f2 / 2);
        layoutParams.leftMargin = index == 0 ? 0 : i2;
        if (index == this.verificationCodeLength - 1) {
            i2 = 0;
        }
        layoutParams.rightMargin = i2;
        return layoutParams;
    }

    public static /* synthetic */ LinearLayout.LayoutParams getStrokeLayoutParams$default(InputVerification inputVerification, int i2, float f2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f2 = 0.0f;
        }
        return inputVerification.getStrokeLayoutParams(i2, f2);
    }

    private final void hideKeyboard() {
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 0);
    }

    private final void initEditText() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(6, this.linearLayout.getId());
        layoutParams.addRule(8, this.linearLayout.getId());
        this.editText.setLayoutParams(layoutParams);
        this.editText.setBackgroundColor(0);
        this.editText.setTextColor(0);
        updateInputType(this.editText);
        this.editText.setCursorVisible(false);
        this.editText.setLongClickable(false);
        this.editText.setFocusable(true);
        this.editText.setFocusableInTouchMode(true);
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.amazon.rabbit.android.presentation.view.InputVerification.initEditText.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "editable");
                if (editable.length() > 0) {
                    InputVerification.this.editText.setText("");
                    InputVerification.this.setVerificationCode(editable.toString());
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s2, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s2, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s2, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s2, "s");
            }
        });
        this.editText.setOnKeyListener(new View.OnKeyListener() { // from class: com.amazon.rabbit.android.presentation.view.InputVerification$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return InputVerification.initEditText$lambda$0(this.f$0, view, i2, keyEvent);
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.amazon.rabbit.android.presentation.view.InputVerification$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                InputVerification.initEditText$lambda$1(this.f$0, view, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initEditText$lambda$0(InputVerification inputVerification, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (i2 != 67 || keyEvent.getAction() != 0 || inputVerification.verificationCodes.isEmpty()) {
            return false;
        }
        List<String> list = inputVerification.verificationCodes;
        list.remove(list.size() - 1);
        inputVerification.showVerificationCode();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEditText$lambda$1(InputVerification inputVerification, View view, boolean z2) {
        if (z2) {
            inputVerification.setStokeFocusedBackground();
        } else {
            inputVerification.setStrokeDefaultBackground();
            inputVerification.hideKeyboard();
        }
    }

    private final void initLinearLayout() {
        this.linearLayout.setOrientation(0);
        this.linearLayout.setGravity(1);
        this.linearLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        updateLinearLayoutChildViews();
    }

    private final void initTextView(TextView textView) {
        textView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        textView.setTextAlignment(4);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, 0);
        updateTextColor(textView);
        updateTextSize(textView);
        updateInputType(textView);
    }

    @SuppressLint({"PrivateResource"})
    private final Drawable inputBorderDrawable(Context context, int type) {
        GradientDrawable gradientDrawableBorderDrawable = borderDrawable(context, type);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderRadius);
        gradientDrawableBorderDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize});
        gradientDrawableBorderDrawable.setColor(0);
        return gradientDrawableBorderDrawable;
    }

    private final void setCallBack() {
        if (this.verificationCodes.size() == this.verificationCodeLength) {
            InputVerificationListener inputVerificationListener = this.inputVerificationListener;
            if (inputVerificationListener != null) {
                inputVerificationListener.onInputCompleted(getVerificationCode());
                return;
            }
            return;
        }
        InputVerificationListener inputVerificationListener2 = this.inputVerificationListener;
        if (inputVerificationListener2 != null) {
            inputVerificationListener2.onInputChanged();
        }
    }

    private final void setStokeFocusedBackground() {
        if (this.verificationCodes.size() < this.verificationCodeLength) {
            this.relativeLayouts.get(this.verificationCodes.size()).setBackground(this.stokeFocusBackground);
            return;
        }
        int size = this.verificationCodes.size();
        int i2 = this.verificationCodeLength;
        if (size == i2) {
            this.relativeLayouts.get(i2 - 1).setBackground(this.stokeFocusBackground);
        }
    }

    private final void setStrokeDefaultBackground() {
        int i2 = this.verificationCodeLength;
        for (int i3 = 0; i3 < i2; i3++) {
            this.relativeLayouts.get(i3).setBackground(this.strokeDefaultBackground);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVerificationCode(String verificationCode) {
        if (TextUtils.isEmpty(verificationCode)) {
            return;
        }
        int length = verificationCode.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = verificationCode.charAt(i2);
            if (this.verificationCodes.size() < this.verificationCodeLength) {
                this.verificationCodes.add(String.valueOf(cCharAt));
            }
        }
        showVerificationCode();
    }

    private final void showVerificationCode() {
        int i2 = this.verificationCodeLength;
        for (int i3 = 0; i3 < i2; i3++) {
            TextView textView = this.textViews.get(i3);
            if (this.verificationCodes.size() > i3) {
                textView.setText(this.verificationCodes.get(i3));
            } else {
                textView.setText("");
            }
        }
        setStrokeDefaultBackground();
        setStokeFocusedBackground();
        setCallBack();
    }

    private final int themeColor(Context context, @AttrRes int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.data;
    }

    private final void updateInputType(TextView textView) {
        textView.setInputType(this.verificationCodeType);
    }

    private final void updateLinearLayoutChildViews() {
        int i2 = this.verificationCodeLength;
        for (int i3 = 0; i3 < i2; i3++) {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(getStrokeLayoutParams$default(this, i3, 0.0f, 2, null));
            this.relativeLayouts.add(i3, relativeLayout);
            TextView textView = new TextView(getContext());
            initTextView(textView);
            relativeLayout.addView(textView);
            this.textViews.add(i3, textView);
            this.linearLayout.addView(relativeLayout);
        }
    }

    private final void updateStrokePadding(int viewWidth) {
        int i2 = this.verificationCodeLength;
        float f2 = (viewWidth - (i2 * this.strokeWidth)) / (i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            this.linearLayout.getChildAt(i3).setLayoutParams(getStrokeLayoutParams(i3, f2));
        }
    }

    private final void updateTextColor(TextView textView) {
        textView.setTextColor(this.verificationCodeTextColor);
    }

    private final void updateTextSize(TextView textView) {
        textView.setTextSize(0, this.verificationCodeTextSize);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.editText.clearFocus();
    }

    public final void clearVerificationCode() {
        this.verificationCodes.clear();
        showVerificationCode();
    }

    public final String getVerificationCode() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.verificationCodes.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hideKeyboard();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        updateStrokePadding(getMeasuredWidth());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.downTouch = true;
            return true;
        }
        if (action != 1 || !this.downTouch) {
            return false;
        }
        this.downTouch = false;
        performClick();
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0 || !this.editText.isFocused()) {
            return;
        }
        hideKeyboard();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean performClick() {
        super.performClick();
        if (isEnabled() && !this.editText.isFocused()) {
            this.editText.requestFocus();
            Object systemService = getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(this.editText, 1);
        }
        return true;
    }

    public final void setInputType(int type) {
        this.verificationCodeType = type;
        Iterator<TextView> it = this.textViews.iterator();
        while (it.hasNext()) {
            updateInputType(it.next());
        }
        updateInputType(this.editText);
        requestLayout();
        invalidate();
    }

    public final void setInputVerificationListener(InputVerificationListener inputVerificationListener) {
        Intrinsics.checkNotNullParameter(inputVerificationListener, "inputVerificationListener");
        this.inputVerificationListener = inputVerificationListener;
    }

    public final void setStrokeHeight(float height) {
        if (height > 0.0f) {
            this.strokeHeight = height;
            requestLayout();
            invalidate();
        }
    }

    public final void setStrokeMargin(float margin) {
        if (margin > 0.0f) {
            this.strokeMargin = margin;
            requestLayout();
            invalidate();
        }
    }

    public final void setStrokeWidth(float width) {
        if (width > 0.0f) {
            this.strokeWidth = width;
            requestLayout();
            invalidate();
        }
    }

    public final void setVerificationCodeLength(int length) {
        if (length > 0) {
            clearVerificationCode();
            this.verificationCodeLength = length;
            this.relativeLayouts.clear();
            this.textViews.clear();
            this.linearLayout.removeAllViews();
            updateLinearLayoutChildViews();
            showVerificationCode();
            requestLayout();
            invalidate();
        }
    }

    public final void setVerificationCodeTextColor(int color) {
        this.verificationCodeTextColor = color;
        Iterator<TextView> it = this.textViews.iterator();
        while (it.hasNext()) {
            updateTextColor(it.next());
        }
        invalidate();
    }

    public final void setVerificationCodeTextSize(float size) {
        if (size > 0.0f) {
            this.verificationCodeTextSize = size;
            Iterator<TextView> it = this.textViews.iterator();
            while (it.hasNext()) {
                updateTextSize(it.next());
            }
            requestLayout();
            invalidate();
        }
    }
}
