package com.amplifyframework.auth;

import aws.smithy.kotlin.runtime.auth.awscredentials.CredentialsProvider;
import aws.smithy.kotlin.runtime.collections.Attributes;
import com.amplifyframework.annotations.InternalApiWarning;
import com.amplifyframework.core.Consumer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AuthCredentialsProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0010\u0010\t\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/auth/AuthCredentialsProvider;", "Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;", "getIdentityId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccessToken", "", "onResult", "Lcom/amplifyframework/core/Consumer;", "onFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "aws-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalApiWarning
public interface AuthCredentialsProvider extends CredentialsProvider {
    void getAccessToken(Consumer<String> onResult, Consumer<Exception> onFailure);

    Object getIdentityId(Continuation<? super String> continuation);

    @Override // aws.smithy.kotlin.runtime.identity.IdentityProvider
    /* synthetic */ Object resolve(Attributes attributes, Continuation continuation);
}
