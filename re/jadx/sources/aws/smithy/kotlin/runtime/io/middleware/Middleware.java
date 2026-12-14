package aws.smithy.kotlin.runtime.io.middleware;

import aws.smithy.kotlin.runtime.io.Handler;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Middleware.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Middleware<Request, Response> {
    Object handle(Object obj, Handler handler, ContinuationImpl continuationImpl);
}
