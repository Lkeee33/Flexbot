package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesErrorModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/HesErrorResponse;", "", "requestId", "", MAPWebViewEventHelper.KEY_ERRORS, "", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/HesError;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getRequestId", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HesErrorResponse {
    private final List<HesError> errors;
    private final String requestId;

    /* JADX WARN: Multi-variable type inference failed */
    public HesErrorResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public HesErrorResponse(String str, List<HesError> list) {
        this.requestId = str;
        this.errors = list;
    }

    public /* synthetic */ HesErrorResponse(String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HesErrorResponse copy$default(HesErrorResponse hesErrorResponse, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hesErrorResponse.requestId;
        }
        if ((i2 & 2) != 0) {
            list = hesErrorResponse.errors;
        }
        return hesErrorResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final List<HesError> component2() {
        return this.errors;
    }

    public final HesErrorResponse copy(String requestId, List<HesError> errors) {
        return new HesErrorResponse(requestId, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HesErrorResponse)) {
            return false;
        }
        HesErrorResponse hesErrorResponse = (HesErrorResponse) other;
        return Intrinsics.areEqual(this.requestId, hesErrorResponse.requestId) && Intrinsics.areEqual(this.errors, hesErrorResponse.errors);
    }

    public final List<HesError> getErrors() {
        return this.errors;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<HesError> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("HesErrorResponse(requestId=", this.requestId, ", errors=", CrashDetailKeys.CLOSED_PARENTHESIS, this.errors);
    }
}
