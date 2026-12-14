package aws.smithy.kotlin.runtime.http.auth;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: HttpSigner.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpSigner {
    Object sign(SignHttpRequest signHttpRequest, Continuation<? super Unit> continuation);
}
