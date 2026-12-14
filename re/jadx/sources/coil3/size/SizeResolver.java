package coil3.size;

import coil3.RealImageLoader$execute$3;
import kotlin.Metadata;

/* JADX INFO: compiled from: SizeResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SizeResolver {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final SizeResolver ORIGINAL = SizeResolverKt.SizeResolver(Size.ORIGINAL);

    /* JADX INFO: compiled from: SizeResolver.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"}, d2 = {"Lcoil3/size/SizeResolver$Companion;", "", "<init>", "()V", "ORIGINAL", "Lcoil3/size/SizeResolver;", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    Object size(RealImageLoader$execute$3 realImageLoader$execute$3);
}
