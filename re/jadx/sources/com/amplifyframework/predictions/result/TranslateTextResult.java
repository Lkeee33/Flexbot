package com.amplifyframework.predictions.result;

import androidx.annotation.NonNull;
import com.amplifyframework.predictions.models.LanguageType;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class TranslateTextResult {
    private final LanguageType targetLanguage;
    private final String translatedText;

    public static final class Builder {
        private LanguageType targetLanguage;
        private String translatedText;

        @NonNull
        public TranslateTextResult build() {
            return new TranslateTextResult(this, 0);
        }

        @NonNull
        public LanguageType getTargetLanguage() {
            LanguageType languageType = this.targetLanguage;
            Objects.requireNonNull(languageType);
            return languageType;
        }

        @NonNull
        public String getTranslatedText() {
            String str = this.translatedText;
            Objects.requireNonNull(str);
            return str;
        }

        @NonNull
        public Builder targetLanguage(@NonNull LanguageType languageType) {
            Objects.requireNonNull(languageType);
            this.targetLanguage = languageType;
            return this;
        }

        @NonNull
        public Builder translatedText(@NonNull String str) {
            Objects.requireNonNull(str);
            this.translatedText = str;
            return this;
        }
    }

    private TranslateTextResult(Builder builder) {
        this.translatedText = builder.getTranslatedText();
        this.targetLanguage = builder.getTargetLanguage();
    }

    public /* synthetic */ TranslateTextResult(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public LanguageType getTargetLanguage() {
        return this.targetLanguage;
    }

    @NonNull
    public String getTranslatedText() {
        return this.translatedText;
    }
}
