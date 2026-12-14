package com.amazon.meridian.tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.amazon.meridian.R;
import com.amazon.meridian.text.MeridianText;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MeridianTag.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "meridianTagText", method = "setText", type = MeridianTag.class), @BindingMethod(attribute = "meridianTagType", method = "setType", type = MeridianTag.class)})
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001aJ\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amazon/meridian/tag/MeridianTag;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mTagText", "Lcom/amazon/meridian/text/MeridianText;", "kotlin.jvm.PlatformType", "getMTagText", "()Lcom/amazon/meridian/text/MeridianText;", "mTagText$delegate", "Lkotlin/Lazy;", "mTagIndicator", "Landroid/view/View;", "getMTagIndicator", "()Landroid/view/View;", "mTagIndicator$delegate", "mDefaultType", "Lcom/amazon/meridian/tag/MeridianTag$Type;", "mType", "mDefaultText", "", "mText", "", "setType", "", "type", "setText", "text", "updateBorder", "updateIndicator", "updateText", "Type", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianTag extends LinearLayout {
    private final Void mDefaultText;
    private final Type mDefaultType;

    /* JADX INFO: renamed from: mTagIndicator$delegate, reason: from kotlin metadata */
    private final Lazy mTagIndicator;

    /* JADX INFO: renamed from: mTagText$delegate, reason: from kotlin metadata */
    private final Lazy mTagText;
    private String mText;
    private Type mType;

    /* JADX INFO: compiled from: MeridianTag.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/meridian/tag/MeridianTag$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "THEME", "NEUTRAL", "SUCCESS", "WARNING", "ERROR", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        THEME(0),
        NEUTRAL(1),
        SUCCESS(2),
        WARNING(3),
        ERROR(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private int value;

        Type(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianTag(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianTag(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianTagStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = 0;
        this.mTagText = LazyKt.lazy(new MeridianTag$$ExternalSyntheticLambda0(this, i2));
        this.mTagIndicator = LazyKt.lazy(new MeridianTag$$ExternalSyntheticLambda1(this, i2));
        Type type = Type.THEME;
        this.mDefaultType = type;
        this.mType = type;
        this.mText = (String) this.mDefaultText;
        LayoutInflater.from(context).inflate(R.layout.meridian_tag, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianTag);
        for (Type type2 : Type.values()) {
            if (type2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianTag_meridianTagType, this.mDefaultType.getValue())) {
                this.mType = type2;
                this.mText = typedArrayObtainStyledAttributes.getString(R.styleable.MeridianTag_meridianTagText);
                typedArrayObtainStyledAttributes.recycle();
                updateText();
                updateBorder();
                updateIndicator();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianTag(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final View getMTagIndicator() {
        return (View) this.mTagIndicator.getValue();
    }

    private final MeridianText getMTagText() {
        return (MeridianText) this.mTagText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View mTagIndicator_delegate$lambda$0(MeridianTag meridianTag) {
        return meridianTag.findViewById(R.id.meridian_tag_indicator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText mTagText_delegate$lambda$0(MeridianTag meridianTag) {
        return (MeridianText) meridianTag.findViewById(R.id.meridian_tag_text);
    }

    private final void updateBorder() {
        MeridianTagShape.Companion companion = MeridianTagShape.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setBackground(companion.backgroundDrawable(context, this.mType));
    }

    private final void updateIndicator() {
        View mTagIndicator = getMTagIndicator();
        MeridianTagShape.Companion companion = MeridianTagShape.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mTagIndicator.setBackground(companion.indicatorDrawable(context, this.mType));
    }

    private final void updateText() {
        String str = this.mText;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getMTagText().setVisibility(8);
        } else {
            getMTagText().setVisibility(0);
            getMTagText().setText(this.mText);
        }
    }

    public final void setText(String text) {
        this.mText = text;
        updateText();
        updateBorder();
        requestLayout();
        invalidate();
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.mType = type;
        updateBorder();
        updateIndicator();
        requestLayout();
        invalidate();
    }
}
