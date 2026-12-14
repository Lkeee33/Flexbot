package org.maplibre.android.utils;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.core.widget.ImageViewCompat;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.maplibre.android.R$color;
import org.maplibre.android.exceptions.ConversionException;

/* JADX INFO: loaded from: classes21.dex */
public class ColorUtils {
    public static float[] colorToGlRgbaArray(@ColorInt int i2) {
        return new float[]{((i2 >> 16) & 255) / 255.0f, ((i2 >> 8) & 255) / 255.0f, (i2 & 255) / 255.0f, ((i2 >> 24) & 255) / 255.0f};
    }

    public static float[] colorToRgbaArray(@ColorInt int i2) {
        return new float[]{(i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255, ((i2 >> 24) & 255) / 255.0f};
    }

    public static String colorToRgbaString(@ColorInt int i2) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        decimalFormat.applyPattern("#.###");
        String str = decimalFormat.format(((i2 >> 24) & 255) / 255.0f);
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("rgba(", (i2 >> 16) & 255, ", ", (i2 >> 8) & 255, ", ");
        sbM.append(i2 & 255);
        sbM.append(", ");
        sbM.append(str);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @ColorInt
    public static int getAccentColor(@NonNull Context context) {
        try {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(context.getResources().getIdentifier("colorAccent", "attrs", context.getPackageName()), typedValue, true);
            return typedValue.data;
        } catch (Exception unused) {
            return getColorCompat(context, R$color.maplibre_gray);
        }
    }

    private static int getColorCompat(@NonNull Context context, int i2) {
        return context.getResources().getColor(i2, context.getTheme());
    }

    @ColorInt
    public static int getPrimaryColor(@NonNull Context context) {
        try {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(context.getResources().getIdentifier("colorPrimary", "attrs", context.getPackageName()), typedValue, true);
            return typedValue.data;
        } catch (Exception unused) {
            return getColorCompat(context, R$color.maplibre_blue);
        }
    }

    @ColorInt
    public static int getPrimaryDarkColor(@NonNull Context context) {
        try {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(context.getResources().getIdentifier("colorPrimaryDark", "attrs", context.getPackageName()), typedValue, true);
            return typedValue.data;
        } catch (Exception unused) {
            return getColorCompat(context, R$color.maplibre_blue);
        }
    }

    @NonNull
    public static ColorStateList getSelector(@ColorInt int i2) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{i2, i2});
    }

    @ColorInt
    public static int rgbaToColor(@NonNull String str) {
        Matcher matcher = Pattern.compile("rgba?\\s*\\(\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\)").matcher(str);
        if (matcher.matches() && matcher.groupCount() == 3) {
            return Color.rgb((int) Float.parseFloat(matcher.group(1)), (int) Float.parseFloat(matcher.group(2)), (int) Float.parseFloat(matcher.group(3)));
        }
        if (matcher.matches() && matcher.groupCount() == 4) {
            return Color.argb((int) (Float.parseFloat(matcher.group(4)) * 255.0f), (int) Float.parseFloat(matcher.group(1)), (int) Float.parseFloat(matcher.group(2)), (int) Float.parseFloat(matcher.group(3)));
        }
        throw new ConversionException("Not a valid rgb/rgba value");
    }

    public static void setTintList(@NonNull ImageView imageView, @ColorInt int i2) {
        ImageViewCompat.setImageTintList(imageView, getSelector(i2));
    }
}
