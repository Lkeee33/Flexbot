package com.jayway.jsonpath.internal.path;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.jayway.jsonpath.InvalidPathException;
import com.jayway.jsonpath.internal.Utils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes16.dex */
public final class ArrayIndexOperation {
    private static final Pattern COMMA = Pattern.compile("\\s*,\\s*");
    public final List<Integer> indexes;

    public ArrayIndexOperation(ArrayList arrayList) {
        this.indexes = Collections.unmodifiableList(arrayList);
    }

    public static ArrayIndexOperation parse(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (!Character.isDigit(cCharAt) && cCharAt != ',' && cCharAt != ' ' && cCharAt != '-') {
                throw new InvalidPathException("Failed to parse ArrayIndexOperation: ".concat(str));
            }
        }
        String[] strArrSplit = COMMA.split(str, -1);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            arrayList.add(parseInteger(str2));
        }
        return new ArrayIndexOperation(arrayList);
    }

    private static Integer parseInteger(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e2) {
            throw new InvalidPathException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to parse token in ArrayIndexOperation: ", str), e2);
        }
    }

    public final String toString() {
        return "[" + Utils.join(",", this.indexes) + "]";
    }
}
