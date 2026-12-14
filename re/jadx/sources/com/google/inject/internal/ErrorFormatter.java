package com.google.inject.internal;

import java.util.Formatter;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public final class ErrorFormatter {
    private ErrorFormatter() {
    }

    public static void formatSources(int i2, List<Object> list, Formatter formatter) {
        int i3 = 0;
        while (i3 < list.size()) {
            Object obj = list.get(i3);
            if (i3 == 0) {
                formatter.format("%-3s: ", Integer.valueOf(i2));
            } else {
                formatter.format(SourceFormatter.INDENT, new Object[0]);
            }
            new SourceFormatter(obj, formatter, i3 == 0).format();
            i3++;
        }
    }

    public static void formatSources(List<Object> list, Formatter formatter) {
        int i2 = 0;
        while (i2 < list.size()) {
            Object obj = list.get(i2);
            formatter.format("  ", new Object[0]);
            new SourceFormatter(obj, formatter, i2 == 0).format();
            i2++;
        }
    }
}
