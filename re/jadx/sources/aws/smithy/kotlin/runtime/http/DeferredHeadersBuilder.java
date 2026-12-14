package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.collections.ValuesMapBuilder;
import aws.smithy.kotlin.runtime.collections.ValuesMapKt;
import aws.smithy.kotlin.runtime.util.CanDeepCopy;
import com.facebook.common.util.UriUtil;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: DeferredHeaders.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Laws/smithy/kotlin/runtime/http/DeferredHeadersBuilder;", "Laws/smithy/kotlin/runtime/collections/ValuesMapBuilder;", "Lkotlinx/coroutines/Deferred;", "", "Laws/smithy/kotlin/runtime/util/CanDeepCopy;", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeferredHeadersBuilder extends ValuesMapBuilder<Deferred<? extends String>> implements CanDeepCopy<DeferredHeadersBuilder> {
    public DeferredHeadersBuilder() {
        super(true);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // aws.smithy.kotlin.runtime.util.CanDeepCopy
    public final DeferredHeadersBuilder deepCopy() {
        Map mapDeepCopy = ValuesMapKt.deepCopy(this.values);
        DeferredHeadersBuilder deferredHeadersBuilder = new DeferredHeadersBuilder();
        deferredHeadersBuilder.values.putAll((Map<? extends String, ? extends List<T>>) mapDeepCopy);
        return deferredHeadersBuilder;
    }
}
