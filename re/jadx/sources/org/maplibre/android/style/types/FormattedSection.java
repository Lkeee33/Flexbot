package org.maplibre.android.style.types;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.maps.visual.style.layer.LayerPropertyName;
import java.util.Arrays;
import java.util.HashMap;
import org.maplibre.android.utils.ColorUtils;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public class FormattedSection {
    private Number fontScale;
    private String[] fontStack;
    private String text;
    private String textColor;

    public FormattedSection(@NonNull String str) {
        this(str, null, null, null);
    }

    @Deprecated
    public FormattedSection(@NonNull String str, @Nullable Number number) {
        this(str, number, null, null);
    }

    @Deprecated
    public FormattedSection(@NonNull String str, @Nullable Number number, @Nullable String[] strArr) {
        this(str, number, strArr, null);
    }

    public FormattedSection(@NonNull String str, @Nullable Number number, @Nullable String[] strArr, @Nullable String str2) {
        this.text = str;
        this.fontScale = number;
        this.fontStack = strArr;
        this.textColor = str2;
    }

    @Deprecated
    public FormattedSection(@NonNull String str, @Nullable String[] strArr) {
        this(str, null, strArr, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FormattedSection formattedSection = (FormattedSection) obj;
            String str = this.text;
            if (str == null ? formattedSection.text != null : !str.equals(formattedSection.text)) {
                return false;
            }
            Number number = this.fontScale;
            if (number == null ? formattedSection.fontScale != null : !number.equals(formattedSection.fontScale)) {
                return false;
            }
            if (!Arrays.equals(this.fontStack, formattedSection.fontStack)) {
                return false;
            }
            String str2 = this.textColor;
            if (str2 != null) {
                return str2.equals(formattedSection.textColor);
            }
            if (formattedSection.textColor == null) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public Number getFontScale() {
        return this.fontScale;
    }

    @Nullable
    public String[] getFontStack() {
        return this.fontStack;
    }

    @NonNull
    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Number number = this.fontScale;
        int iHashCode2 = (((iHashCode + (number != null ? number.hashCode() : 0)) * 31) + Arrays.hashCode(this.fontStack)) * 31;
        String str2 = this.textColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public void setFontScale(@Nullable Number number) {
        this.fontScale = number;
    }

    public void setFontStack(@Nullable String[] strArr) {
        this.fontStack = strArr;
    }

    public void setTextColor(@ColorInt int i2) {
        this.textColor = ColorUtils.colorToRgbaString(i2);
    }

    public void setTextColor(@NonNull Object obj) {
        setTextColor((String) obj);
    }

    public void setTextColor(@Nullable String str) {
        this.textColor = str;
    }

    public Object[] toArray() {
        HashMap map = new HashMap();
        map.put("font-scale", this.fontScale);
        map.put(LayerPropertyName.TEXT_FONT, this.fontStack);
        map.put(LayerPropertyName.TEXT_COLOR, this.textColor);
        return new Object[]{this.text, map};
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FormattedSection{text='");
        sb.append(this.text);
        sb.append("', fontScale=");
        sb.append(this.fontScale);
        sb.append(", fontStack=");
        sb.append(Arrays.toString(this.fontStack));
        sb.append(", textColor='");
        return G$$ExternalSyntheticOutline0.m(sb, this.textColor, "'}");
    }
}
