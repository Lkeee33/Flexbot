package com.amazon.rabbit.android.communication.iris.models;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Bs\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013BU\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0014Ba\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\"J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bHÆ\u0003J~\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010/J\u0014\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u000fHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001c¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/FeedbackWidget;", "", "identifier", "", "resourceIdentifier", "text", "subtext", "options", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackOption;", "optional", "", "metadata", "Lcom/google/gson/JsonElement;", "show", "", "accumulatedResponses", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackComponentContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/google/gson/JsonElement;Ljava/lang/Integer;Ljava/util/List;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/google/gson/JsonElement;Ljava/lang/Integer;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/google/gson/JsonElement;Ljava/lang/Integer;)V", "getIdentifier", "()Ljava/lang/String;", "getResourceIdentifier", "getText", "getSubtext", "getOptions", "()Ljava/util/List;", "getOptional", "()Z", "getMetadata", "()Lcom/google/gson/JsonElement;", "getShow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAccumulatedResponses", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/google/gson/JsonElement;Ljava/lang/Integer;Ljava/util/List;)Lcom/amazon/rabbit/android/communication/iris/models/FeedbackWidget;", "equals", "other", "hashCode", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackWidget {

    @SerializedName("accumulatedResponses")
    private final List<FeedbackComponentContent> accumulatedResponses;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("metadata")
    private final JsonElement metadata;

    @SerializedName("optional")
    private final boolean optional;

    @SerializedName("options")
    private final List<FeedbackOption> options;

    @SerializedName("resourceIdentifier")
    private final String resourceIdentifier;

    @SerializedName("show")
    private final Integer show;

    @SerializedName("subtext")
    private final String subtext;

    @SerializedName("text")
    private final String text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackWidget(String identifier, String resourceIdentifier, String str, String str2, List<FeedbackOption> options, boolean z2, JsonElement jsonElement, Integer num) {
        this(identifier, resourceIdentifier, str, str2, options, z2, jsonElement, num, (List<FeedbackComponentContent>) null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
        Intrinsics.checkNotNullParameter(options, "options");
    }

    public /* synthetic */ FeedbackWidget(String str, String str2, String str3, String str4, List list, boolean z2, JsonElement jsonElement, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, list, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? null : jsonElement, (i2 & 128) != 0 ? 3 : num);
    }

    public FeedbackWidget(String identifier, String resourceIdentifier, String str, String str2, List<FeedbackOption> options, boolean z2, JsonElement jsonElement, Integer num, List<FeedbackComponentContent> list) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
        Intrinsics.checkNotNullParameter(options, "options");
        this.identifier = identifier;
        this.resourceIdentifier = resourceIdentifier;
        this.text = str;
        this.subtext = str2;
        this.options = options;
        this.optional = z2;
        this.metadata = jsonElement;
        this.show = num;
        this.accumulatedResponses = list;
    }

    public /* synthetic */ FeedbackWidget(String str, String str2, String str3, String str4, List list, boolean z2, JsonElement jsonElement, Integer num, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (List<FeedbackOption>) list, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? null : jsonElement, (i2 & 128) != 0 ? 3 : num, (List<FeedbackComponentContent>) ((i2 & 256) != 0 ? null : list2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackWidget(String identifier, String resourceIdentifier, String str, List<FeedbackOption> options, boolean z2, JsonElement jsonElement, Integer num) {
        this(identifier, resourceIdentifier, str, (String) null, options, z2, jsonElement, num, (List<FeedbackComponentContent>) null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
        Intrinsics.checkNotNullParameter(options, "options");
    }

    public /* synthetic */ FeedbackWidget(String str, String str2, String str3, List list, boolean z2, JsonElement jsonElement, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, list, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : jsonElement, (i2 & 64) != 0 ? 3 : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackWidget copy$default(FeedbackWidget feedbackWidget, String str, String str2, String str3, String str4, List list, boolean z2, JsonElement jsonElement, Integer num, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = feedbackWidget.identifier;
        }
        if ((i2 & 2) != 0) {
            str2 = feedbackWidget.resourceIdentifier;
        }
        if ((i2 & 4) != 0) {
            str3 = feedbackWidget.text;
        }
        if ((i2 & 8) != 0) {
            str4 = feedbackWidget.subtext;
        }
        if ((i2 & 16) != 0) {
            list = feedbackWidget.options;
        }
        if ((i2 & 32) != 0) {
            z2 = feedbackWidget.optional;
        }
        if ((i2 & 64) != 0) {
            jsonElement = feedbackWidget.metadata;
        }
        if ((i2 & 128) != 0) {
            num = feedbackWidget.show;
        }
        if ((i2 & 256) != 0) {
            list2 = feedbackWidget.accumulatedResponses;
        }
        Integer num2 = num;
        List list3 = list2;
        boolean z3 = z2;
        JsonElement jsonElement2 = jsonElement;
        List list4 = list;
        String str5 = str3;
        return feedbackWidget.copy(str, str2, str5, str4, list4, z3, jsonElement2, num2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceIdentifier() {
        return this.resourceIdentifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    public final List<FeedbackOption> component5() {
        return this.options;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getOptional() {
        return this.optional;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final JsonElement getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getShow() {
        return this.show;
    }

    public final List<FeedbackComponentContent> component9() {
        return this.accumulatedResponses;
    }

    public final FeedbackWidget copy(String identifier, String resourceIdentifier, String text, String subtext, List<FeedbackOption> options, boolean optional, JsonElement metadata, Integer show, List<FeedbackComponentContent> accumulatedResponses) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
        Intrinsics.checkNotNullParameter(options, "options");
        return new FeedbackWidget(identifier, resourceIdentifier, text, subtext, options, optional, metadata, show, accumulatedResponses);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackWidget)) {
            return false;
        }
        FeedbackWidget feedbackWidget = (FeedbackWidget) other;
        return Intrinsics.areEqual(this.identifier, feedbackWidget.identifier) && Intrinsics.areEqual(this.resourceIdentifier, feedbackWidget.resourceIdentifier) && Intrinsics.areEqual(this.text, feedbackWidget.text) && Intrinsics.areEqual(this.subtext, feedbackWidget.subtext) && Intrinsics.areEqual(this.options, feedbackWidget.options) && this.optional == feedbackWidget.optional && Intrinsics.areEqual(this.metadata, feedbackWidget.metadata) && Intrinsics.areEqual(this.show, feedbackWidget.show) && Intrinsics.areEqual(this.accumulatedResponses, feedbackWidget.accumulatedResponses);
    }

    public final List<FeedbackComponentContent> getAccumulatedResponses() {
        return this.accumulatedResponses;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final JsonElement getMetadata() {
        return this.metadata;
    }

    public final boolean getOptional() {
        return this.optional;
    }

    public final List<FeedbackOption> getOptions() {
        return this.options;
    }

    public final String getResourceIdentifier() {
        return this.resourceIdentifier;
    }

    public final Integer getShow() {
        return this.show;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.identifier.hashCode() * 31, 31, this.resourceIdentifier);
        String str = this.text;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtext;
        int iM2 = J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.options), 31, this.optional);
        JsonElement jsonElement = this.metadata;
        int iHashCode2 = (iM2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Integer num = this.show;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<FeedbackComponentContent> list = this.accumulatedResponses;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.identifier;
        String str2 = this.resourceIdentifier;
        String str3 = this.text;
        String str4 = this.subtext;
        List<FeedbackOption> list = this.options;
        boolean z2 = this.optional;
        JsonElement jsonElement = this.metadata;
        Integer num = this.show;
        List<FeedbackComponentContent> list2 = this.accumulatedResponses;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FeedbackWidget(identifier=", str, ", resourceIdentifier=", str2, ", text=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", subtext=", str4, ", options=");
        F$$ExternalSyntheticOutline3.m(sbM, list, ", optional=", z2, ", metadata=");
        sbM.append(jsonElement);
        sbM.append(", show=");
        sbM.append(num);
        sbM.append(", accumulatedResponses=");
        return D$$ExternalSyntheticOutline0.m(sbM, list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
