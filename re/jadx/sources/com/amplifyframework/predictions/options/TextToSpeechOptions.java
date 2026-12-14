package com.amplifyframework.predictions.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.predictions.models.VoiceType;

/* JADX INFO: loaded from: classes18.dex */
public final class TextToSpeechOptions {
    private final VoiceType voiceType;

    public static final class Builder {
        private VoiceType voiceType;

        @NonNull
        public TextToSpeechOptions build() {
            return new TextToSpeechOptions(this, 0);
        }

        public VoiceType getVoiceType() {
            return this.voiceType;
        }

        @NonNull
        public Builder voiceType(@Nullable VoiceType voiceType) {
            this.voiceType = voiceType;
            return this;
        }
    }

    private TextToSpeechOptions(Builder builder) {
        this.voiceType = builder.getVoiceType();
    }

    public /* synthetic */ TextToSpeechOptions(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static TextToSpeechOptions defaults() {
        return new TextToSpeechOptions(builder());
    }

    @Nullable
    public VoiceType getVoiceType() {
        return this.voiceType;
    }
}
