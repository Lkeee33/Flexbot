package com.amazon.identity.auth.device.utils;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import com.amazon.identity.auth.device.o7;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ResourceHelper {

    /* JADX INFO: compiled from: DCP */
    public static class ResourceNotFoundException extends RuntimeException {
        private static final long serialVersionUID = 1;

        public ResourceNotFoundException(String str) {
            super(str);
        }
    }

    public static int a(Context context, String str, String str2) {
        int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
        if (identifier != 0) {
            return identifier;
        }
        o7.d("ResourceHelper", Q$$ExternalSyntheticOutline0.m("The ", str, " resource ", str2, " has not been found"));
        throw new ResourceNotFoundException(StringUtils$$ExternalSyntheticLambda0.m(str, " Resource ", str2, " not found"));
    }
}
