package com.amazon.maps.engagement.views.customselect;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.amazon.maps.engagement.extensions.ContextExtensionsKt;
import com.amazon.meridian.R;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomSelectShape.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/amazon/maps/engagement/views/customselect/CustomSelectShape;", "", "<init>", "()V", "Position", "Companion", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomSelectShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CustomSelectShape.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/maps/engagement/views/customselect/CustomSelectShape$Companion;", "", "<init>", "()V", "dropDownBackgroundDrawable", "Landroid/graphics/drawable/StateListDrawable;", "context", "Landroid/content/Context;", ViewProps.POSITION, "Lcom/amazon/maps/engagement/views/customselect/CustomSelectShape$Position;", "dropDown", "", "backgroundDrawable", "isPrefixSuffix", "borderDrawable", "error", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: CustomSelectShape.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Position.values().length];
                try {
                    iArr[Position.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Position.INTERIOR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Position.ALONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Position.END.ordinal()] = 4;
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

        public final StateListDrawable backgroundDrawable(Context context, Position position, boolean isPrefixSuffix) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(position, "position");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderRadius);
            int i2 = WhenMappings.$EnumSwitchMapping$0[position.ordinal()];
            if (i2 == 1) {
                float[] fArr = {dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f, 0.0f, 0.0f, dimensionPixelSize, dimensionPixelSize};
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable2.setCornerRadii(fArr);
            } else if (i2 != 2) {
                if (i2 == 3) {
                    float[] fArr2 = {dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize};
                    gradientDrawable.setCornerRadii(fArr2);
                    gradientDrawable2.setCornerRadii(fArr2);
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    float[] fArr3 = {0.0f, 0.0f, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f};
                    gradientDrawable.setCornerRadii(fArr3);
                    gradientDrawable2.setCornerRadii(fArr3);
                }
            }
            gradientDrawable.setColor(ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputBackgroundDisabled));
            if (isPrefixSuffix) {
                gradientDrawable2.setColor(ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputEndcapBackground));
            } else {
                gradientDrawable2.setColor(ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputBackgroundDefault));
            }
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSelectOptionListBorderWidth), ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputBorderDisabled));
            gradientDrawable2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSelectOptionListBorderWidth), ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputBorderDefault));
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable2);
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
            return stateListDrawable;
        }

        public final StateListDrawable borderDrawable(Context context, boolean error) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderRadius);
            float[] fArr = {dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize};
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable2.setCornerRadii(fArr);
            gradientDrawable3.setCornerRadii(fArr);
            gradientDrawable4.setCornerRadii(fArr);
            gradientDrawable2.setColor(0);
            gradientDrawable.setColor(0);
            gradientDrawable3.setColor(0);
            gradientDrawable4.setColor(0);
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSelectOptionListBorderWidth), ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputBorderDisabled));
            if (error) {
                gradientDrawable2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianFocusRingWidth), ContextExtensionsKt.getThemeColor(context, R.attr.meridianFocusRingError));
            } else {
                gradientDrawable2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSelectOptionListBorderWidth), ContextExtensionsKt.getThemeColor(context, R.attr.meridianInputBorderDefault));
            }
            gradientDrawable4.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianFocusRingWidth), ContextExtensionsKt.getThemeColor(context, R.attr.meridianFocusRingFocus));
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, gradientDrawable4);
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable2);
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
            return stateListDrawable;
        }

        public final StateListDrawable dropDownBackgroundDrawable(Context context, Position position, boolean dropDown) {
            float[] fArr;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(position, "position");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            if (dropDown) {
                float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderRadius);
                int i2 = WhenMappings.$EnumSwitchMapping$0[position.ordinal()];
                if (i2 == 1) {
                    fArr = new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f, 0.0f, 0.0f};
                } else if (i2 == 2 || i2 == 3) {
                    fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize};
                }
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable2.setCornerRadii(fArr);
                gradientDrawable3.setCornerRadii(fArr);
            }
            gradientDrawable.setColor(ContextExtensionsKt.getThemeColor(context, R.attr.meridianOptionListItemBackgroundPressed));
            gradientDrawable2.setColor(ContextExtensionsKt.getThemeColor(context, R.attr.meridianOptionListItemBackgroundSelected));
            gradientDrawable3.setColor(ContextExtensionsKt.getThemeColor(context, R.attr.meridianOptionListItemBackgroundDefault));
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_activated}, gradientDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable3);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CustomSelectShape.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/views/customselect/CustomSelectShape$Position;", "", "<init>", "(Ljava/lang/String;I)V", "START", "INTERIOR", "END", "ALONE", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Position {
        START,
        INTERIOR,
        END,
        ALONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Position> getEntries() {
            return $ENTRIES;
        }
    }
}
