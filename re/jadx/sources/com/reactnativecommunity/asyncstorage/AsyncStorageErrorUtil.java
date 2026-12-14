package com.reactnativecommunity.asyncstorage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes17.dex */
public class AsyncStorageErrorUtil {
    public static WritableMap getDBError(String str) {
        return getError(str, "Database Error");
    }

    public static WritableMap getError(String str, String str2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", str2);
        if (str != null) {
            writableMapCreateMap.putString("key", str);
        }
        return writableMapCreateMap;
    }

    public static WritableMap getInvalidKeyError(String str) {
        return getError(str, "Invalid key");
    }

    public static WritableMap getInvalidValueError(String str) {
        return getError(str, "Invalid Value");
    }
}
