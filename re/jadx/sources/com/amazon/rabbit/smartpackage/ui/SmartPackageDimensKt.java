package com.amazon.rabbit.smartpackage.ui;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartPackageDimens.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0016\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u0016\u0010\u0011\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0012\u0010\u0003\"\u0016\u0010\u0013\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0014\u0010\u0003\"\u0016\u0010\u0015\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0016\u0010\u0003\"\u0016\u0010\u0017\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0018\u0010\u0003\"\u0016\u0010\u0019\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001a\u0010\u0003¨\u0006\u001b"}, d2 = {"SCREEN_PADDING", "Landroidx/compose/ui/unit/Dp;", "getSCREEN_PADDING", "()F", "F", "ITEM_SPACING", "getITEM_SPACING", "STEP_SPACING", "getSTEP_SPACING", "BUTTON_SPACING", "getBUTTON_SPACING", "QR_FRAME_CORNER_RADIUS", "getQR_FRAME_CORNER_RADIUS", "QR_FRAME_THICKNESS", "getQR_FRAME_THICKNESS", "QR_CONTENT_SIDE_PADDING", "getQR_CONTENT_SIDE_PADDING", "QR_CONTENT_TOP_PADDING", "getQR_CONTENT_TOP_PADDING", "QR_PAGE_SPACING", "getQR_PAGE_SPACING", "CHEVRON_BUTTON_SIZE", "getCHEVRON_BUTTON_SIZE", "CAROUSEL_DOT_SIZE", "getCAROUSEL_DOT_SIZE", "CAROUSEL_DOT_SPACING", "getCAROUSEL_DOT_SPACING", "RabbitAndroidSmartPackage_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SmartPackageDimensKt {
    private static final float BUTTON_SPACING;
    private static final float CAROUSEL_DOT_SIZE;
    private static final float ITEM_SPACING;
    private static final float QR_CONTENT_TOP_PADDING;
    private static final float QR_FRAME_CORNER_RADIUS;
    private static final float QR_FRAME_THICKNESS;
    private static final float QR_PAGE_SPACING;
    private static final float SCREEN_PADDING;
    private static final float STEP_SPACING;
    private static final float QR_CONTENT_SIDE_PADDING = Dp.m9505constructorimpl(40);
    private static final float CHEVRON_BUTTON_SIZE = Dp.m9505constructorimpl(44);
    private static final float CAROUSEL_DOT_SPACING = Dp.m9505constructorimpl(6);

    static {
        float f2 = 16;
        SCREEN_PADDING = Dp.m9505constructorimpl(f2);
        ITEM_SPACING = Dp.m9505constructorimpl(f2);
        float f3 = 8;
        STEP_SPACING = Dp.m9505constructorimpl(f3);
        BUTTON_SPACING = Dp.m9505constructorimpl(f3);
        float f4 = 20;
        QR_FRAME_CORNER_RADIUS = Dp.m9505constructorimpl(f4);
        QR_FRAME_THICKNESS = Dp.m9505constructorimpl(f4);
        QR_CONTENT_TOP_PADDING = Dp.m9505constructorimpl(f4);
        QR_PAGE_SPACING = Dp.m9505constructorimpl(f4);
        CAROUSEL_DOT_SIZE = Dp.m9505constructorimpl(f3);
    }

    public static final float getBUTTON_SPACING() {
        return BUTTON_SPACING;
    }

    public static final float getCAROUSEL_DOT_SIZE() {
        return CAROUSEL_DOT_SIZE;
    }

    public static final float getCAROUSEL_DOT_SPACING() {
        return CAROUSEL_DOT_SPACING;
    }

    public static final float getCHEVRON_BUTTON_SIZE() {
        return CHEVRON_BUTTON_SIZE;
    }

    public static final float getITEM_SPACING() {
        return ITEM_SPACING;
    }

    public static final float getQR_CONTENT_SIDE_PADDING() {
        return QR_CONTENT_SIDE_PADDING;
    }

    public static final float getQR_CONTENT_TOP_PADDING() {
        return QR_CONTENT_TOP_PADDING;
    }

    public static final float getQR_FRAME_CORNER_RADIUS() {
        return QR_FRAME_CORNER_RADIUS;
    }

    public static final float getQR_FRAME_THICKNESS() {
        return QR_FRAME_THICKNESS;
    }

    public static final float getQR_PAGE_SPACING() {
        return QR_PAGE_SPACING;
    }

    public static final float getSCREEN_PADDING() {
        return SCREEN_PADDING;
    }

    public static final float getSTEP_SPACING() {
        return STEP_SPACING;
    }
}
