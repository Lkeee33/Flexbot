package com.amplifyframework.predictions.aws.request;

import androidx.annotation.NonNull;
import com.amplifyframework.predictions.models.LanguageType;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class AWSTranslateRequest {
    private final LanguageType sourceLanguage;
    private final LanguageType targetLanguage;
    private final String text;

    public AWSTranslateRequest(@NonNull String str, @NonNull LanguageType languageType, @NonNull LanguageType languageType2) {
        Objects.requireNonNull(str);
        this.text = str;
        Objects.requireNonNull(languageType);
        this.sourceLanguage = languageType;
        Objects.requireNonNull(languageType2);
        this.targetLanguage = languageType2;
    }

    @NonNull
    public LanguageType getSourceLanguage() {
        return this.sourceLanguage;
    }

    @NonNull
    public LanguageType getTargetLanguage() {
        return this.targetLanguage;
    }

    @NonNull
    public String getText() {
        return this.text;
    }
}
