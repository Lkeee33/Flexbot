package coil3.key;

import coil3.Uri;
import coil3.request.Options;
import coil3.util.Utils_androidKt;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AndroidResourceUriKeyer.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/key/AndroidResourceUriKeyer;", "Lcoil3/key/Keyer;", "Lcoil3/Uri;", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidResourceUriKeyer implements Keyer<Uri> {
    @Override // coil3.key.Keyer
    public final String key(Uri uri, Options options) {
        Uri uri2 = uri;
        if (!Intrinsics.areEqual(uri2.scheme, UriUtil.QUALIFIED_RESOURCE_SCHEME)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri2);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(Utils_androidKt.getNightMode(options.context.getResources().getConfiguration()));
        return sb.toString();
    }
}
