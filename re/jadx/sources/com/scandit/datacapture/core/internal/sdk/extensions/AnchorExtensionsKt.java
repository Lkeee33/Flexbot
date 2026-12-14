package com.scandit.datacapture.core.internal.sdk.extensions;

import com.google.android.material.navigation.NavigationBarView;
import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.common.geometry.MeasureUnit;
import com.scandit.datacapture.core.common.geometry.PointWithUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AnchorExtensionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FloatWithUnit f7024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FloatWithUnit f7025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FloatWithUnit f7026c;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Anchor.values().length];
            try {
                iArr[Anchor.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Anchor.TOP_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Anchor.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Anchor.CENTER_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Anchor.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Anchor.CENTER_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Anchor.BOTTOM_LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Anchor.BOTTOM_CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Anchor.BOTTOM_RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        MeasureUnit measureUnit = MeasureUnit.DIP;
        f7024a = new FloatWithUnit(16.0f, measureUnit);
        f7025b = new FloatWithUnit(24.0f, measureUnit);
        f7026c = new FloatWithUnit(54.0f, measureUnit);
    }

    public static final PointWithUnit getDefaultOffset(Anchor anchor) {
        FloatWithUnit floatWithUnit;
        Intrinsics.checkNotNullParameter(anchor, "<this>");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i2 = iArr[anchor.ordinal()];
        FloatWithUnit floatWithUnit2 = (i2 == 2 || i2 == 5 || i2 == 8) ? new FloatWithUnit(0.0f, MeasureUnit.PIXEL) : f7024a;
        int i3 = iArr[anchor.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            floatWithUnit = f7025b;
        } else {
            floatWithUnit = (i3 == 7 || i3 == 8 || i3 == 9) ? f7026c : new FloatWithUnit(0.0f, MeasureUnit.PIXEL);
        }
        return new PointWithUnit(floatWithUnit2, floatWithUnit);
    }

    public static final Anchor rotate90DegreesCounterClockwise(Anchor anchor) {
        Intrinsics.checkNotNullParameter(anchor, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[anchor.ordinal()]) {
            case 1:
                return Anchor.BOTTOM_LEFT;
            case 2:
                return Anchor.CENTER_LEFT;
            case 3:
                return Anchor.TOP_LEFT;
            case 4:
                return Anchor.BOTTOM_CENTER;
            case 5:
                return Anchor.CENTER;
            case 6:
                return Anchor.TOP_CENTER;
            case 7:
                return Anchor.BOTTOM_RIGHT;
            case 8:
                return Anchor.CENTER_RIGHT;
            case 9:
                return Anchor.TOP_RIGHT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final int toGravity(Anchor anchor) {
        Intrinsics.checkNotNullParameter(anchor, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[anchor.ordinal()]) {
            case 1:
                return 8388659;
            case 2:
                return 49;
            case 3:
                return 8388661;
            case 4:
                return NavigationBarView.ITEM_GRAVITY_START_CENTER;
            case 5:
                return 17;
            case 6:
                return 8388629;
            case 7:
                return 8388691;
            case 8:
                return 81;
            case 9:
                return 8388693;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
