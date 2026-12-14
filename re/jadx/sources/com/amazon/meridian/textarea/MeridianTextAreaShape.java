package com.amazon.meridian.textarea;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianTextAreaShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/amazon/meridian/textarea/MeridianTextAreaShape;", "", "<init>", "()V", "Type", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianTextAreaShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianTextAreaShape.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/meridian/textarea/MeridianTextAreaShape$Companion;", "", "<init>", "()V", "backgroundDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "type", "Lcom/amazon/meridian/textarea/MeridianTextAreaShape$Type;", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MeridianTextAreaShape.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.DISABLED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.ENABLED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Type.ERROR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Type.FOCUSED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Drawable backgroundDrawable(Context context, Type type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            GradientDrawable gradientDrawable = new GradientDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderRadius);
            gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize});
            int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i2 == 1) {
                gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianInputBorderDisabled));
                gradientDrawable.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianInputBackgroundDisabled));
                return gradientDrawable;
            }
            if (i2 == 2) {
                gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianInputBorderDefault));
                gradientDrawable.setColor(0);
                return gradientDrawable;
            }
            if (i2 == 3) {
                gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianFocusRingWidth), MeridianThemeKt.themeColor(context, R.attr.meridianFocusRingError));
                gradientDrawable.setColor(0);
                return gradientDrawable;
            }
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianFocusRingWidth), MeridianThemeKt.themeColor(context, R.attr.meridianFocusRingFocus));
            gradientDrawable.setColor(0);
            return gradientDrawable;
        }
    }

    /* JADX INFO: compiled from: MeridianTextAreaShape.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/meridian/textarea/MeridianTextAreaShape$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "ENABLED", "ERROR", "FOCUSED", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        DISABLED,
        ENABLED,
        ERROR,
        FOCUSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }
}
