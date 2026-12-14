package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.collections.ValuesMapBuilder;
import aws.smithy.kotlin.runtime.collections.ValuesMapKt;
import aws.smithy.kotlin.runtime.util.CanDeepCopy;
import com.facebook.common.util.UriUtil;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Headers.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Laws/smithy/kotlin/runtime/http/HeadersBuilder;", "Laws/smithy/kotlin/runtime/collections/ValuesMapBuilder;", "", "Laws/smithy/kotlin/runtime/util/CanDeepCopy;", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HeadersBuilder extends ValuesMapBuilder<String> implements CanDeepCopy<HeadersBuilder> {
    public HeadersBuilder() {
        super(true);
    }

    public final HeadersImpl build() {
        Map<String, List<T>> values = this.values;
        Intrinsics.checkNotNullParameter(values, "values");
        return new HeadersImpl(true, values);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // aws.smithy.kotlin.runtime.util.CanDeepCopy
    public final HeadersBuilder deepCopy() {
        Map mapDeepCopy = ValuesMapKt.deepCopy(this.values);
        HeadersBuilder headersBuilder = new HeadersBuilder();
        headersBuilder.values.putAll((Map<? extends String, ? extends List<T>>) mapDeepCopy);
        return headersBuilder;
    }

    public final String toString() {
        return "HeadersBuilder " + this.values.entrySet() + ' ';
    }
}
