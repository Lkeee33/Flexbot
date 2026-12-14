package androidx.constraintlayout.core.dsl;

import a.F$$ExternalSyntheticOutline3;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class Keys {
    public void append(StringBuilder sb, String str, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        sb.append(str);
        sb.append(":");
        sb.append(f2);
        sb.append(",\n");
    }

    public void append(StringBuilder sb, String str, int i2) {
        if (i2 != Integer.MIN_VALUE) {
            F$$ExternalSyntheticOutline3.m(i2, str, ":'", "',\n", sb);
        }
    }

    public void append(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ":'", str2, "',\n");
        }
    }

    public void append(StringBuilder sb, String str, float[] fArr) {
        if (fArr != null) {
            sb.append(str);
            sb.append("percentWidth:");
            sb.append(Arrays.toString(fArr));
            sb.append(",\n");
        }
    }

    public void append(StringBuilder sb, String str, String[] strArr) {
        if (strArr != null) {
            sb.append(str);
            sb.append(":");
            sb.append(unpack(strArr));
            sb.append(",\n");
        }
    }

    public String unpack(String[] strArr) {
        StringBuilder sb = new StringBuilder("[");
        int i2 = 0;
        while (i2 < strArr.length) {
            sb.append(i2 == 0 ? "'" : ",'");
            sb.append(strArr[i2]);
            sb.append("'");
            i2++;
        }
        sb.append("]");
        return sb.toString();
    }
}
