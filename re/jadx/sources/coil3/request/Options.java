package coil3.request;

import android.content.Context;
import coil3.Extras;
import coil3.size.Precision;
import coil3.size.Scale;
import coil3.size.Size;
import kotlin.jvm.internal.Intrinsics;
import okio.FileSystem;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Options {
    public final Context context;
    public final String diskCacheKey;
    public final CachePolicy diskCachePolicy;
    public final Extras extras;
    public final FileSystem fileSystem;
    public final CachePolicy memoryCachePolicy;
    public final CachePolicy networkCachePolicy;
    public final Precision precision;
    public final Scale scale;
    public final Size size;

    public Options(Context context, Size size, Scale scale, Precision precision, String str, FileSystem fileSystem, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Extras extras) {
        this.context = context;
        this.size = size;
        this.scale = scale;
        this.precision = precision;
        this.diskCacheKey = str;
        this.fileSystem = fileSystem;
        this.memoryCachePolicy = cachePolicy;
        this.diskCachePolicy = cachePolicy2;
        this.networkCachePolicy = cachePolicy3;
        this.extras = extras;
    }

    public static Options copy$default(Options options, Context context, Size size, Scale scale, Precision precision, String str, FileSystem fileSystem, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, Extras extras, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = options.context;
        }
        if ((i2 & 2) != 0) {
            size = options.size;
        }
        if ((i2 & 4) != 0) {
            scale = options.scale;
        }
        if ((i2 & 8) != 0) {
            precision = options.precision;
        }
        if ((i2 & 16) != 0) {
            str = options.diskCacheKey;
        }
        if ((i2 & 32) != 0) {
            fileSystem = options.fileSystem;
        }
        if ((i2 & 64) != 0) {
            cachePolicy = options.memoryCachePolicy;
        }
        if ((i2 & 128) != 0) {
            cachePolicy2 = options.diskCachePolicy;
        }
        if ((i2 & 256) != 0) {
            cachePolicy3 = options.networkCachePolicy;
        }
        if ((i2 & 512) != 0) {
            extras = options.extras;
        }
        Extras extras2 = extras;
        options.getClass();
        CachePolicy cachePolicy4 = cachePolicy2;
        FileSystem fileSystem2 = fileSystem;
        CachePolicy cachePolicy5 = cachePolicy3;
        CachePolicy cachePolicy6 = cachePolicy;
        String str2 = str;
        Scale scale2 = scale;
        return new Options(context, size, scale2, precision, str2, fileSystem2, cachePolicy6, cachePolicy4, cachePolicy5, extras2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Options)) {
            return false;
        }
        Options options = (Options) obj;
        return Intrinsics.areEqual(this.context, options.context) && Intrinsics.areEqual(this.size, options.size) && this.scale == options.scale && this.precision == options.precision && Intrinsics.areEqual(this.diskCacheKey, options.diskCacheKey) && Intrinsics.areEqual(this.fileSystem, options.fileSystem) && this.memoryCachePolicy == options.memoryCachePolicy && this.diskCachePolicy == options.diskCachePolicy && this.networkCachePolicy == options.networkCachePolicy && Intrinsics.areEqual(this.extras, options.extras);
    }

    public final int hashCode() {
        int iHashCode = (this.precision.hashCode() + ((this.scale.hashCode() + ((this.size.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.diskCacheKey;
        return this.extras.data.hashCode() + ((this.networkCachePolicy.hashCode() + ((this.diskCachePolicy.hashCode() + ((this.memoryCachePolicy.hashCode() + ((this.fileSystem.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.context + ", size=" + this.size + ", scale=" + this.scale + ", precision=" + this.precision + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", extras=" + this.extras + ')';
    }
}
