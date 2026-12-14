package com.amazon.camel.droid.common.utils;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes23.dex */
public class LogFormatUtil {
    public String formatMessageWithModuleID(String str, String str2) {
        return String.format(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("[Module Id: %s] ", str), str2);
    }
}
