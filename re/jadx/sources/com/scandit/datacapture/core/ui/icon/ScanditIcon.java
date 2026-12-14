package com.scandit.datacapture.core.ui.icon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.VisibleForTesting;
import com.scandit.datacapture.core.R$drawable;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ScanditIcon {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Lazy f7536i = LazyKt.lazy(a.f7555a);
    public static final float iconToBackgroundRatio = 0.5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScanditIconType f7537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f7538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f7539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f7540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScanditIconShape f7542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.scandit.datacapture.core.internal.module.ui.icon.a f7543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f7544h;

    public static final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getIconToBackgroundRatio$scandit_capture_core$annotations() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScanditIconShape.values().length];
            try {
                iArr[ScanditIconShape.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanditIconShape.SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScanditIconType.values().length];
            try {
                iArr2[ScanditIconType.TO_PICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ScanditIconType.CHECKMARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ScanditIconType.X_MARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ScanditIconType.QUESTION_MARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ScanditIconType.EXCLAMATION_MARK.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ScanditIconType.WRONG_ITEM.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ScanditIconType.LOW_STOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ScanditIconType.INSPECT_ITEM.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ScanditIconType.EXPIRED_ITEM.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ScanditIconType.FRAGILE_ITEM.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ScanditIconType.STAR_FILLED.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ScanditIconType.STAR_HALF_FILLED.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ScanditIconType.STAR_OUTLINED.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ScanditIconType.ARROW_RIGHT.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ScanditIconType.ARROW_LEFT.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ScanditIconType.ARROW_UP.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ScanditIconType.ARROW_DOWN.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[ScanditIconType.CHEVRON_RIGHT.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[ScanditIconType.CHEVRON_DOWN.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[ScanditIconType.CHEVRON_UP.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[ScanditIconType.CHEVRON_LEFT.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[ScanditIconType.PRINT.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ScanditIcon(ScanditIconType scanditIconType, Integer num, Integer num2, Integer num3, float f2, ScanditIconShape scanditIconShape) {
        this.f7537a = scanditIconType;
        this.f7538b = num;
        this.f7539c = num2;
        this.f7540d = num3;
        this.f7541e = f2;
        this.f7542f = scanditIconShape;
    }

    @JvmStatic
    public static final ScanditIconBuilder builder() {
        Companion.getClass();
        return new ScanditIconBuilder();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ScanditIcon.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.core.ui.icon.ScanditIcon");
        ScanditIcon scanditIcon = (ScanditIcon) obj;
        return this.f7537a == scanditIcon.f7537a && Intrinsics.areEqual(this.f7538b, scanditIcon.f7538b) && Intrinsics.areEqual(this.f7539c, scanditIcon.f7539c) && Intrinsics.areEqual(this.f7540d, scanditIcon.f7540d) && this.f7541e == scanditIcon.f7541e && this.f7542f == scanditIcon.f7542f;
    }

    public final com.scandit.datacapture.core.internal.module.ui.icon.a getDrawable$scandit_capture_core(Context context) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        com.scandit.datacapture.core.internal.module.ui.icon.a aVar = this.f7543g;
        if (aVar != null) {
            return aVar;
        }
        Drawable drawableIgnoringBackground$scandit_capture_core = getDrawableIgnoringBackground$scandit_capture_core(context);
        ScanditIconShape scanditIconShape = this.f7542f;
        GradientDrawable gradientDrawable = null;
        if (scanditIconShape != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            int i3 = WhenMappings.$EnumSwitchMapping$0[scanditIconShape.ordinal()];
            if (i3 == 1) {
                i2 = 1;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = 0;
            }
            gradientDrawable2.setShape(i2);
            Integer num = this.f7539c;
            if (num != null) {
                gradientDrawable2.setColor(num.intValue());
            }
            Integer num2 = this.f7540d;
            if (num2 != null) {
                gradientDrawable2.setStroke((int) PixelExtensionsKt.pxFromDp$default(this.f7541e, (Context) null, 1, (Object) null), num2.intValue());
            }
            gradientDrawable = gradientDrawable2;
        }
        com.scandit.datacapture.core.internal.module.ui.icon.a aVar2 = new com.scandit.datacapture.core.internal.module.ui.icon.a(new Drawable[]{gradientDrawable, drawableIgnoringBackground$scandit_capture_core});
        Companion.getClass();
        aVar2.setBounds(0, 0, ((Number) f7536i.getValue()).intValue(), ((Number) f7536i.getValue()).intValue());
        this.f7543g = aVar2;
        return aVar2;
    }

    public final Drawable getDrawableIgnoringBackground$scandit_capture_core(Context context) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = this.f7544h;
        if (drawable != null) {
            return drawable;
        }
        ScanditIconType scanditIconType = this.f7537a;
        switch (scanditIconType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[scanditIconType.ordinal()]) {
            case -1:
                numValueOf = null;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_to_pick);
                break;
            case 2:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_checkmark);
                break;
            case 3:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_x_mark);
                break;
            case 4:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_question_mark);
                break;
            case 5:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_exclamation_mark);
                break;
            case 6:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_wrong_item);
                break;
            case 7:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_low_stock);
                break;
            case 8:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_inspect_item);
                break;
            case 9:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_expired_item);
                break;
            case 10:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_fragile_item);
                break;
            case 11:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_star_filled);
                break;
            case 12:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_star_half_filled);
                break;
            case 13:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_star_outlined);
                break;
            case 14:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_arrow_right);
                break;
            case 15:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_arrow_left);
                break;
            case 16:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_arrow_up);
                break;
            case 17:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_arrow_down);
                break;
            case 18:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_chevron_right);
                break;
            case 19:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_chevron_down);
                break;
            case 20:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_chevron_up);
                break;
            case 21:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_chevron_left);
                break;
            case 22:
                numValueOf = Integer.valueOf(R$drawable.sc_ic_print);
                break;
        }
        if (numValueOf == null) {
            return null;
        }
        Drawable drawableMutate = context.getResources().getDrawable(numValueOf.intValue(), context.getTheme()).mutate();
        Integer num = this.f7538b;
        drawableMutate.setTint(num != null ? num.intValue() : 0);
        this.f7544h = drawableMutate;
        return drawableMutate;
    }

    public final int hashCode() {
        ScanditIconType scanditIconType = this.f7537a;
        int iHashCode = (scanditIconType != null ? scanditIconType.hashCode() : 0) * 31;
        Integer num = this.f7538b;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.f7539c;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.f7540d;
        int iM = MetricSchema$$ExternalSyntheticOutline1.m(this.f7541e, (iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31, 31);
        ScanditIconShape scanditIconShape = this.f7542f;
        return iM + (scanditIconShape != null ? scanditIconShape.hashCode() : 0);
    }
}
