package com.amazon.coral.annotation.customtrait;

import com.amplifyframework.core.model.ModelIdentifier;

/* JADX INFO: loaded from: classes23.dex */
class JavaEmitterUtil {
    public static String escapeForJavaStringLiteral(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\\", "\\\\").replace("\n", "\\n").replace(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, "\\\"").replaceAll("\\\\u005D", "\\u005D").replaceAll("\\\\u005B", "\\u005B");
    }
}
