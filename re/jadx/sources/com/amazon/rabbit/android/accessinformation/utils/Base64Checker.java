package com.amazon.rabbit.android.accessinformation.utils;

import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: Base64Checker.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/utils/Base64Checker;", "", "<init>", "()V", "isValidBase64String", "", HistoryManagerImpl.INPUT_KEY, "", "isValidBase64String$RabbitAndroidAccessInformation_release", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Base64Checker {
    public static final int $stable = 0;
    public static final Base64Checker INSTANCE = new Base64Checker();

    private Base64Checker() {
    }

    public final boolean isValidBase64String$RabbitAndroidAccessInformation_release(String input) {
        if (input == null || input.length() == 0) {
            return false;
        }
        try {
            Base64.decode(input, 0);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
