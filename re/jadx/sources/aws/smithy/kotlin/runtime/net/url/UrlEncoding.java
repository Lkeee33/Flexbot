package aws.smithy.kotlin.runtime.net.url;

import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UrlEncoding.kt */
/* JADX INFO: loaded from: classes22.dex */
public abstract class UrlEncoding {
    private static final UrlEncoding All;
    public static final Companion Companion;
    private static final Set<UrlEncoding> entries;
    public final int mask;

    /* JADX INFO: compiled from: UrlEncoding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/net/url/UrlEncoding$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: UrlEncoding.kt */
    public static final class Composite extends UrlEncoding {
    }

    /* JADX INFO: compiled from: UrlEncoding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/net/url/UrlEncoding$Fragment;", "Laws/smithy/kotlin/runtime/net/url/UrlEncoding;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Fragment extends UrlEncoding {
        public static final Fragment INSTANCE = new Fragment();

        private Fragment() {
            super(4);
        }

        @Override // aws.smithy.kotlin.runtime.net.url.UrlEncoding
        public final String toString() {
            return "Fragment";
        }
    }

    /* JADX INFO: compiled from: UrlEncoding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/net/url/UrlEncoding$Path;", "Laws/smithy/kotlin/runtime/net/url/UrlEncoding;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Path extends UrlEncoding {
        public static final Path INSTANCE = new Path();

        private Path() {
            super(1);
        }

        @Override // aws.smithy.kotlin.runtime.net.url.UrlEncoding
        public final String toString() {
            return "Path";
        }
    }

    /* JADX INFO: compiled from: UrlEncoding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/net/url/UrlEncoding$QueryParameters;", "Laws/smithy/kotlin/runtime/net/url/UrlEncoding;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QueryParameters extends UrlEncoding {
        public static final QueryParameters INSTANCE = new QueryParameters();

        private QueryParameters() {
            super(2);
        }

        @Override // aws.smithy.kotlin.runtime.net.url.UrlEncoding
        public final String toString() {
            return "QueryParameters";
        }
    }

    static {
        int i2 = 0;
        Companion = new Companion(i2);
        Set<UrlEncoding> of = SetsKt__SetsKt.setOf((Object[]) new UrlEncoding[]{Path.INSTANCE, QueryParameters.INSTANCE, Fragment.INSTANCE});
        entries = of;
        Iterator<T> it = of.iterator();
        while (it.hasNext()) {
            i2 += ((UrlEncoding) it.next()).mask;
        }
        All = new Composite(i2);
    }

    public UrlEncoding(int i2) {
        this.mask = i2;
    }

    public final boolean contains(UrlEncoding item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return (this.mask & item.mask) != 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof UrlEncoding) {
            return this.mask == ((UrlEncoding) obj).mask;
        }
        return false;
    }

    public final int hashCode() {
        return this.mask;
    }

    public String toString() {
        Set<UrlEncoding> set = entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (contains((UrlEncoding) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, SmartPackageBuildingMatcherImpl.PIPE_DELIMITER, null, null, 0, null, null, 62, null);
    }
}
