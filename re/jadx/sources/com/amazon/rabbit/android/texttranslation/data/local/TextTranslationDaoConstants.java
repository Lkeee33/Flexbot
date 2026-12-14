package com.amazon.rabbit.android.texttranslation.data.local;

import kotlin.Metadata;

/* JADX INFO: compiled from: TextTranslationDaoConstants.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/local/TextTranslationDaoConstants;", "", "<init>", "()V", "TEXT_TRANSLATION_TABLE", "", "COL_TEXT_TRANSLATION_ID", "COL_TEXT_RAW", "COL_TEXT_TRANSLATED", "COL_FIRST_READ_TRACKED", "COL_REQUEST_TIMESTAMP", "COL_RESPONSE_TIMESTAMP", "COL_STATUS", "COL_REQUEST_TYPE", "COL_ENTITY_ID", "TEXT_TRANSLATION_COLUMNS", "", "getTEXT_TRANSLATION_COLUMNS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextTranslationDaoConstants {
    public static final String COL_STATUS = "status";
    public static final String COL_TEXT_TRANSLATION_ID = "_id";
    public static final String TEXT_TRANSLATION_TABLE = "text_translation";
    public static final TextTranslationDaoConstants INSTANCE = new TextTranslationDaoConstants();
    public static final String COL_TEXT_RAW = "text_raw";
    public static final String COL_TEXT_TRANSLATED = "text_translated";
    public static final String COL_FIRST_READ_TRACKED = "first_read_tracked";
    public static final String COL_REQUEST_TIMESTAMP = "requested_at";
    public static final String COL_RESPONSE_TIMESTAMP = "completed_at";
    public static final String COL_REQUEST_TYPE = "request_type";
    public static final String COL_ENTITY_ID = "entity_id";
    private static final String[] TEXT_TRANSLATION_COLUMNS = {"_id", COL_TEXT_RAW, COL_TEXT_TRANSLATED, COL_FIRST_READ_TRACKED, COL_REQUEST_TIMESTAMP, COL_RESPONSE_TIMESTAMP, "status", COL_REQUEST_TYPE, COL_ENTITY_ID};

    private TextTranslationDaoConstants() {
    }

    public final String[] getTEXT_TRANSLATION_COLUMNS() {
        return TEXT_TRANSLATION_COLUMNS;
    }
}
