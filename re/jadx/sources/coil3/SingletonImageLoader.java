package coil3;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingletonImageLoader.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0003R\u0013\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00138\u0002X\u0082\u0004¨\u0006\u0016"}, d2 = {"Lcoil3/SingletonImageLoader;", "", "<init>", "()V", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lcoil3/ImageLoader;", "get", "(Landroid/content/Context;)Lcoil3/ImageLoader;", "Lcoil3/SingletonImageLoader$Factory;", "factory", "", "setSafe", "(Lcoil3/SingletonImageLoader$Factory;)V", "imageLoader", "setUnsafe", "(Lcoil3/ImageLoader;)V", AttestationMetricValue.FLOW_RESET, "Lkotlinx/atomicfu/AtomicRef;", TypedValues.Custom.S_REFERENCE, "Factory", "coil_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingletonImageLoader {
    public static final SingletonImageLoader INSTANCE = new SingletonImageLoader();
    private static final /* synthetic */ AtomicReference reference = new AtomicReference(null);

    /* JADX INFO: compiled from: SingletonImageLoader.kt */
    public interface Factory {
        ImageLoader newImageLoader(Context context);
    }

    private SingletonImageLoader() {
    }

    @JvmStatic
    public static final ImageLoader get(Context context) {
        ImageLoader imageLoader;
        INSTANCE.getClass();
        AtomicReference atomicReference = reference;
        Object obj = atomicReference.get();
        ImageLoader imageLoader2 = obj instanceof ImageLoader ? (ImageLoader) obj : null;
        if (imageLoader2 != null) {
            return imageLoader2;
        }
        ImageLoader imageLoaderNewImageLoader = null;
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof ImageLoader) {
                imageLoader = imageLoaderNewImageLoader;
                imageLoaderNewImageLoader = (ImageLoader) obj2;
            } else {
                if (imageLoaderNewImageLoader == null) {
                    Factory factory = obj2 instanceof Factory ? (Factory) obj2 : null;
                    if (factory == null || (imageLoaderNewImageLoader = factory.newImageLoader(context)) == null) {
                        Factory factoryApplicationImageLoaderFactory = SingletonImageLoader_androidKt.applicationImageLoaderFactory(context);
                        imageLoaderNewImageLoader = factoryApplicationImageLoaderFactory != null ? factoryApplicationImageLoaderFactory.newImageLoader(context) : SingletonImageLoaderKt.DefaultSingletonImageLoaderFactory.newImageLoader(context);
                    }
                }
                imageLoader = imageLoaderNewImageLoader;
            }
            if (atomicReference.compareAndSet(obj2, imageLoaderNewImageLoader)) {
                Intrinsics.checkNotNull(imageLoaderNewImageLoader, "null cannot be cast to non-null type coil3.ImageLoader");
                return imageLoaderNewImageLoader;
            }
            imageLoaderNewImageLoader = imageLoader;
        }
    }

    @JvmStatic
    public static final void reset() {
        INSTANCE.getClass();
        reference.set(null);
    }

    @JvmStatic
    public static final void setSafe(Factory factory) {
        SingletonImageLoader singletonImageLoader = INSTANCE;
        singletonImageLoader.getClass();
        AtomicReference atomicReference = reference;
        Object obj = atomicReference.get();
        if (obj instanceof ImageLoader) {
            if (SingletonImageLoaderKt.isDefault((ImageLoader) obj)) {
                throw new IllegalStateException("The singleton image loader has already been created. This indicates that 'setSafe' is being called after the first 'get' call. Ensure that 'setSafe' is called before any Coil API usages (e.g. `load`, `AsyncImage`, `rememberAsyncImagePainter`, etc.).");
            }
        } else {
            singletonImageLoader.getClass();
            atomicReference.compareAndSet(obj, factory);
        }
    }

    @JvmStatic
    public static final void setUnsafe(ImageLoader imageLoader) {
        INSTANCE.getClass();
        reference.set(imageLoader);
    }

    @JvmStatic
    public static final void setUnsafe(Factory factory) {
        INSTANCE.getClass();
        reference.set(factory);
    }
}
