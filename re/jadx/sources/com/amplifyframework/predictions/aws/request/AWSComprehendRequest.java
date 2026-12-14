package com.amplifyframework.predictions.aws.request;

import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class AWSComprehendRequest {
    private final String text;

    public AWSComprehendRequest(@NonNull String str) {
        Objects.requireNonNull(str);
        this.text = str;
    }

    @NonNull
    public String getText() {
        return this.text;
    }
}
