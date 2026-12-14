package com.amplifyframework.predictions.aws.request;

import androidx.annotation.NonNull;
import com.amplifyframework.predictions.aws.models.AWSVoiceType;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class AWSPollyRequest {
    private final String text;
    private final AWSVoiceType voiceType;

    public AWSPollyRequest(@NonNull String str, @NonNull AWSVoiceType aWSVoiceType) {
        Objects.requireNonNull(str);
        this.text = str;
        Objects.requireNonNull(aWSVoiceType);
        this.voiceType = aWSVoiceType;
    }

    @NonNull
    public String getText() {
        return this.text;
    }

    @NonNull
    public AWSVoiceType getVoiceType() {
        return this.voiceType;
    }
}
