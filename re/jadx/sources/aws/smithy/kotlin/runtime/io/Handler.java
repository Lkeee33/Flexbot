package aws.smithy.kotlin.runtime.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Handler<Request, Response> {
    Object call(Object obj, ContinuationImpl continuationImpl);
}
