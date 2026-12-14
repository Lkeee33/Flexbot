package androidx.graphics.shapes;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Format.jvm.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toStringWithLessPrecision", "", "", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Format_jvmKt {
    public static final String toStringWithLessPrecision(float f2) {
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("%.3f", "format(this, *args)", 1, new Object[]{Float.valueOf(f2)});
    }
}
