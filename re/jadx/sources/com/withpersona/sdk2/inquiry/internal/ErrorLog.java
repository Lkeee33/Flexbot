package com.withpersona.sdk2.inquiry.internal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorReportingManager.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/ErrorLog;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorLog {
    public final String info;

    public ErrorLog(String str) {
        this.info = str;
    }

    public static ErrorLog copy$default(ErrorLog errorLog, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = errorLog.info;
        }
        errorLog.getClass();
        return new ErrorLog(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ErrorLog) && Intrinsics.areEqual(this.info, ((ErrorLog) obj).info);
    }

    public final int hashCode() {
        String str = this.info;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ErrorLog(info=", this.info, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
