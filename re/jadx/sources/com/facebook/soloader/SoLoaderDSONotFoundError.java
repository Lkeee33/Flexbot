package com.facebook.soloader;

import android.content.Context;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes5.dex */
@DoNotStripAny
public class SoLoaderDSONotFoundError extends SoLoaderULError {
    public SoLoaderDSONotFoundError(String str) {
        super(str);
    }

    public SoLoaderDSONotFoundError(String str, String str2) {
        super(str, str2);
    }

    public static SoLoaderDSONotFoundError create(String str, Context context, SoSource[] soSourceArr) {
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i2 = 0; i2 < soSourceArr.length; i2++) {
            sbM.append("\n\t\tSoSource ");
            sbM.append(i2);
            sbM.append(": ");
            sbM.append(soSourceArr[i2].toString());
        }
        if (context != null) {
            sbM.append("\n\tNative lib dir: ");
            sbM.append(context.getApplicationInfo().nativeLibraryDir);
            sbM.append("\n");
        }
        return new SoLoaderDSONotFoundError(str, sbM.toString());
    }
}
