package com.withpersona.sdk2.commonmark.internal.util;

import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public class Html5Entities {
    private static final String ENTITY_PATH = "/com/withpersona/sdk2/commonmark/internal/util/entities.txt";
    private static final Map<String, String> NAMED_CHARACTER_REFERENCES = readEntities();

    public static String entityToString(String str) {
        int i2;
        if (str.startsWith("&") && str.endsWith(";")) {
            String strM = MetricSchema$$ExternalSyntheticOutline2.m(1, 1, str);
            if (strM.startsWith("#")) {
                String strSubstring = strM.substring(1);
                if (strSubstring.startsWith("x") || strSubstring.startsWith("X")) {
                    strSubstring = strSubstring.substring(1);
                    i2 = 16;
                } else {
                    i2 = 10;
                }
                try {
                    int i3 = Integer.parseInt(strSubstring, i2);
                    return i3 == 0 ? "�" : new String(Character.toChars(i3));
                } catch (IllegalArgumentException unused) {
                    return "�";
                }
            }
            String str2 = NAMED_CHARACTER_REFERENCES.get(strM);
            if (str2 != null) {
                return str2;
            }
        }
        return str;
    }

    private static Map<String, String> readEntities() {
        HashMap map = new HashMap();
        InputStream resourceAsStream = Html5Entities.class.getResourceAsStream(ENTITY_PATH);
        if (resourceAsStream != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!line.isEmpty()) {
                            int iIndexOf = line.indexOf("=");
                            map.put(line.substring(0, iIndexOf), line.substring(iIndexOf + 1));
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    throw new IllegalStateException("Failed reading data for HTML named character references", e);
                }
                bufferedReader.close();
            } catch (IOException e2) {
                throw new IllegalStateException("Failed reading data for HTML named character references", e2);
            }
        }
        map.put("NewLine", "\n");
        return map;
    }
}
