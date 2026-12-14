package com.amazon.rabbit.lapin.stringservice;

import com.amazon.rabbit.android.presentation.scan.spoo.SpooVerifyInteractor;
import com.amazon.rabbit.lapin.metric.LogAndRecordHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParameterizedString.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"getTranslation", "", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "parameterizedString", "Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;", "logAndRecordParameterizedStringError", "", "message", "throwable", "", "LapinCommon-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ParameterizedStringKt {
    public static final String getTranslation(StringService stringService, ParameterizedString parameterizedString) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(parameterizedString, "parameterizedString");
        return parameterizedString.getTranslation(stringService);
    }

    public static final void logAndRecordParameterizedStringError(StringService stringService, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        LogAndRecordHelper.logAndRecordError$default(stringService, message, th, null, null, SpooVerifyInteractor.REASON_INVALID_DATA, "PARAMETERIZED_STRING", null, null, null, 460, null);
    }

    public static /* synthetic */ void logAndRecordParameterizedStringError$default(StringService stringService, String str, Throwable th, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        logAndRecordParameterizedStringError(stringService, str, th);
    }
}
