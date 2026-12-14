package com.amazon.rabbit.android.scanner.scannerview;

import com.scandit.datacapture.barcode.data.Symbology;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: ScanConstants.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\n\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u001dX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"ENABLED_SYMBOLOGIES", "", "Lcom/scandit/datacapture/barcode/data/Symbology;", "getENABLED_SYMBOLOGIES", "()Ljava/util/Set;", "TEXT_SIZE_SP", "", "ICON_SIZE_SP", "FLASHLIGHT_DEBOUNCE_MS", "", "FAR_AWAY_TEXT_SIZE_MULTIPLIER", "COLOR_GREEN_HEX", "", "COLOR_YELLOW_HEX", "COLOR_RED_HEX", "COLOR_WHITE_HEX", "COLOR_BANNER_GREEN_HEX", "COLOR_GREEN_FILL_HEX", "COLOR_YELLOW_FILL_HEX", "COLOR_RED_FILL_HEX", "COLOR_WHITE_FILL_HEX", "TBA_PREFIX", "NOT_IN_ROUTE_BARCODE_MIN_LENGTH", "", "NOT_IN_ROUTE_BARCODE_MAX_LENGTH", "STATUS_TAKE_NOW", "STATUS_DONT_TAKE", "SCAN_SCREEN_SIZE_RATIO", "CAMERA_VIEW_SIZE_PERCENTAGE", "", "CAMERA_API_PROPERTY", "CAMERA_API_VERSION", "CAMERA_QUAD_HD_PROPERTY", "DISABLE_TRACKING_DUPLICATES_PROPERTY", "DISABLE_TRACKING_DUPLICATES_VALUE", "EXPOSURE_TARGET_BIAS_PROPERTY", "EXPOSURE_TARGET_BIAS_VALUE", "PREFERRED_FRAME_RATE_RANGE_PROPERTY", "HIGHLIGHT_STROKE_WIDTH", "RabbitAndroidScanner_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ScanConstantsKt {
    public static final String CAMERA_API_PROPERTY = "api";
    public static final int CAMERA_API_VERSION = 2;
    public static final String CAMERA_QUAD_HD_PROPERTY = "quadHd";
    public static final double CAMERA_VIEW_SIZE_PERCENTAGE = 0.4d;
    public static final String COLOR_BANNER_GREEN_HEX = "#ADE422";
    public static final String COLOR_GREEN_FILL_HEX = "#4D00FF00";
    public static final String COLOR_GREEN_HEX = "#00FF00";
    public static final String COLOR_RED_FILL_HEX = "#4DCC0C39";
    public static final String COLOR_RED_HEX = "#CC0C39";
    public static final String COLOR_WHITE_FILL_HEX = "#4DFFFFFF";
    public static final String COLOR_WHITE_HEX = "#FFFFFF";
    public static final String COLOR_YELLOW_FILL_HEX = "#4DFCAF30";
    public static final String COLOR_YELLOW_HEX = "#FCAF30";
    public static final String DISABLE_TRACKING_DUPLICATES_PROPERTY = "disable_tracking_of_duplicates";
    public static final int DISABLE_TRACKING_DUPLICATES_VALUE = 2;
    private static final Set<Symbology> ENABLED_SYMBOLOGIES = SetsKt__SetsKt.setOf((Object[]) new Symbology[]{Symbology.DATA_MATRIX, Symbology.QR, Symbology.CODE128});
    public static final String EXPOSURE_TARGET_BIAS_PROPERTY = "exposureTargetBias";
    public static final int EXPOSURE_TARGET_BIAS_VALUE = 0;
    public static final float FAR_AWAY_TEXT_SIZE_MULTIPLIER = 0.7f;
    public static final long FLASHLIGHT_DEBOUNCE_MS = 200;
    public static final float HIGHLIGHT_STROKE_WIDTH = 2.0f;
    public static final float ICON_SIZE_SP = 30.0f;
    public static final int NOT_IN_ROUTE_BARCODE_MAX_LENGTH = 22;
    public static final int NOT_IN_ROUTE_BARCODE_MIN_LENGTH = 15;
    public static final String PREFERRED_FRAME_RATE_RANGE_PROPERTY = "preferredFrameRateRange";
    public static final int SCAN_SCREEN_SIZE_RATIO = 4;
    public static final String STATUS_DONT_TAKE = "Don't Take";
    public static final String STATUS_TAKE_NOW = "Take now";
    public static final String TBA_PREFIX = "TBA";
    public static final float TEXT_SIZE_SP = 18.0f;

    public static final Set<Symbology> getENABLED_SYMBOLOGIES() {
        return ENABLED_SYMBOLOGIES;
    }
}
