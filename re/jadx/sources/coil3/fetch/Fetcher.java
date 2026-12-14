package coil3.fetch;

import coil3.ImageLoader;
import coil3.request.Options;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Fetcher.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Fetcher {

    /* JADX INFO: compiled from: Fetcher.kt */
    public interface Factory<T> {
        Fetcher create(T t2, Options options, ImageLoader imageLoader);
    }

    Object fetch(Continuation<? super FetchResult> continuation);
}
