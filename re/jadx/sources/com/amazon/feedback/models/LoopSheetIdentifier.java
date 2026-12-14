package com.amazon.feedback.models;

import com.amazon.maps.engagement.model.contextualfeedback.QuestionIdConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FeedbackDataModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/feedback/models/LoopSheetIdentifier;", "", "sheetName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSheetName", "()Ljava/lang/String;", "PARENT_LIST_SHEET", "ACCESS_SHEET", "HOURS_SHEET", "HOURS_WITH_PREVIEW_MEDIA_SHEET", "DELIVERY_INSTRUCTION_CONTEXT_SHEET", "DELIVERY_INSTRUCTION_FEEDBACK_SHEET", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LoopSheetIdentifier {
    PARENT_LIST_SHEET(QuestionIdConstants.PARENT_LIST_QUESTION_ID),
    ACCESS_SHEET(QuestionIdConstants.ACCESS_QUESTION_ID),
    HOURS_SHEET(QuestionIdConstants.HOURS_QUESTION_ID),
    HOURS_WITH_PREVIEW_MEDIA_SHEET("hoursWithPreviewMediaSheet"),
    DELIVERY_INSTRUCTION_CONTEXT_SHEET("deliveryInstructionContextSheet"),
    DELIVERY_INSTRUCTION_FEEDBACK_SHEET(QuestionIdConstants.DELIVERY_INSTRUCTIONS_QUESTION_ID);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String sheetName;

    LoopSheetIdentifier(String str) {
        this.sheetName = str;
    }

    public static EnumEntries<LoopSheetIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final String getSheetName() {
        return this.sheetName;
    }
}
