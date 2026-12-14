package com.amazon.rabbit.issuecenter.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rabbit.lapin.stringservice.ParameterizedString;
import com.amazon.rabbit.lapin.stringservice.ParameterizedString$$serializer;
import com.amazon.rabbit.lapin.stringservice.StringsV2;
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

/* JADX INFO: compiled from: GetResult.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012Bi\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u0010\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u0010(\u001a\u00020\u0000J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jg\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010:\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010)\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\u001b¨\u0006F"}, d2 = {"Lcom/amazon/rabbit/issuecenter/model/GetResult;", "", "success", "", "transporterId", "", "failReason", "Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;", "errorCode", "questionnaire", "Lcom/amazon/rabbit/issuecenter/model/QuestionnaireData;", OTPStateMachineConstants.STRINGS, "Lcom/amazon/rabbit/issuecenter/model/StringsData;", "blocks", "Lcom/amazon/rabbit/issuecenter/model/BlocksData;", "exemptionRequests", "Lcom/amazon/rabbit/issuecenter/model/ExemptionRequestsData;", "<init>", "(ZLjava/lang/String;Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;Ljava/lang/String;Lcom/amazon/rabbit/issuecenter/model/QuestionnaireData;Lcom/amazon/rabbit/issuecenter/model/StringsData;Lcom/amazon/rabbit/issuecenter/model/BlocksData;Lcom/amazon/rabbit/issuecenter/model/ExemptionRequestsData;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;Ljava/lang/String;Lcom/amazon/rabbit/issuecenter/model/QuestionnaireData;Lcom/amazon/rabbit/issuecenter/model/StringsData;Lcom/amazon/rabbit/issuecenter/model/BlocksData;Lcom/amazon/rabbit/issuecenter/model/ExemptionRequestsData;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSuccess", "()Z", "getTransporterId", "()Ljava/lang/String;", "getFailReason", "()Lcom/amazon/rabbit/lapin/stringservice/ParameterizedString;", "getErrorCode", "getQuestionnaire", "()Lcom/amazon/rabbit/issuecenter/model/QuestionnaireData;", "getStrings", "()Lcom/amazon/rabbit/issuecenter/model/StringsData;", "getBlocks", "()Lcom/amazon/rabbit/issuecenter/model/BlocksData;", "getExemptionRequests", "()Lcom/amazon/rabbit/issuecenter/model/ExemptionRequestsData;", "merge", "newResult", "stringsV2", "Lcom/amazon/rabbit/lapin/stringservice/StringsV2;", "getStringsV2", "()Lcom/amazon/rabbit/lapin/stringservice/StringsV2;", "locale", "getLocale", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$IssueCenter_Kotlin_release", "$serializer", "Companion", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetResult {
    private final BlocksData blocks;
    private final String errorCode;
    private final ExemptionRequestsData exemptionRequests;
    private final ParameterizedString failReason;
    private final QuestionnaireData questionnaire;
    private final StringsData strings;
    private final boolean success;
    private final String transporterId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: GetResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/issuecenter/model/GetResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/issuecenter/model/GetResult;", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<GetResult> serializer() {
            return GetResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetResult(int i2, boolean z2, String str, ParameterizedString parameterizedString, String str2, QuestionnaireData questionnaireData, StringsData stringsData, BlocksData blocksData, ExemptionRequestsData exemptionRequestsData, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, GetResult$$serializer.INSTANCE.getDescriptor());
        }
        this.success = z2;
        if ((i2 & 2) == 0) {
            this.transporterId = null;
        } else {
            this.transporterId = str;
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
        if ((i2 & 16) == 0) {
            this.questionnaire = null;
        } else {
            this.questionnaire = questionnaireData;
        }
        if ((i2 & 32) == 0) {
            this.strings = null;
        } else {
            this.strings = stringsData;
        }
        if ((i2 & 64) == 0) {
            this.blocks = null;
        } else {
            this.blocks = blocksData;
        }
        if ((i2 & 128) == 0) {
            this.exemptionRequests = null;
        } else {
            this.exemptionRequests = exemptionRequestsData;
        }
    }

    public GetResult(boolean z2, String str, ParameterizedString parameterizedString, String str2, QuestionnaireData questionnaireData, StringsData stringsData, BlocksData blocksData, ExemptionRequestsData exemptionRequestsData) {
        this.success = z2;
        this.transporterId = str;
        this.failReason = parameterizedString;
        this.errorCode = str2;
        this.questionnaire = questionnaireData;
        this.strings = stringsData;
        this.blocks = blocksData;
        this.exemptionRequests = exemptionRequestsData;
    }

    public /* synthetic */ GetResult(boolean z2, String str, ParameterizedString parameterizedString, String str2, QuestionnaireData questionnaireData, StringsData stringsData, BlocksData blocksData, ExemptionRequestsData exemptionRequestsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : parameterizedString, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : questionnaireData, (i2 & 32) != 0 ? null : stringsData, (i2 & 64) != 0 ? null : blocksData, (i2 & 128) != 0 ? null : exemptionRequestsData);
    }

    public static /* synthetic */ GetResult copy$default(GetResult getResult, boolean z2, String str, ParameterizedString parameterizedString, String str2, QuestionnaireData questionnaireData, StringsData stringsData, BlocksData blocksData, ExemptionRequestsData exemptionRequestsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = getResult.success;
        }
        if ((i2 & 2) != 0) {
            str = getResult.transporterId;
        }
        if ((i2 & 4) != 0) {
            parameterizedString = getResult.failReason;
        }
        if ((i2 & 8) != 0) {
            str2 = getResult.errorCode;
        }
        if ((i2 & 16) != 0) {
            questionnaireData = getResult.questionnaire;
        }
        if ((i2 & 32) != 0) {
            stringsData = getResult.strings;
        }
        if ((i2 & 64) != 0) {
            blocksData = getResult.blocks;
        }
        if ((i2 & 128) != 0) {
            exemptionRequestsData = getResult.exemptionRequests;
        }
        BlocksData blocksData2 = blocksData;
        ExemptionRequestsData exemptionRequestsData2 = exemptionRequestsData;
        QuestionnaireData questionnaireData2 = questionnaireData;
        StringsData stringsData2 = stringsData;
        return getResult.copy(z2, str, parameterizedString, str2, questionnaireData2, stringsData2, blocksData2, exemptionRequestsData2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$IssueCenter_Kotlin_release(GetResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeBooleanElement(serialDesc, 0, self.success);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.transporterId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.transporterId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.failReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, ParameterizedString$$serializer.INSTANCE, self.failReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.errorCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.errorCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.questionnaire != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, QuestionnaireData$$serializer.INSTANCE, self.questionnaire);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.strings != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringsData$$serializer.INSTANCE, self.strings);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.blocks != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, BlocksData$$serializer.INSTANCE, self.blocks);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.exemptionRequests == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, ExemptionRequestsData$$serializer.INSTANCE, self.exemptionRequests);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ParameterizedString getFailReason() {
        return this.failReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuestionnaireData getQuestionnaire() {
        return this.questionnaire;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final StringsData getStrings() {
        return this.strings;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BlocksData getBlocks() {
        return this.blocks;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ExemptionRequestsData getExemptionRequests() {
        return this.exemptionRequests;
    }

    public final GetResult copy(boolean success, String transporterId, ParameterizedString failReason, String errorCode, QuestionnaireData questionnaire, StringsData strings, BlocksData blocks, ExemptionRequestsData exemptionRequests) {
        return new GetResult(success, transporterId, failReason, errorCode, questionnaire, strings, blocks, exemptionRequests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetResult)) {
            return false;
        }
        GetResult getResult = (GetResult) other;
        return this.success == getResult.success && Intrinsics.areEqual(this.transporterId, getResult.transporterId) && Intrinsics.areEqual(this.failReason, getResult.failReason) && Intrinsics.areEqual(this.errorCode, getResult.errorCode) && Intrinsics.areEqual(this.questionnaire, getResult.questionnaire) && Intrinsics.areEqual(this.strings, getResult.strings) && Intrinsics.areEqual(this.blocks, getResult.blocks) && Intrinsics.areEqual(this.exemptionRequests, getResult.exemptionRequests);
    }

    public final BlocksData getBlocks() {
        return this.blocks;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final ExemptionRequestsData getExemptionRequests() {
        return this.exemptionRequests;
    }

    public final ParameterizedString getFailReason() {
        return this.failReason;
    }

    public final String getLocale() {
        Strings strings;
        StringsData stringsData = this.strings;
        if (stringsData == null || (strings = stringsData.getStrings()) == null) {
            return null;
        }
        return strings.getLocale();
    }

    public final QuestionnaireData getQuestionnaire() {
        return this.questionnaire;
    }

    public final StringsData getStrings() {
        return this.strings;
    }

    public final StringsV2 getStringsV2() {
        Strings strings;
        StringsData stringsData = this.strings;
        if (stringsData == null || (strings = stringsData.getStrings()) == null) {
            return null;
        }
        return new StringsV2(strings.getSingular(), strings.getPlurals());
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        String str = this.transporterId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ParameterizedString parameterizedString = this.failReason;
        int iHashCode3 = (iHashCode2 + (parameterizedString == null ? 0 : parameterizedString.hashCode())) * 31;
        String str2 = this.errorCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        QuestionnaireData questionnaireData = this.questionnaire;
        int iHashCode5 = (iHashCode4 + (questionnaireData == null ? 0 : questionnaireData.hashCode())) * 31;
        StringsData stringsData = this.strings;
        int iHashCode6 = (iHashCode5 + (stringsData == null ? 0 : stringsData.hashCode())) * 31;
        BlocksData blocksData = this.blocks;
        int iHashCode7 = (iHashCode6 + (blocksData == null ? 0 : blocksData.hashCode())) * 31;
        ExemptionRequestsData exemptionRequestsData = this.exemptionRequests;
        return iHashCode7 + (exemptionRequestsData != null ? exemptionRequestsData.hashCode() : 0);
    }

    public final GetResult merge(GetResult newResult) {
        Intrinsics.checkNotNullParameter(newResult, "newResult");
        boolean z2 = newResult.success;
        String str = newResult.transporterId;
        if (str == null) {
            str = this.transporterId;
        }
        String str2 = str;
        ParameterizedString parameterizedString = newResult.failReason;
        QuestionnaireData questionnaireData = newResult.questionnaire;
        if (questionnaireData == null) {
            questionnaireData = this.questionnaire;
        }
        QuestionnaireData questionnaireData2 = questionnaireData;
        StringsData stringsData = newResult.strings;
        if (stringsData == null) {
            stringsData = this.strings;
        }
        StringsData stringsData2 = stringsData;
        BlocksData blocksData = newResult.blocks;
        if (blocksData == null) {
            blocksData = this.blocks;
        }
        BlocksData blocksData2 = blocksData;
        ExemptionRequestsData exemptionRequestsData = newResult.exemptionRequests;
        if (exemptionRequestsData == null) {
            exemptionRequestsData = this.exemptionRequests;
        }
        return copy$default(this, z2, str2, parameterizedString, null, questionnaireData2, stringsData2, blocksData2, exemptionRequestsData, 8, null);
    }

    public String toString() {
        boolean z2 = this.success;
        String str = this.transporterId;
        ParameterizedString parameterizedString = this.failReason;
        String str2 = this.errorCode;
        QuestionnaireData questionnaireData = this.questionnaire;
        StringsData stringsData = this.strings;
        BlocksData blocksData = this.blocks;
        ExemptionRequestsData exemptionRequestsData = this.exemptionRequests;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("GetResult(success=", ", transporterId=", str, ", failReason=", z2);
        sbM.append(parameterizedString);
        sbM.append(", errorCode=");
        sbM.append(str2);
        sbM.append(", questionnaire=");
        sbM.append(questionnaireData);
        sbM.append(", strings=");
        sbM.append(stringsData);
        sbM.append(", blocks=");
        sbM.append(blocksData);
        sbM.append(", exemptionRequests=");
        sbM.append(exemptionRequestsData);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
