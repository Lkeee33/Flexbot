package com.amplifyframework.predictions.aws.options;

import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.auth.AWSCredentials;
import com.amplifyframework.auth.AWSCredentialsProvider;
import com.amplifyframework.predictions.options.FaceLivenessSessionOptions;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AWSFaceLivenessSessionOptions.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0019\b\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amplifyframework/predictions/aws/options/AWSFaceLivenessSessionOptions;", "Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions;", "credentialsProvider", "Lcom/amplifyframework/auth/AWSCredentialsProvider;", "Lcom/amplifyframework/auth/AWSCredentials;", "<init>", "(Lcom/amplifyframework/auth/AWSCredentialsProvider;)V", "getCredentialsProvider", "()Lcom/amplifyframework/auth/AWSCredentialsProvider;", "Companion", "Builder", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public class AWSFaceLivenessSessionOptions extends FaceLivenessSessionOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AWSCredentialsProvider<AWSCredentials> credentialsProvider;

    /* JADX INFO: compiled from: AWSFaceLivenessSessionOptions.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\b\u0010\n\u001a\u00020\u0000H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R.\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amplifyframework/predictions/aws/options/AWSFaceLivenessSessionOptions$Builder;", "Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$Builder;", "<init>", "()V", "value", "Lcom/amplifyframework/auth/AWSCredentialsProvider;", "Lcom/amplifyframework/auth/AWSCredentials;", "credentialsProvider", "getCredentialsProvider", "()Lcom/amplifyframework/auth/AWSCredentialsProvider;", "getThis", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amplifyframework/predictions/aws/options/AWSFaceLivenessSessionOptions;", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends FaceLivenessSessionOptions.Builder<Builder> {
        private AWSCredentialsProvider<? extends AWSCredentials> credentialsProvider;

        @Override // com.amplifyframework.predictions.options.FaceLivenessSessionOptions.Builder
        public AWSFaceLivenessSessionOptions build() {
            return new AWSFaceLivenessSessionOptions(this.credentialsProvider, null);
        }

        public final Builder credentialsProvider(AWSCredentialsProvider<? extends AWSCredentials> credentialsProvider) {
            Intrinsics.checkNotNullParameter(credentialsProvider, "credentialsProvider");
            this.credentialsProvider = credentialsProvider;
            return this;
        }

        public final AWSCredentialsProvider<AWSCredentials> getCredentialsProvider() {
            return this.credentialsProvider;
        }

        @Override // com.amplifyframework.predictions.options.FaceLivenessSessionOptions.Builder
        public Builder getThis() {
            return this;
        }
    }

    /* JADX INFO: compiled from: AWSFaceLivenessSessionOptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/aws/options/AWSFaceLivenessSessionOptions$Companion;", "", "<init>", "()V", "builder", "Lcom/amplifyframework/predictions/aws/options/AWSFaceLivenessSessionOptions$Builder;", "defaults", "Lcom/amplifyframework/predictions/aws/options/AWSFaceLivenessSessionOptions;", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public final AWSFaceLivenessSessionOptions defaults() {
            return builder().build();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AWSFaceLivenessSessionOptions(AWSCredentialsProvider<? extends AWSCredentials> aWSCredentialsProvider) {
        this.credentialsProvider = aWSCredentialsProvider;
    }

    public /* synthetic */ AWSFaceLivenessSessionOptions(AWSCredentialsProvider aWSCredentialsProvider, DefaultConstructorMarker defaultConstructorMarker) {
        this(aWSCredentialsProvider);
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    @JvmStatic
    public static final AWSFaceLivenessSessionOptions defaults() {
        return INSTANCE.defaults();
    }

    public final AWSCredentialsProvider<AWSCredentials> getCredentialsProvider() {
        return this.credentialsProvider;
    }
}
