package com.horcrux.svg;

import com.amazon.rabbit.android.error.ErrorCode;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: loaded from: classes15.dex */
public class FontData {
    static final double DEFAULT_FONT_SIZE = 12.0d;
    private static final double DEFAULT_KERNING = 0.0d;
    private static final double DEFAULT_LETTER_SPACING = 0.0d;
    private static final double DEFAULT_WORD_SPACING = 0.0d;
    static final FontData Defaults = new FontData();
    private static final String FONT_DATA = "fontData";
    private static final String FONT_FEATURE_SETTINGS = "fontFeatureSettings";
    private static final String FONT_VARIANT_LIGATURES = "fontVariantLigatures";
    private static final String FONT_VARIATION_SETTINGS = "fontVariationSettings";
    private static final String KERNING = "kerning";
    private static final String LETTER_SPACING = "letterSpacing";
    private static final String TEXT_ANCHOR = "textAnchor";
    private static final String TEXT_DECORATION = "textDecoration";
    private static final String WORD_SPACING = "wordSpacing";
    public int absoluteFontWeight;
    public final ReadableMap fontData;
    public final String fontFamily;
    public final String fontFeatureSettings;
    public final double fontSize;
    public final TextProperties$FontStyle fontStyle;
    public final TextProperties$FontVariantLigatures fontVariantLigatures;
    public final String fontVariationSettings;
    public TextProperties$FontWeight fontWeight;
    public final double kerning;
    public final double letterSpacing;
    public final boolean manualKerning;
    public final TextProperties$TextAnchor textAnchor;
    public final TextProperties$TextDecoration textDecoration;
    public final double wordSpacing;

    public static class AbsoluteFontWeight {
        private static final TextProperties$FontWeight[] WEIGHTS;
        private static final int[] absoluteFontWeights;
        static final int normal = 400;

        static {
            TextProperties$FontWeight textProperties$FontWeight = TextProperties$FontWeight.w100;
            TextProperties$FontWeight textProperties$FontWeight2 = TextProperties$FontWeight.w200;
            TextProperties$FontWeight textProperties$FontWeight3 = TextProperties$FontWeight.w300;
            TextProperties$FontWeight textProperties$FontWeight4 = TextProperties$FontWeight.Normal;
            TextProperties$FontWeight textProperties$FontWeight5 = TextProperties$FontWeight.w500;
            TextProperties$FontWeight textProperties$FontWeight6 = TextProperties$FontWeight.w600;
            TextProperties$FontWeight textProperties$FontWeight7 = TextProperties$FontWeight.Bold;
            TextProperties$FontWeight textProperties$FontWeight8 = TextProperties$FontWeight.w800;
            TextProperties$FontWeight textProperties$FontWeight9 = TextProperties$FontWeight.w900;
            WEIGHTS = new TextProperties$FontWeight[]{textProperties$FontWeight, textProperties$FontWeight, textProperties$FontWeight2, textProperties$FontWeight3, textProperties$FontWeight4, textProperties$FontWeight5, textProperties$FontWeight6, textProperties$FontWeight7, textProperties$FontWeight8, textProperties$FontWeight9, textProperties$FontWeight9};
            absoluteFontWeights = new int[]{400, 700, 100, 200, 300, 400, 500, 600, 700, ErrorCode.AUTHENTICATION_FAILURE, 900};
        }

        private static int bolder(int i2) {
            if (i2 < 350) {
                return 400;
            }
            if (i2 < 550) {
                return 700;
            }
            if (i2 < 900) {
                return 900;
            }
            return i2;
        }

        public static int from(TextProperties$FontWeight textProperties$FontWeight, FontData fontData) {
            if (textProperties$FontWeight == TextProperties$FontWeight.Bolder) {
                return bolder(fontData.absoluteFontWeight);
            }
            return textProperties$FontWeight == TextProperties$FontWeight.Lighter ? lighter(fontData.absoluteFontWeight) : absoluteFontWeights[textProperties$FontWeight.ordinal()];
        }

        private static int lighter(int i2) {
            if (i2 < 100) {
                return i2;
            }
            if (i2 < 550) {
                return 100;
            }
            return i2 < 750 ? 400 : 700;
        }

        public static TextProperties$FontWeight nearestFontWeight(int i2) {
            return WEIGHTS[Math.round(i2 / 100.0f)];
        }
    }

    private FontData() {
        this.fontData = null;
        this.fontFamily = "";
        this.fontStyle = TextProperties$FontStyle.normal;
        this.fontWeight = TextProperties$FontWeight.Normal;
        this.absoluteFontWeight = 400;
        this.fontFeatureSettings = "";
        this.fontVariationSettings = "";
        this.fontVariantLigatures = TextProperties$FontVariantLigatures.normal;
        this.textAnchor = TextProperties$TextAnchor.start;
        this.textDecoration = TextProperties$TextDecoration.None;
        this.manualKerning = false;
        this.kerning = 0.0d;
        this.fontSize = DEFAULT_FONT_SIZE;
        this.wordSpacing = 0.0d;
        this.letterSpacing = 0.0d;
    }

    public FontData(ReadableMap readableMap, FontData fontData, double d2) {
        ReadableMap readableMap2;
        double d3;
        double absolute;
        double d4 = fontData.fontSize;
        if (readableMap.hasKey(ViewProps.FONT_SIZE)) {
            readableMap2 = readableMap;
            this.fontSize = toAbsolute(readableMap, ViewProps.FONT_SIZE, 1.0d, d4, d4);
        } else {
            readableMap2 = readableMap;
            this.fontSize = d4;
        }
        if (!readableMap2.hasKey(ViewProps.FONT_WEIGHT)) {
            this.absoluteFontWeight = fontData.absoluteFontWeight;
            this.fontWeight = fontData.fontWeight;
        } else if (readableMap2.getType(ViewProps.FONT_WEIGHT) == ReadableType.Number) {
            handleNumericWeight(fontData, readableMap2.getDouble(ViewProps.FONT_WEIGHT));
        } else {
            String string = readableMap2.getString(ViewProps.FONT_WEIGHT);
            if (TextProperties$FontWeight.hasEnum(string)) {
                int iFrom = AbsoluteFontWeight.from(TextProperties$FontWeight.get(string), fontData);
                this.absoluteFontWeight = iFrom;
                this.fontWeight = AbsoluteFontWeight.nearestFontWeight(iFrom);
            } else if (string != null) {
                handleNumericWeight(fontData, Double.parseDouble(string));
            } else {
                this.absoluteFontWeight = fontData.absoluteFontWeight;
                this.fontWeight = fontData.fontWeight;
            }
        }
        this.fontData = readableMap2.hasKey(FONT_DATA) ? readableMap2.getMap(FONT_DATA) : fontData.fontData;
        this.fontFamily = readableMap2.hasKey(ViewProps.FONT_FAMILY) ? readableMap2.getString(ViewProps.FONT_FAMILY) : fontData.fontFamily;
        this.fontStyle = readableMap2.hasKey(ViewProps.FONT_STYLE) ? TextProperties$FontStyle.valueOf(readableMap2.getString(ViewProps.FONT_STYLE)) : fontData.fontStyle;
        this.fontFeatureSettings = readableMap2.hasKey(FONT_FEATURE_SETTINGS) ? readableMap2.getString(FONT_FEATURE_SETTINGS) : fontData.fontFeatureSettings;
        this.fontVariationSettings = readableMap2.hasKey(FONT_VARIATION_SETTINGS) ? readableMap2.getString(FONT_VARIATION_SETTINGS) : fontData.fontVariationSettings;
        this.fontVariantLigatures = readableMap2.hasKey(FONT_VARIANT_LIGATURES) ? TextProperties$FontVariantLigatures.valueOf(readableMap2.getString(FONT_VARIANT_LIGATURES)) : fontData.fontVariantLigatures;
        this.textAnchor = readableMap2.hasKey(TEXT_ANCHOR) ? TextProperties$TextAnchor.valueOf(readableMap2.getString(TEXT_ANCHOR)) : fontData.textAnchor;
        this.textDecoration = readableMap2.hasKey(TEXT_DECORATION) ? TextProperties$TextDecoration.getEnum(readableMap2.getString(TEXT_DECORATION)) : fontData.textDecoration;
        boolean zHasKey = readableMap2.hasKey(KERNING);
        this.manualKerning = zHasKey || fontData.manualKerning;
        if (zHasKey) {
            d3 = d2;
            absolute = toAbsolute(readableMap2, KERNING, d3, this.fontSize, 0.0d);
        } else {
            d3 = d2;
            absolute = fontData.kerning;
        }
        this.kerning = absolute;
        this.wordSpacing = readableMap2.hasKey(WORD_SPACING) ? toAbsolute(readableMap2, WORD_SPACING, d3, this.fontSize, 0.0d) : fontData.wordSpacing;
        this.letterSpacing = readableMap2.hasKey("letterSpacing") ? toAbsolute(readableMap2, "letterSpacing", d3, this.fontSize, 0.0d) : fontData.letterSpacing;
    }

    public static double toAbsolute(ReadableMap readableMap, String str, double d2, double d3, double d4) {
        return readableMap.getType(str) == ReadableType.Number ? readableMap.getDouble(str) * d2 : PropHelper.fromRelative(readableMap.getString(str), d4, d2, d3);
    }

    public final void handleNumericWeight(FontData fontData, double d2) {
        long jRound = Math.round(d2);
        if (jRound < 1 || jRound > 1000) {
            this.absoluteFontWeight = fontData.absoluteFontWeight;
            this.fontWeight = fontData.fontWeight;
        } else {
            int i2 = (int) jRound;
            this.absoluteFontWeight = i2;
            this.fontWeight = AbsoluteFontWeight.nearestFontWeight(i2);
        }
    }
}
