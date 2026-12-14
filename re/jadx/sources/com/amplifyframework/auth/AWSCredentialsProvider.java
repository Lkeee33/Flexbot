package com.amplifyframework.auth;

import androidx.exifinterface.media.ExifInterface;
import com.amplifyframework.auth.AWSCredentials;
import com.amplifyframework.core.Consumer;
import kotlin.Metadata;

/* JADX INFO: compiled from: AWSCredentialsProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003J$\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/auth/AWSCredentialsProvider;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amplifyframework/auth/AWSCredentials;", "", "fetchAWSCredentials", "", "onSuccess", "Lcom/amplifyframework/core/Consumer;", "onError", "Lcom/amplifyframework/auth/AuthException;", "aws-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AWSCredentialsProvider<T extends AWSCredentials> {
    void fetchAWSCredentials(Consumer<T> onSuccess, Consumer<AuthException> onError);
}
