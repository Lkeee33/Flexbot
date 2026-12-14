package com.amazon.rabbit.issuecenter.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: SubmitResult.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"isNullOrSuccess", "", "Lcom/amazon/rabbit/issuecenter/model/SubmitResult;", "IssueCenter-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SubmitResultKt {
    public static final boolean isNullOrSuccess(SubmitResult submitResult) {
        if (submitResult != null) {
            return submitResult.getSuccess();
        }
        return true;
    }
}
