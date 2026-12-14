package com.amazon.rabbit.android.driversafety.hazardfeedback.fetchandtranslatestopdata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAndTranslateStopDataTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardfeedback/fetchandtranslatestopdata/FetchAndTranslateStopDataTaskHandlerContract;", "", "currentStopPrimaryKey", "", "<init>", "(Ljava/lang/String;)V", "getCurrentStopPrimaryKey$RabbitHazardFeedback_Android_release", "()Ljava/lang/String;", "component1", "component1$RabbitHazardFeedback_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchAndTranslateStopDataTaskHandlerContract {
    private final String currentStopPrimaryKey;

    public FetchAndTranslateStopDataTaskHandlerContract(String str) {
        this.currentStopPrimaryKey = str;
    }

    public static /* synthetic */ FetchAndTranslateStopDataTaskHandlerContract copy$default(FetchAndTranslateStopDataTaskHandlerContract fetchAndTranslateStopDataTaskHandlerContract, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchAndTranslateStopDataTaskHandlerContract.currentStopPrimaryKey;
        }
        return fetchAndTranslateStopDataTaskHandlerContract.copy(str);
    }

    /* JADX INFO: renamed from: component1$RabbitHazardFeedback_Android_release, reason: from getter */
    public final String getCurrentStopPrimaryKey() {
        return this.currentStopPrimaryKey;
    }

    public final FetchAndTranslateStopDataTaskHandlerContract copy(String currentStopPrimaryKey) {
        return new FetchAndTranslateStopDataTaskHandlerContract(currentStopPrimaryKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FetchAndTranslateStopDataTaskHandlerContract) && Intrinsics.areEqual(this.currentStopPrimaryKey, ((FetchAndTranslateStopDataTaskHandlerContract) other).currentStopPrimaryKey);
    }

    public final String getCurrentStopPrimaryKey$RabbitHazardFeedback_Android_release() {
        return this.currentStopPrimaryKey;
    }

    public int hashCode() {
        String str = this.currentStopPrimaryKey;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FetchAndTranslateStopDataTaskHandlerContract(currentStopPrimaryKey=", this.currentStopPrimaryKey, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
