package aws.sdk.kotlin.runtime.config.imds;

import java.io.Closeable;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ImdsClient.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface InstanceMetadataProvider extends Closeable {
    Object get(String str, Continuation<? super String> continuation);
}
