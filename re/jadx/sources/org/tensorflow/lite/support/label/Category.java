package org.tensorflow.lite.support.label;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.Objects;
import org.tensorflow.lite.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes21.dex */
@UsedByReflection
public final class Category {
    private static final int DEFAULT_INDEX = -1;
    private static final float TOLERANCE = 1.0E-6f;
    public final String displayName;
    public final int index;
    public final String label;
    public final float score;

    @UsedByReflection
    public Category(String str, float f2) {
        this(str, "", f2, -1);
    }

    public Category(String str, String str2, float f2, int i2) {
        this.label = str;
        this.displayName = str2;
        this.score = f2;
        this.index = i2;
    }

    @UsedByReflection
    public static Category create(String str, String str2, float f2) {
        return new Category(str, str2, f2, -1);
    }

    @UsedByReflection
    public static Category create(String str, String str2, float f2, int i2) {
        return new Category(str, str2, f2, i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Category) {
            Category category = (Category) obj;
            if (category.label.equals(this.label) && category.displayName.equals(this.displayName) && Math.abs(category.score - this.score) < 1.0E-6f && category.index == this.index) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.label, this.displayName, Float.valueOf(this.score), Integer.valueOf(this.index));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<Category \"");
        sb.append(this.label);
        sb.append("\" (displayName=");
        sb.append(this.displayName);
        sb.append(" score=");
        sb.append(this.score);
        sb.append(" index=");
        return ExifInterface$$ExternalSyntheticOutline0.m(")>", this.index, sb);
    }
}
