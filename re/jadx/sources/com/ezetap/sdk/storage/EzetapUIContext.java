package com.ezetap.sdk.storage;

import android.graphics.drawable.Drawable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes27.dex */
public class EzetapUIContext {
    private static EzetapUIContext ctx;
    public static HashMap<String, Object> ctxMap = new HashMap<>();
    private static String userName = "";
    private static String currencyCode = "";
    private static Drawable brandedLogo = null;
    private static String KEY_THEME = "THEME";

    private EzetapUIContext() {
    }

    public static void deserialize(FileInputStream fileInputStream) {
        if (ctxMap == null) {
            ctxMap = new HashMap<>();
        }
        if (ctxMap.size() > 0) {
            return;
        }
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            userName = objectInputStream.readUTF();
            HashMap map = (HashMap) objectInputStream.readObject();
            for (String str : map.keySet()) {
                ctxMap.put(str, new JSONObject((String) map.get(str)));
            }
            objectInputStream.close();
        } catch (FileNotFoundException | IOException | ClassNotFoundException | JSONException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[Catch: JSONException -> 0x00c4, TRY_ENTER, TryCatch #1 {JSONException -> 0x00c4, blocks: (B:24:0x0072, B:26:0x0081, B:36:0x00a9, B:38:0x00ad, B:41:0x00bb), top: B:56:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: JSONException -> 0x00c4, TryCatch #1 {JSONException -> 0x00c4, blocks: (B:24:0x0072, B:26:0x0081, B:36:0x00a9, B:38:0x00ad, B:41:0x00bb), top: B:56:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb A[Catch: JSONException -> 0x00c4, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00c4, blocks: (B:24:0x0072, B:26:0x0081, B:36:0x00a9, B:38:0x00ad, B:41:0x00bb), top: B:56:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4 A[SYNTHETIC] */
    public static Object get(String str) {
        Object obj;
        int i2;
        int i3;
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit[0];
        if (!str2.contains("[") || !str2.contains("]")) {
            obj = ctxMap.get(str2);
            if (!(obj instanceof JSONArray)) {
                if (obj instanceof ArrayList) {
                    return obj;
                }
                i2 = 0;
            }
            for (i3 = i2 ^ 1; i3 < strArrSplit.length; i3++) {
                if (!strArrSplit[i3].contains("[") && strArrSplit[i3].contains("]")) {
                    String str3 = strArrSplit[i3];
                    int i4 = Integer.parseInt(str3.substring(str3.indexOf("[") + 1, strArrSplit[i3].indexOf("]")));
                    String str4 = strArrSplit[i3];
                    String strSubstring = str4.substring(0, str4.indexOf("["));
                    if (obj instanceof JSONObject) {
                        try {
                            if (i4 < ((JSONArray) ((JSONObject) obj).get(strSubstring)).length()) {
                                obj = ((JSONArray) ((JSONObject) obj).get(strSubstring)).get(i4);
                            }
                        } catch (JSONException unused) {
                        }
                    } else if (obj instanceof JSONArray) {
                        try {
                            if (i4 < ((JSONArray) obj).length()) {
                                obj = ((JSONArray) obj).get(i4);
                            }
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }
                } else if (obj instanceof JSONObject) {
                    if (((JSONObject) obj).isNull(strArrSplit[i3])) {
                        obj = "";
                    } else {
                        obj = ((JSONObject) obj).get(strArrSplit[i3]);
                    }
                }
            }
            if (obj == null) {
                return null;
            }
            return ((obj instanceof ArrayList) || (obj instanceof JSONObject)) ? obj : obj.toString();
        }
        obj = ctxMap.get(str2.substring(0, str2.indexOf("[")));
        i2 = 1;
        while (i3 < strArrSplit.length) {
            if (!strArrSplit[i3].contains("[")) {
                if (obj instanceof JSONObject) {
                    if (((JSONObject) obj).isNull(strArrSplit[i3])) {
                        obj = "";
                    } else {
                        obj = ((JSONObject) obj).get(strArrSplit[i3]);
                    }
                }
            } else if (obj instanceof JSONObject) {
                if (((JSONObject) obj).isNull(strArrSplit[i3])) {
                    obj = "";
                } else {
                    obj = ((JSONObject) obj).get(strArrSplit[i3]);
                }
            }
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof ArrayList) {
            return obj;
        }
    }

    public static EzetapUIContext getContext() {
        if (ctx == null) {
            ctx = new EzetapUIContext();
        }
        if (ctxMap == null) {
            ctxMap = new HashMap<>();
        }
        return ctx;
    }

    public static void put(String str, Object obj) {
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit[0];
        if (!ctxMap.containsKey(str2)) {
            if (obj instanceof JSONArray) {
                ctxMap.put(str2, obj);
                return;
            }
            ctxMap.put(str2, new JSONObject());
        }
        Object jSONArray = ctxMap.get(str2);
        for (int i2 = 1; i2 < strArrSplit.length - 1; i2++) {
            if (strArrSplit[i2].contains(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                String str3 = strArrSplit[i2].split("\\[")[0];
                if (jSONArray instanceof JSONObject) {
                    if (((JSONObject) jSONArray).isNull(str3)) {
                        try {
                            ((JSONObject) jSONArray).put(str3, new JSONArray());
                        } catch (JSONException unused) {
                        }
                    }
                    try {
                        jSONArray = ((JSONObject) jSONArray).getJSONArray(str3);
                    } catch (JSONException unused2) {
                    }
                }
            } else if (jSONArray instanceof JSONObject) {
                if (((JSONObject) jSONArray).isNull(strArrSplit[i2])) {
                    try {
                        ((JSONObject) jSONArray).put(strArrSplit[i2], new JSONObject());
                    } catch (JSONException unused3) {
                    }
                }
                jSONArray = ((JSONObject) jSONArray).get(strArrSplit[i2]);
            }
        }
        if (jSONArray instanceof JSONObject) {
            try {
                ((JSONObject) jSONArray).put(strArrSplit[strArrSplit.length - 1], obj);
            } catch (JSONException unused4) {
            }
        }
        if (jSONArray instanceof JSONArray) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(strArrSplit[strArrSplit.length - 1], obj);
                ((JSONArray) jSONArray).put(jSONObject);
            } catch (JSONException unused5) {
            }
        }
    }

    public static void serialize(FileOutputStream fileOutputStream) {
        HashMap<String, Object> map = ctxMap;
        if (map == null || map.size() <= 0) {
            return;
        }
        HashMap map2 = new HashMap();
        for (String str : ctxMap.keySet()) {
            if (ctxMap.get(str) != null) {
                map2.put(str, ctxMap.get(str).toString());
            }
        }
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeUTF(userName);
            objectOutputStream.writeObject(map2);
            objectOutputStream.flush();
            objectOutputStream.close();
        } catch (IOException unused) {
        }
    }

    public static String setArrayIndexPosition(String str, int i2) {
        if (!str.contains("[") || !str.contains("]")) {
            return str;
        }
        String strSubstring = str.substring(0, str.lastIndexOf("[") + 1);
        return strSubstring.concat(Integer.toString(i2)).concat(str.substring(str.lastIndexOf("]")));
    }
}
