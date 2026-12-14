package androidx.media3.common.util;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline1;
import qrcode.color.Colors;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class ColorParser {
    private static final Map<String, Integer> COLOR_MAP;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    static {
        HashMap map = new HashMap();
        COLOR_MAP = map;
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.ALICE_BLUE, Colors.ANTIQUE_WHITE, "aliceblue", "antiquewhite", map);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.AQUAMARINE, (Integer) (-16711681), "aqua", "aquamarine", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.AZURE, Colors.BEIGE, "azure", "beige", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BISQUE, -16777216, "bisque", "black", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BLANCHED_ALMOND, Colors.BLUE, "blanchedalmond", "blue", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BLUE_VIOLET, Colors.BROWN, "blueviolet", "brown", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BURLY_WOOD, Colors.CADET_BLUE, "burlywood", "cadetblue", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.CHARTREUSE, Colors.CHOCOLATE, "chartreuse", "chocolate", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.CORAL, Colors.CORNFLOWER_BLUE, "coral", "cornflowerblue", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.CORNSILK, Colors.CRIMSON, "cornsilk", "crimson", map);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_BLUE, (Integer) (-16711681), "cyan", "darkblue", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_CYAN, Colors.DARK_GOLDEN_ROD, "darkcyan", "darkgoldenrod", map);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_GREEN, (Integer) (-5658199), "darkgray", "darkgreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_KHAKI, (Integer) (-5658199), "darkgrey", "darkkhaki", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_MAGENTA, Colors.DARK_OLIVE_GREEN, "darkmagenta", "darkolivegreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_ORANGE, Colors.DARK_ORCHID, "darkorange", "darkorchid", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_RED, Colors.DARK_SALMON, "darkred", "darksalmon", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_SEA_GREEN, Colors.DARK_SLATE_BLUE, "darkseagreen", "darkslateblue", map);
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_VIOLET, Integer.valueOf(Colors.DARK_TURQUOISE), "darkturquoise", "darkviolet", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DEEP_PINK, Colors.DEEP_SKY_BLUE, "deeppink", "deepskyblue", map);
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.FIRE_BRICK, Integer.valueOf(Colors.DODGER_BLUE), "dodgerblue", "firebrick", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.FLORAL_WHITE, Colors.FOREST_GREEN, "floralwhite", "forestgreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.GAINSBORO, (Integer) (-65281), "fuchsia", "gainsboro", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.GHOST_WHITE, Colors.GOLD, "ghostwhite", "gold", map);
        map.put("goldenrod", Integer.valueOf(Colors.GOLDEN_ROD));
        map.put("gray", -8355712);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.GREEN, Colors.GREEN_YELLOW, "green", "greenyellow", map);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.HONEY_DEW, (Integer) (-8355712), "grey", "honeydew", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.HOT_PINK, Colors.INDIAN_RED, "hotpink", "indianred", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.INDIGO, -16, "indigo", "ivory", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.KHAKI, Colors.LAVENDER, "khaki", "lavender", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LAVENDER_BLUSH, Colors.LAWN_GREEN, "lavenderblush", "lawngreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LEMON_CHIFFON, Colors.LIGHT_BLUE, "lemonchiffon", "lightblue", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIGHT_CORAL, Colors.LIGHT_CYAN, "lightcoral", "lightcyan", map);
        map.put("lightgoldenrodyellow", Integer.valueOf(Colors.LIGHT_GOLDEN_ROD_YELLOW));
        map.put("lightgray", -2894893);
        map.put("lightgreen", Integer.valueOf(Colors.LIGHT_GREEN));
        map.put("lightgrey", -2894893);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIGHT_PINK, Colors.LIGHT_SALMON, "lightpink", "lightsalmon", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIGHT_SEA_GREEN, Colors.LIGHT_SKY_BLUE, "lightseagreen", "lightskyblue", map);
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(-32, Integer.valueOf(Colors.LIGHT_STEEL_BLUE), "lightsteelblue", "lightyellow", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIME, Colors.LIME_GREEN, "lime", "limegreen", map);
        map.put("linen", Integer.valueOf(Colors.LINEN));
        map.put("magenta", -65281);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MAROON, Colors.MEDIUM_AQUA_MARINE, "maroon", "mediumaquamarine", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_BLUE, Colors.MEDIUM_ORCHID, "mediumblue", "mediumorchid", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_PURPLE, Colors.MEDIUM_SEA_GREEN, "mediumpurple", "mediumseagreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_SLATE_BLUE, Colors.MEDIUM_SPRING_GREEN, "mediumslateblue", "mediumspringgreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_TURQUOISE, Colors.MEDIUM_VIOLET_RED, "mediumturquoise", "mediumvioletred", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MIDNIGHT_BLUE, Colors.MINT_CREAM, "midnightblue", "mintcream", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MISTY_ROSE, Colors.MOCCASIN, "mistyrose", "moccasin", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.NAVAJO_WHITE, Colors.NAVY, "navajowhite", "navy", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.OLD_LACE, Colors.OLIVE, "oldlace", "olive", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.OLIVE_DRAB, Colors.ORANGE, "olivedrab", "orange", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.ORANGE_RED, Colors.ORCHID, "orangered", "orchid", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PALE_GOLDEN_ROD, Colors.PALE_GREEN, "palegoldenrod", "palegreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PALE_TURQUOISE, Colors.PALE_VIOLET_RED, "paleturquoise", "palevioletred", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PAPAYA_WHIP, Colors.PEACH_PUFF, "papayawhip", "peachpuff", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PERU, Colors.PINK, "peru", "pink", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PLUM, Colors.POWDER_BLUE, "plum", "powderblue", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PURPLE, Colors.REBECCA_PURPLE, "purple", "rebeccapurple", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(-65536, Colors.ROSY_BROWN, "red", "rosybrown", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.ROYAL_BLUE, Colors.SADDLE_BROWN, "royalblue", "saddlebrown", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SALMON, Colors.SANDY_BROWN, "salmon", "sandybrown", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SEA_GREEN, Colors.SEA_SHELL, "seagreen", "seashell", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SIENNA, Colors.SILVER, "sienna", "silver", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SKY_BLUE, Colors.SLATE_BLUE, "skyblue", "slateblue", map);
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.SPRING_GREEN, Integer.valueOf(Colors.SNOW), "snow", "springgreen", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.STEEL_BLUE, Colors.TAN, "steelblue", "tan", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.TEAL, Colors.THISTLE, "teal", "thistle", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.TOMATO, 0, "tomato", "transparent", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.TURQUOISE, Colors.VIOLET, "turquoise", "violet", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.WHEAT, -1, "wheat", "white", map);
        OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.WHITE_SMOKE, -256, "whitesmoke", "yellow", map);
        map.put("yellowgreen", Integer.valueOf(Colors.YELLOW_GREEN));
    }

    private ColorParser() {
    }

    @ColorInt
    private static int parseColorInternal(String str, boolean z2) {
        Preconditions.checkArgument(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i2 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i2;
            }
            if (strReplace.length() == 9) {
                return ((i2 & 255) << 24) | (i2 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith(RGBA)) {
            Matcher matcher = (z2 ? RGBA_PATTERN_FLOAT_ALPHA : RGBA_PATTERN_INT_ALPHA).matcher(strReplace);
            if (matcher.matches()) {
                return Color.argb(z2 ? (int) (Float.parseFloat((String) Preconditions.checkNotNull(matcher.group(4))) * 255.0f) : Integer.parseInt((String) Preconditions.checkNotNull(matcher.group(4)), 10), Integer.parseInt((String) Preconditions.checkNotNull(matcher.group(1)), 10), Integer.parseInt((String) Preconditions.checkNotNull(matcher.group(2)), 10), Integer.parseInt((String) Preconditions.checkNotNull(matcher.group(3)), 10));
            }
        } else if (strReplace.startsWith(RGB)) {
            Matcher matcher2 = RGB_PATTERN.matcher(strReplace);
            if (matcher2.matches()) {
                return Color.rgb(Integer.parseInt((String) Preconditions.checkNotNull(matcher2.group(1)), 10), Integer.parseInt((String) Preconditions.checkNotNull(matcher2.group(2)), 10), Integer.parseInt((String) Preconditions.checkNotNull(matcher2.group(3)), 10));
            }
        } else {
            Integer num = COLOR_MAP.get(Ascii.toLowerCase(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    @ColorInt
    public static int parseCssColor(String str) {
        return parseColorInternal(str, true);
    }

    @ColorInt
    public static int parseTtmlColor(String str) {
        return parseColorInternal(str, false);
    }
}
