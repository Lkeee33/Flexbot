package com.amazon.maps.engagement.model.contextualfeedback;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextualFeedbackResponseMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/engagement/model/contextualfeedback/TextInputResponseMetadata;", "", "optionId", "", "inputText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOptionId", "()Ljava/lang/String;", "getInputText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextInputResponseMetadata {

    @SerializedName("inputText")
    private final String inputText;

    @SerializedName("optionId")
    private final String optionId;

    /* JADX WARN: Multi-variable type inference failed */
    public TextInputResponseMetadata() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public TextInputResponseMetadata(String str, String str2) {
        this.optionId = str;
        this.inputText = str2;
    }

    public /* synthetic */ TextInputResponseMetadata(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ TextInputResponseMetadata copy$default(TextInputResponseMetadata textInputResponseMetadata, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textInputResponseMetadata.optionId;
        }
        if ((i2 & 2) != 0) {
            str2 = textInputResponseMetadata.inputText;
        }
        return textInputResponseMetadata.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOptionId() {
        return this.optionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInputText() {
        return this.inputText;
    }

    public final TextInputResponseMetadata copy(String optionId, String inputText) {
        return new TextInputResponseMetadata(optionId, inputText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputResponseMetadata)) {
            return false;
        }
        TextInputResponseMetadata textInputResponseMetadata = (TextInputResponseMetadata) other;
        return Intrinsics.areEqual(this.optionId, textInputResponseMetadata.optionId) && Intrinsics.areEqual(this.inputText, textInputResponseMetadata.inputText);
    }

    public final String getInputText() {
        return this.inputText;
    }

    public final String getOptionId() {
        return this.optionId;
    }

    public int hashCode() {
        String str = this.optionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.inputText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("TextInputResponseMetadata(optionId=", this.optionId, ", inputText=", this.inputText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
