package com.amplifyframework.predictions.aws.service;

import aws.smithy.kotlin.runtime.auth.awscredentials.CredentialsProvider;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresignedSynthesizeSpeechUrlOptions.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \f2\u00020\u0001:\u0002\f\rB\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/amplifyframework/predictions/aws/service/PresignedSynthesizeSpeechUrlOptions;", "", "credentialsProvider", "Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;", "expires", "", "<init>", "(Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;I)V", "getCredentialsProvider", "()Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;", "getExpires", "()I", "Companion", "Builder", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PresignedSynthesizeSpeechUrlOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_EXPIRATION_SECONDS = 900;
    private final CredentialsProvider credentialsProvider;
    private final int expires;

    /* JADX INFO: compiled from: PresignedSynthesizeSpeechUrlOptions.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/amplifyframework/predictions/aws/service/PresignedSynthesizeSpeechUrlOptions$Builder;", "", "<init>", "()V", "value", "Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;", "credentialsProvider", "getCredentialsProvider", "()Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;", "", "expires", "getExpires", "()I", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amplifyframework/predictions/aws/service/PresignedSynthesizeSpeechUrlOptions;", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        private CredentialsProvider credentialsProvider;
        private int expires = 900;

        public final PresignedSynthesizeSpeechUrlOptions build() {
            return new PresignedSynthesizeSpeechUrlOptions(this.credentialsProvider, this.expires, null);
        }

        public final Builder credentialsProvider(CredentialsProvider credentialsProvider) {
            Intrinsics.checkNotNullParameter(credentialsProvider, "credentialsProvider");
            this.credentialsProvider = credentialsProvider;
            return this;
        }

        public final Builder expires(int expires) {
            this.expires = expires;
            return this;
        }

        public final CredentialsProvider getCredentialsProvider() {
            return this.credentialsProvider;
        }

        public final int getExpires() {
            return this.expires;
        }
    }

    /* JADX INFO: compiled from: PresignedSynthesizeSpeechUrlOptions.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amplifyframework/predictions/aws/service/PresignedSynthesizeSpeechUrlOptions$Companion;", "", "<init>", "()V", "builder", "Lcom/amplifyframework/predictions/aws/service/PresignedSynthesizeSpeechUrlOptions$Builder;", "defaults", "Lcom/amplifyframework/predictions/aws/service/PresignedSynthesizeSpeechUrlOptions;", "DEFAULT_EXPIRATION_SECONDS", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Builder builder() {
            return new Builder();
        }

        @JvmStatic
        public final PresignedSynthesizeSpeechUrlOptions defaults() {
            return builder().build();
        }
    }

    private PresignedSynthesizeSpeechUrlOptions(CredentialsProvider credentialsProvider, int i2) {
        this.credentialsProvider = credentialsProvider;
        this.expires = i2;
    }

    public /* synthetic */ PresignedSynthesizeSpeechUrlOptions(CredentialsProvider credentialsProvider, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(credentialsProvider, i2);
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    @JvmStatic
    public static final PresignedSynthesizeSpeechUrlOptions defaults() {
        return INSTANCE.defaults();
    }

    public final CredentialsProvider getCredentialsProvider() {
        return this.credentialsProvider;
    }

    public final int getExpires() {
        return this.expires;
    }
}
