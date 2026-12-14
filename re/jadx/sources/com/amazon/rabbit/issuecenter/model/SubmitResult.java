package com.amazon.rabbit.issuecenter.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lapin.stringservice.ParameterizedString;
import com.amazon.rabbit.lapin.stringservice.ParameterizedString$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SubmitResult.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/issuecenter/model/SubmitResult;", "", "success", "", "exemptionRequestId", "", "failReason", "Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;", "errorCode", "<init>", "(ZLjava/lang/String;Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSuccess", "()Z", "getExemptionRequestId", "()Ljava/lang/String;", "getFailReason", "()Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;", "getErrorCode", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$IssueCenter_Kotlin_release", "$serializer", "Companion", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SubmitResult {
    private final String errorCode;
    private final String exemptionRequestId;
    private final ParameterizedString failReason;
    private final boolean success;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = ParameterizedString.$stable;

    /* JADX INFO: compiled from: SubmitResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/issuecenter/model/SubmitResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/issuecenter/model/SubmitResult;", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SubmitResult> serializer() {
            return SubmitResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SubmitResult(int i2, boolean z2, String str, ParameterizedString parameterizedString, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, SubmitResult$$serializer.INSTANCE.getDescriptor());
        }
        this.success = z2;
        if ((i2 & 2) == 0) {
            this.exemptionRequestId = null;
        } else {
            this.exemptionRequestId = str;
        }
        if ((i2 & 4) == 0) {
            this.failReason = null;
        } else {
            this.failReason = parameterizedString;
        }
        if ((i2 & 8) == 0) {
            this.errorCode = null;
        } else {
            this.errorCode = str2;
        }
    }

    public SubmitResult(boolean z2, String str, ParameterizedString parameterizedString, String str2) {
        this.success = z2;
        this.exemptionRequestId = str;
        this.failReason = parameterizedString;
        this.errorCode = str2;
    }

    public /* synthetic */ SubmitResult(boolean z2, String str, ParameterizedString parameterizedString, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : parameterizedString, (i2 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ SubmitResult copy$default(SubmitResult submitResult, boolean z2, String str, ParameterizedString parameterizedString, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = submitResult.success;
        }
        if ((i2 & 2) != 0) {
            str = submitResult.exemptionRequestId;
        }
        if ((i2 & 4) != 0) {
            parameterizedString = submitResult.failReason;
        }
        if ((i2 & 8) != 0) {
            str2 = submitResult.errorCode;
        }
        return submitResult.copy(z2, str, parameterizedString, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$IssueCenter_Kotlin_release(SubmitResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeBooleanElement(serialDesc, 0, self.success);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.exemptionRequestId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.exemptionRequestId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.failReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, ParameterizedString$$serializer.INSTANCE, self.failReason);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.errorCode == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.errorCode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExemptionRequestId() {
        return this.exemptionRequestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ParameterizedString getFailReason() {
        return this.failReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final SubmitResult copy(boolean success, String exemptionRequestId, ParameterizedString failReason, String errorCode) {
        return new SubmitResult(success, exemptionRequestId, failReason, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitResult)) {
            return false;
        }
        SubmitResult submitResult = (SubmitResult) other;
        return this.success == submitResult.success && Intrinsics.areEqual(this.exemptionRequestId, submitResult.exemptionRequestId) && Intrinsics.areEqual(this.failReason, submitResult.failReason) && Intrinsics.areEqual(this.errorCode, submitResult.errorCode);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getExemptionRequestId() {
        return this.exemptionRequestId;
    }

    public final ParameterizedString getFailReason() {
        return this.failReason;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        String str = this.exemptionRequestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ParameterizedString parameterizedString = this.failReason;
        int iHashCode3 = (iHashCode2 + (parameterizedString == null ? 0 : parameterizedString.hashCode())) * 31;
        String str2 = this.errorCode;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        boolean z2 = this.success;
        String str = this.exemptionRequestId;
        ParameterizedString parameterizedString = this.failReason;
        String str2 = this.errorCode;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("SubmitResult(success=", ", exemptionRequestId=", str, ", failReason=", z2);
        sbM.append(parameterizedString);
        sbM.append(", errorCode=");
        sbM.append(str2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
