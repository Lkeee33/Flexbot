package com.amazon.meridian.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.amazon.meridian.MeridianExtensionsKt;
import com.amazon.meridian.R;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianText.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "meridianTextType", method = "setType", type = MeridianText.class)})
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\b\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/meridian/text/MeridianText;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mDefaultType", "Lcom/amazon/meridian/text/MeridianText$Type;", "mType", "setType", "", "type", MadsConstants.JSON_UPDATE_TYPE, "Type", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MeridianText extends AppCompatTextView {
    private final Type mDefaultType;
    private Type mType;

    /* JADX INFO: compiled from: MeridianText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/amazon/meridian/text/MeridianText$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "B100", "B200", "B300", "B400", "B500", "H100", "H200", "H300", "H400", "H500", "H600", "D50", "D100", "D200", "D300", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        B100(0),
        B200(1),
        B300(2),
        B400(3),
        B500(4),
        H100(5),
        H200(6),
        H300(7),
        H400(8),
        H500(9),
        H600(10),
        D50(11),
        D100(12),
        D200(13),
        D300(14);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MeridianText.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/meridian/text/MeridianText$Type$Companion;", "", "<init>", "()V", "fromString", "Lcom/amazon/meridian/text/MeridianText$Type;", "value", "", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Type fromString(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                switch (value.hashCode()) {
                    case 97791:
                        if (value.equals("d50")) {
                            return Type.D50;
                        }
                        break;
                    case 2968143:
                        if (value.equals("b100")) {
                            return Type.B100;
                        }
                        break;
                    case 2969104:
                        if (value.equals("b200")) {
                            return Type.B200;
                        }
                        break;
                    case 2970065:
                        if (value.equals("b300")) {
                            return Type.B300;
                        }
                        break;
                    case 2971026:
                        if (value.equals("b400")) {
                            return Type.B400;
                        }
                        break;
                    case 2971987:
                        if (value.equals("b500")) {
                            return Type.B500;
                        }
                        break;
                    case 3027725:
                        if (value.equals("d100")) {
                            return Type.D100;
                        }
                        break;
                    case 3028686:
                        if (value.equals("d200")) {
                            return Type.D200;
                        }
                        break;
                    case 3029647:
                        if (value.equals("d300")) {
                            return Type.D300;
                        }
                        break;
                    case 3146889:
                        if (value.equals("h100")) {
                            return Type.H100;
                        }
                        break;
                    case 3147850:
                        if (value.equals("h200")) {
                            return Type.H200;
                        }
                        break;
                    case 3148811:
                        if (value.equals("h300")) {
                            return Type.H300;
                        }
                        break;
                    case 3149772:
                        if (value.equals("h400")) {
                            return Type.H400;
                        }
                        break;
                    case 3150733:
                        if (value.equals("h500")) {
                            return Type.H500;
                        }
                        break;
                    case 3151694:
                        if (value.equals("h600")) {
                            return Type.H600;
                        }
                        break;
                }
                throw new IllegalArgumentException("Invalid type: ".concat(value));
            }
        }

        Type(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MeridianText.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.B100.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.B200.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.B300.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.B400.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Type.B500.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Type.H100.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Type.H200.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Type.H300.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Type.H400.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Type.H500.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Type.H600.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Type.D50.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Type.D100.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Type.D200.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Type.D300.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MeridianText(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MeridianText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianText(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Type type = Type.B100;
        this.mDefaultType = type;
        this.mType = type;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianText);
        for (Type type2 : Type.values()) {
            if (type2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianText_meridianTextType, this.mDefaultType.getValue())) {
                this.mType = type2;
                typedArrayObtainStyledAttributes.recycle();
                updateType();
                setTextDirection(MeridianExtensionsKt.setTextDirection(context));
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianText(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.meridianTextStyle : i2);
    }

    private final void updateType() {
        int i2;
        int i3;
        int i4;
        switch (WhenMappings.$EnumSwitchMapping$0[this.mType.ordinal()]) {
            case 1:
                i2 = R.dimen.meridianTextFontSizeB100;
                i3 = R.font.amazon_ember_regular;
                i4 = R.dimen.meridianTextLineHeightB100;
                break;
            case 2:
                i2 = R.dimen.meridianTextFontSizeB200;
                i3 = R.font.amazon_ember_regular;
                i4 = R.dimen.meridianTextLineHeightB200;
                break;
            case 3:
                i2 = R.dimen.meridianTextFontSizeB300;
                i3 = R.font.amazon_ember_regular;
                i4 = R.dimen.meridianTextLineHeightB300;
                break;
            case 4:
                i2 = R.dimen.meridianTextFontSizeB400;
                i3 = R.font.amazon_ember_regular;
                i4 = R.dimen.meridianTextLineHeightB400;
                break;
            case 5:
                i2 = R.dimen.meridianTextFontSizeB500;
                i3 = R.font.amazon_ember_regular;
                i4 = R.dimen.meridianTextLineHeightB500;
                break;
            case 6:
                i2 = R.dimen.meridianTextFontSizeH100;
                i3 = R.font.amazon_ember_bold;
                i4 = R.dimen.meridianTextLineHeightH100;
                break;
            case 7:
                i2 = R.dimen.meridianTextFontSizeH200;
                i3 = R.font.amazon_ember_bold;
                i4 = R.dimen.meridianTextLineHeightH200;
                break;
            case 8:
                i2 = R.dimen.meridianTextFontSizeH300;
                i3 = R.font.amazon_ember_bold;
                i4 = R.dimen.meridianTextLineHeightH300;
                break;
            case 9:
                i2 = R.dimen.meridianTextFontSizeH400;
                i3 = R.font.amazon_ember_bold;
                i4 = R.dimen.meridianTextLineHeightH400;
                break;
            case 10:
                i2 = R.dimen.meridianTextFontSizeH500;
                i3 = R.font.amazon_ember_bold;
                i4 = R.dimen.meridianTextLineHeightH500;
                break;
            case 11:
                i2 = R.dimen.meridianTextFontSizeH600;
                i3 = R.font.amazon_ember_bold;
                i4 = R.dimen.meridianTextLineHeightH600;
                break;
            case 12:
                i2 = R.dimen.meridianTextFontSizeD50;
                i3 = R.font.amazon_ember_light;
                i4 = R.dimen.meridianTextLineHeightD50;
                break;
            case 13:
                i2 = R.dimen.meridianTextFontSizeD100;
                i3 = R.font.amazon_ember_light;
                i4 = R.dimen.meridianTextLineHeightD100;
                break;
            case 14:
                i2 = R.dimen.meridianTextFontSizeD200;
                i3 = R.font.amazon_ember_light;
                i4 = R.dimen.meridianTextLineHeightD200;
                break;
            case 15:
                i2 = R.dimen.meridianTextFontSizeD300;
                i3 = R.font.amazon_ember_light;
                i4 = R.dimen.meridianTextLineHeightD300;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setTextSize(0, getResources().getDimension(i2));
        setTypeface(ResourcesCompat.getFont(getContext(), i3));
        setLineHeight(getResources().getDimensionPixelSize(i4));
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.mType = type;
        updateType();
        requestLayout();
        invalidate();
    }
}
