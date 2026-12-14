package com.amazon.rabbit.android.data.pcs.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class ConversationMetadata {
    private static final int CLASS_NAME_HASH_CODE = internalHashCodeCompute("com.amazon.rabbit.android.data.pcs.model.ConversationMetadata");
    private Boolean isPublished;
    private String reasonCode;

    private static int internalHashCodeCompute(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ConversationMetadata)) {
            return false;
        }
        ConversationMetadata conversationMetadata = (ConversationMetadata) obj;
        return Objects.equals(getIsPublished(), conversationMetadata.getIsPublished()) && Objects.equals(getReasonCode(), conversationMetadata.getReasonCode());
    }

    public Boolean getIsPublished() {
        return this.isPublished;
    }

    public String getReasonCode() {
        return this.reasonCode;
    }

    public int hashCode() {
        return internalHashCodeCompute(Integer.valueOf(CLASS_NAME_HASH_CODE), getIsPublished(), getReasonCode());
    }

    public void setIsPublished(Boolean bool) {
        this.isPublished = bool;
    }

    public void setReasonCode(String str) {
        this.reasonCode = str;
    }

    public String toString() {
        return "ConversationMetadata(isPublished=" + String.valueOf(this.isPublished) + ", reasonCode" + String.valueOf(this.reasonCode) + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
