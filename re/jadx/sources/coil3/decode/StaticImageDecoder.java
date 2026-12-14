package coil3.decode;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Size;
import androidx.annotation.RequiresApi;
import coil3.ImageLoader;
import coil3.Image_androidKt;
import coil3.fetch.SourceFetchResult;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.request.Options;
import coil3.size.Precision;
import coil3.util.BitmapsKt;
import coil3.util.IntPair;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes22.dex */
@RequiresApi(29)
public final class StaticImageDecoder implements Decoder {
    public final AutoCloseable closeable;
    public final Options options;
    public final Semaphore parallelismLock;
    public final ImageDecoder.Source source;

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/StaticImageDecoder$Factory;", "Lcoil3/decode/Decoder$Factory;", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements Decoder.Factory {
        public final Semaphore parallelismLock;

        public Factory() {
            this(SemaphoreKt.Semaphore$default(4, 0, 2, null));
        }

        public Factory(Semaphore semaphore) {
            this.parallelismLock = semaphore;
        }

        @Override // coil3.decode.Decoder.Factory
        public final Decoder create(SourceFetchResult sourceFetchResult, Options options, ImageLoader imageLoader) {
            ImageDecoder.Source imageDecoderSourceOrNull;
            Bitmap.Config bitmapConfig = ImageRequests_androidKt.getBitmapConfig(options);
            if ((bitmapConfig == Bitmap.Config.ARGB_8888 || bitmapConfig == Bitmap.Config.HARDWARE) && (imageDecoderSourceOrNull = StaticImageDecoderKt.toImageDecoderSourceOrNull(sourceFetchResult.source, options, false)) != null) {
                return new StaticImageDecoder(imageDecoderSourceOrNull, sourceFetchResult.source, options, this.parallelismLock);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: coil3.decode.StaticImageDecoder$decode$1, reason: invalid class name */
    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @DebugMetadata(c = "coil3.decode.StaticImageDecoder", f = "StaticImageDecoder.kt", i = {0}, l = {168}, m = "decode", n = {"$this$withPermit$iv"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Semaphore L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StaticImageDecoder.this.decode(this);
        }
    }

    public StaticImageDecoder(ImageDecoder.Source source, AutoCloseable autoCloseable, Options options, Semaphore semaphore) {
        this.source = source;
        this.closeable = autoCloseable;
        this.options = options;
        this.parallelismLock = semaphore;
    }

    public static final void access$configureImageDecoderProperties(StaticImageDecoder staticImageDecoder, ImageDecoder imageDecoder) {
        staticImageDecoder.getClass();
        imageDecoder.setOnPartialImageListener(new StaticImageDecoder$$ExternalSyntheticLambda0());
        Options options = staticImageDecoder.options;
        imageDecoder.setAllocator(BitmapsKt.isHardware(ImageRequests_androidKt.getBitmapConfig(options)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!ImageRequests_androidKt.getAllowRgb565(options) ? 1 : 0);
        if (ImageRequests_androidKt.getColorSpace(options) != null) {
            imageDecoder.setTargetColorSpace(ImageRequests_androidKt.getColorSpace(options));
        }
        imageDecoder.setUnpremultipliedRequired(!ImageRequests_androidKt.getPremultipliedAlpha(options));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureImageDecoderProperties$lambda$3(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.decode.Decoder
    public final Object decode(Continuation<? super DecodeResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Semaphore semaphore;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1((ContinuationImpl) continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1((ContinuationImpl) continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Semaphore semaphore2 = this.parallelismLock;
            anonymousClass1.L$0 = semaphore2;
            anonymousClass1.label = 1;
            if (semaphore2.acquire(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            semaphore = semaphore2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            semaphore = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            AutoCloseable autoCloseable = this.closeable;
            try {
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                DecodeResult decodeResult = new DecodeResult(Image_androidKt.asImage$default(ImageDecoder.decodeBitmap(this.source, new ImageDecoder.OnHeaderDecodedListener() { // from class: coil3.decode.StaticImageDecoder$decode$lambda$2$lambda$1$$inlined$decodeBitmap$1
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        Size size = imageInfo.getSize();
                        int width = size.getWidth();
                        int height = size.getHeight();
                        StaticImageDecoder staticImageDecoder = this.this$0;
                        long jM10554computeDstSizesEdh43o = DecodeUtils.m10554computeDstSizesEdh43o(width, height, staticImageDecoder.options.size, staticImageDecoder.options.scale, ImageRequestsKt.getMaxBitmapSize(staticImageDecoder.options));
                        int iM10604getFirstimpl = IntPair.m10604getFirstimpl(jM10554computeDstSizesEdh43o);
                        int iM10605getSecondimpl = IntPair.m10605getSecondimpl(jM10554computeDstSizesEdh43o);
                        if (width > 0 && height > 0 && (width != iM10604getFirstimpl || height != iM10605getSecondimpl)) {
                            double dComputeSizeMultiplier = DecodeUtils.computeSizeMultiplier(width, height, iM10604getFirstimpl, iM10605getSecondimpl, staticImageDecoder.options.scale);
                            boolean z2 = dComputeSizeMultiplier < 1.0d;
                            ref$BooleanRef.element = z2;
                            if (z2 || staticImageDecoder.options.precision == Precision.EXACT) {
                                imageDecoder.setTargetSize(MathKt__MathJVMKt.roundToInt(((double) width) * dComputeSizeMultiplier), MathKt__MathJVMKt.roundToInt(dComputeSizeMultiplier * ((double) height)));
                            }
                        }
                        StaticImageDecoder.access$configureImageDecoderProperties(staticImageDecoder, imageDecoder);
                    }
                }), false, 1, null), ref$BooleanRef.element);
                AutoCloseableKt.closeFinally(autoCloseable, null);
                semaphore.release();
                return decodeResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            semaphore.release();
            throw th3;
        }
    }
}
