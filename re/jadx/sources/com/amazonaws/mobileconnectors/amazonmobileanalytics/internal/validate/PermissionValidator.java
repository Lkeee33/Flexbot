package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.validate;

import a.G$$ExternalSyntheticOutline0;
import android.content.Context;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class PermissionValidator {
    private final String permission;

    public PermissionValidator(String str) {
        this.permission = str;
    }

    private boolean hasPermission(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public void validate(Context context) {
        if (!hasPermission(context, this.permission)) {
            throw new RuntimeException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.permission, " permission is not granted."));
        }
    }
}
