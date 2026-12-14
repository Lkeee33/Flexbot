package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.CompoundButton;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.textarea.MeridianTextArea;
import com.amazon.rabbit.android.presentation.util.RabbitRadioListUtil;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.android.shared.databinding.EditTextBoxRadioListItemBinding;
import com.amazon.visualnav.internal.ui.NavigationViewV2$$ExternalSyntheticLambda47;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: EditTextBoxRadioListItemView.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001 \b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020#H\u0016J\b\u0010*\u001a\u00020#H\u0016J\b\u0010/\u001a\u00020#H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u0014\u0010+\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/EditTextBoxRadioListItemView;", "Lcom/amazon/rabbit/android/presentation/widget/RabbitRadioListItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mainText", "Lcom/amazon/meridian/text/MeridianText;", "textCount", "textBox", "Lcom/amazon/meridian/textarea/MeridianTextArea;", "radioButton", "Lcom/amazon/meridian/radiobutton/MeridianRadioButton;", "showTextBoxOnSelection", "", "getShowTextBoxOnSelection", "()Z", "setShowTextBoxOnSelection", "(Z)V", "characterLimit", "", "getCharacterLimit", "()I", "setCharacterLimit", "(I)V", "showCharacterLimit", "getShowCharacterLimit", "setShowCharacterLimit", "combinedWatcher", "com/amazon/rabbit/android/presentation/widget/EditTextBoxRadioListItemView$combinedWatcher$1", "Lcom/amazon/rabbit/android/presentation/widget/EditTextBoxRadioListItemView$combinedWatcher$1;", "setupView", "", "rabbitRadioListItem", "Lcom/amazon/rabbit/android/presentation/widget/RabbitRadioListItem;", "setCheckChangedListener", "onCheckedChangeListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "onItemUnselected", "onItemSelected", "selectedText", "", "getSelectedText", "()Ljava/lang/String;", "updateTextCount", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditTextBoxRadioListItemView extends RabbitRadioListItemView {
    public static final int $stable = 8;
    private int characterLimit;
    private final EditTextBoxRadioListItemView$combinedWatcher$1 combinedWatcher;
    private MeridianText mainText;
    private MeridianRadioButton radioButton;
    private boolean showCharacterLimit;
    private boolean showTextBoxOnSelection;
    private MeridianTextArea textBox;
    private MeridianText textCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextBoxRadioListItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.characterLimit = -1;
        this.combinedWatcher = new EditTextBoxRadioListItemView$combinedWatcher$1(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextBoxRadioListItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.characterLimit = -1;
        this.combinedWatcher = new EditTextBoxRadioListItemView$combinedWatcher$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupView$lambda$1(EditTextBoxRadioListItemView editTextBoxRadioListItemView, View view) {
        MeridianTextArea meridianTextArea = editTextBoxRadioListItemView.textBox;
        if (meridianTextArea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textBox");
            meridianTextArea = null;
        }
        meridianTextArea.getEditText().setCursorVisible(false);
        editTextBoxRadioListItemView.onItemSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTextCount() {
        MeridianTextArea meridianTextArea = this.textBox;
        MeridianText meridianText = null;
        if (meridianTextArea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textBox");
            meridianTextArea = null;
        }
        int length = meridianTextArea.getEditText().getEditableText().toString().length();
        MeridianText meridianText2 = this.textCount;
        if (meridianText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textCount");
            meridianText2 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("(%d/%d)", Arrays.copyOf(new Object[]{Integer.valueOf(length), Integer.valueOf(this.characterLimit)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        meridianText2.setText(str);
        if (length > this.characterLimit) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(R.attr.meridianThemeForegroundPrimaryError, typedValue, true);
            MeridianText meridianText3 = this.textCount;
            if (meridianText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textCount");
            } else {
                meridianText = meridianText3;
            }
            meridianText.setTextColor(typedValue.data);
            return;
        }
        TypedValue typedValue2 = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.meridianThemeForegroundPrimaryDefault, typedValue2, true);
        MeridianText meridianText4 = this.textCount;
        if (meridianText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textCount");
        } else {
            meridianText = meridianText4;
        }
        meridianText.setTextColor(typedValue2.data);
    }

    public final int getCharacterLimit() {
        return this.characterLimit;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItemView
    public String getSelectedText() {
        MeridianText meridianText = this.mainText;
        if (meridianText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainText");
            meridianText = null;
        }
        return meridianText.getText().toString();
    }

    public final boolean getShowCharacterLimit() {
        return this.showCharacterLimit;
    }

    public final boolean getShowTextBoxOnSelection() {
        return this.showTextBoxOnSelection;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItemView
    public void onItemSelected() {
        MeridianRadioButton meridianRadioButton = this.radioButton;
        MeridianText meridianText = null;
        if (meridianRadioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButton");
            meridianRadioButton = null;
        }
        meridianRadioButton.setChecked(true);
        if (this.showTextBoxOnSelection) {
            MeridianTextArea meridianTextArea = this.textBox;
            if (meridianTextArea == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea = null;
            }
            meridianTextArea.setVisibility(0);
            MeridianTextArea meridianTextArea2 = this.textBox;
            if (meridianTextArea2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea2 = null;
            }
            meridianTextArea2.getEditText().setCursorVisible(true);
        }
        if (this.showCharacterLimit) {
            MeridianText meridianText2 = this.textCount;
            if (meridianText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textCount");
            } else {
                meridianText = meridianText2;
            }
            meridianText.setVisibility(0);
            updateTextCount();
        }
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItemView
    public void onItemUnselected() {
        MeridianRadioButton meridianRadioButton = this.radioButton;
        MeridianText meridianText = null;
        if (meridianRadioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButton");
            meridianRadioButton = null;
        }
        meridianRadioButton.setChecked(false);
        setClickable(true);
        if (this.showTextBoxOnSelection) {
            MeridianTextArea meridianTextArea = this.textBox;
            if (meridianTextArea == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea = null;
            }
            meridianTextArea.setVisibility(8);
            MeridianTextArea meridianTextArea2 = this.textBox;
            if (meridianTextArea2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea2 = null;
            }
            meridianTextArea2.getEditText().setCursorVisible(true);
        }
        MeridianText meridianText2 = this.textCount;
        if (meridianText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textCount");
        } else {
            meridianText = meridianText2;
        }
        meridianText.setVisibility(8);
    }

    public final void setCharacterLimit(int i2) {
        this.characterLimit = i2;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItemView
    public void setCheckChangedListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        Intrinsics.checkNotNullParameter(onCheckedChangeListener, "onCheckedChangeListener");
        MeridianRadioButton meridianRadioButton = this.radioButton;
        if (meridianRadioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButton");
            meridianRadioButton = null;
        }
        meridianRadioButton.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public final void setShowCharacterLimit(boolean z2) {
        this.showCharacterLimit = z2;
    }

    public final void setShowTextBoxOnSelection(boolean z2) {
        this.showTextBoxOnSelection = z2;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItemView
    public void setupView(RabbitRadioListItem rabbitRadioListItem) {
        Intrinsics.checkNotNullParameter(rabbitRadioListItem, "rabbitRadioListItem");
        if (rabbitRadioListItem instanceof EditTextBoxRadioListItem) {
            EditTextBoxRadioListItemBinding editTextBoxRadioListItemBindingBind = EditTextBoxRadioListItemBinding.bind(this);
            MeridianText rabbitRadioButtonText = editTextBoxRadioListItemBindingBind.rabbitRadioButtonText;
            Intrinsics.checkNotNullExpressionValue(rabbitRadioButtonText, "rabbitRadioButtonText");
            this.mainText = rabbitRadioButtonText;
            MeridianText rabbitRadioButtonTextCount = editTextBoxRadioListItemBindingBind.rabbitRadioButtonTextCount;
            Intrinsics.checkNotNullExpressionValue(rabbitRadioButtonTextCount, "rabbitRadioButtonTextCount");
            this.textCount = rabbitRadioButtonTextCount;
            MeridianTextArea rabbitRadioButtonTextbox = editTextBoxRadioListItemBindingBind.rabbitRadioButtonTextbox;
            Intrinsics.checkNotNullExpressionValue(rabbitRadioButtonTextbox, "rabbitRadioButtonTextbox");
            this.textBox = rabbitRadioButtonTextbox;
            MeridianRadioButton rabbitRadioButton = editTextBoxRadioListItemBindingBind.rabbitRadioButton;
            Intrinsics.checkNotNullExpressionValue(rabbitRadioButton, "rabbitRadioButton");
            this.radioButton = rabbitRadioButton;
            EditTextBoxRadioListItem editTextBoxRadioListItem = (EditTextBoxRadioListItem) rabbitRadioListItem;
            String textHint = editTextBoxRadioListItem.getTextHint();
            this.showTextBoxOnSelection = editTextBoxRadioListItem.getShowTextBoxOnSelection();
            MeridianText meridianText = this.mainText;
            MeridianText meridianText2 = null;
            if (meridianText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                meridianText = null;
            }
            meridianText.setText(editTextBoxRadioListItem.getTitle());
            this.characterLimit = editTextBoxRadioListItem.getCharacterLimit();
            this.showCharacterLimit = editTextBoxRadioListItem.getShowCharacterLimit() && this.characterLimit >= 0;
            boolean z2 = editTextBoxRadioListItem.getCapAtMaxCharacter() && this.characterLimit >= 0;
            if (this.showTextBoxOnSelection) {
                MeridianTextArea meridianTextArea = this.textBox;
                if (meridianTextArea == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textBox");
                    meridianTextArea = null;
                }
                meridianTextArea.setVisibility(8);
            } else {
                MeridianTextArea meridianTextArea2 = this.textBox;
                if (meridianTextArea2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textBox");
                    meridianTextArea2 = null;
                }
                meridianTextArea2.setVisibility(0);
            }
            MeridianTextArea meridianTextArea3 = this.textBox;
            if (meridianTextArea3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea3 = null;
            }
            meridianTextArea3.getEditText().setHint(textHint);
            this.combinedWatcher.setRadioListItemWatcher(editTextBoxRadioListItem.getTextWatcher());
            MeridianTextArea meridianTextArea4 = this.textBox;
            if (meridianTextArea4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea4 = null;
            }
            meridianTextArea4.addTextChangedListener(this.combinedWatcher);
            if (this.showCharacterLimit) {
                this.combinedWatcher.setCountCharacters(true);
            }
            if (z2) {
                MeridianTextArea meridianTextArea5 = this.textBox;
                if (meridianTextArea5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textBox");
                    meridianTextArea5 = null;
                }
                meridianTextArea5.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.characterLimit)});
            }
            MeridianTextArea meridianTextArea6 = this.textBox;
            if (meridianTextArea6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea6 = null;
            }
            meridianTextArea6.getEditText().setLines(editTextBoxRadioListItem.getInitialLines());
            setOnClickListener(RabbitRadioListUtil.getMOnChildViewClickListener());
            setClickable(true);
            MeridianTextArea meridianTextArea7 = this.textBox;
            if (meridianTextArea7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBox");
                meridianTextArea7 = null;
            }
            meridianTextArea7.setOnClickListener(new NavigationViewV2$$ExternalSyntheticLambda47(this, 7));
            if (this.showCharacterLimit) {
                MeridianText meridianText3 = this.textCount;
                if (meridianText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textCount");
                } else {
                    meridianText2 = meridianText3;
                }
                meridianText2.setVisibility(0);
                return;
            }
            MeridianText meridianText4 = this.textCount;
            if (meridianText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textCount");
            } else {
                meridianText2 = meridianText4;
            }
            meridianText2.setVisibility(8);
        }
    }
}
