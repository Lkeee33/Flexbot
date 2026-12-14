package com.amazon.identity.mobi.common.ui;

import a.Q$$ExternalSyntheticOutline0;
import android.app.Activity;
import android.util.Log;
import androidx.window.reflection.WindowExtensionsConstants;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes24.dex */
public class MAPUIActivityBase extends Activity {
    private int getResourceId(String str, String str2) {
        int identifier = getResources().getIdentifier(str2, str, getPackageName());
        if (identifier != 0) {
            return identifier;
        }
        Log.e("MAPActivityBase", Q$$ExternalSyntheticOutline0.m("The ", str, " resource ", str2, " has not been found"));
        throw new IllegalArgumentException(StringUtils$$ExternalSyntheticLambda0.m(str, " Resource ", str2, " not found"));
    }

    public int getAnimId(String str) {
        return getResourceId("anim", str);
    }

    public int getId(String str) {
        return getResourceId("id", str);
    }

    public int getLayoutId(String str) {
        return getResourceId(WindowExtensionsConstants.LAYOUT_PACKAGE, str);
    }
}
