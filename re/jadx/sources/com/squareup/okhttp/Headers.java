package com.squareup.okhttp;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.squareup.okhttp.internal.http.HttpDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class Headers {
    public final String[] namesAndValues;

    public static final class Builder {
        public final ArrayList namesAndValues = new ArrayList(20);

        public final void add(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            if (str.length() == 0 || str.indexOf(0) != -1 || str2.indexOf(0) != -1) {
                throw new IllegalArgumentException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Unexpected header: ", str, ": ", str2));
            }
            addLenient(str, str2);
        }

        public final void addLenient(String str) {
            int iIndexOf = str.indexOf(":", 1);
            if (iIndexOf != -1) {
                addLenient(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            } else if (str.startsWith(":")) {
                addLenient("", str.substring(1));
            } else {
                addLenient("", str);
            }
        }

        public final void addLenient(String str, String str2) {
            ArrayList arrayList = this.namesAndValues;
            arrayList.add(str);
            arrayList.add(str2.trim());
        }

        public final void removeAll(String str) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.namesAndValues;
                if (i2 >= arrayList.size()) {
                    return;
                }
                if (str.equalsIgnoreCase((String) arrayList.get(i2))) {
                    arrayList.remove(i2);
                    arrayList.remove(i2);
                    i2 -= 2;
                }
                i2 += 2;
            }
        }

        public final void set(String str, String str2) {
            removeAll(str);
            add(str, str2);
        }
    }

    public Headers(Builder builder) {
        this.namesAndValues = (String[]) builder.namesAndValues.toArray(new String[builder.namesAndValues.size()]);
    }

    public Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    private static String get(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static Headers of(Map<String, String> map) {
        if (map == null) {
            throw new IllegalArgumentException("Expected map with header names and values");
        }
        String[] strArr = new String[map.size() * 2];
        int i2 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            String strTrim = entry.getKey().trim();
            String strTrim2 = entry.getValue().trim();
            if (strTrim.length() == 0 || strTrim.indexOf(0) != -1 || strTrim2.indexOf(0) != -1) {
                throw new IllegalArgumentException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Unexpected header: ", strTrim, ": ", strTrim2));
            }
            strArr[i2] = strTrim;
            strArr[i2 + 1] = strTrim2;
            i2 += 2;
        }
        return new Headers(strArr);
    }

    public static Headers of(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i2 = 0; i2 < strArr2.length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i2] = str.trim();
        }
        for (int i3 = 0; i3 < strArr2.length; i3 += 2) {
            String str2 = strArr2[i3];
            String str3 = strArr2[i3 + 1];
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Unexpected header: ", str2, ": ", str3));
            }
        }
        return new Headers(strArr2);
    }

    public final String get(String str) {
        return get(this.namesAndValues, str);
    }

    public final Date getDate() {
        String str = get(this.namesAndValues, "Last-Modified");
        if (str != null) {
            return HttpDate.parse(str);
        }
        return null;
    }

    public final String name(int i2) {
        int i3 = i2 * 2;
        if (i3 < 0) {
            return null;
        }
        String[] strArr = this.namesAndValues;
        if (i3 >= strArr.length) {
            return null;
        }
        return strArr[i3];
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        Collections.addAll(builder.namesAndValues, this.namesAndValues);
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(name(i2));
            sb.append(": ");
            sb.append(value(i2));
            sb.append("\n");
        }
        return sb.toString();
    }

    public final String value(int i2) {
        int i3 = (i2 * 2) + 1;
        if (i3 < 0) {
            return null;
        }
        String[] strArr = this.namesAndValues;
        if (i3 >= strArr.length) {
            return null;
        }
        return strArr[i3];
    }

    public final List<String> values(String str) {
        int size = size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            if (str.equalsIgnoreCase(name(i2))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i2));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
    }
}
