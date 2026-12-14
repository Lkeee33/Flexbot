package com.amazon.rabbit.android.texttranslation.data.analytics;

import kotlin.Metadata;

/* JADX INFO: compiled from: TextTranslationClientMetrics.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TextTranslationClientMetrics;", "", "<init>", "()V", "TRANSLATION_MESSAGE_BUS_REQUESTED", "", "DELIVERY_HINTS_TRANSLATION_EXCEPTION", "TRANSLATION_MESSAGE_BUS_SUCCESS", "DELIVERY_HINTS_TRANSLATION_LOOKUP", "TRANSLATION_MESSAGE_BUS_ERROR", "NOTES_TRANSLATION_TOGGLE", "DELIVERY_HINTS_NOTE", "NOTE_DISPLAY_TYPE_TRANSLATED", "NOTE_DISPLAY_TYPE_ORIGINAL", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextTranslationClientMetrics {
    public static final String DELIVERY_HINTS_NOTE = "delivery_hints_note";
    public static final String DELIVERY_HINTS_TRANSLATION_EXCEPTION = "DeliveryHintsTranslationException";
    public static final String DELIVERY_HINTS_TRANSLATION_LOOKUP = "DeliveryHintsTranslationLookup";
    public static final TextTranslationClientMetrics INSTANCE = new TextTranslationClientMetrics();
    public static final String NOTES_TRANSLATION_TOGGLE = "notes_translation_toggle";
    public static final String NOTE_DISPLAY_TYPE_ORIGINAL = "original";
    public static final String NOTE_DISPLAY_TYPE_TRANSLATED = "translated";
    public static final String TRANSLATION_MESSAGE_BUS_ERROR = "TranslationMessageBusError";
    public static final String TRANSLATION_MESSAGE_BUS_REQUESTED = "TranslationMessageBusRequested";
    public static final String TRANSLATION_MESSAGE_BUS_SUCCESS = "TranslationMessageBusSuccess";

    private TextTranslationClientMetrics() {
    }
}
