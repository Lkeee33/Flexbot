package com.amplifyframework.ui.liveness.media;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amplifyframework.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessVideoEncoder.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B=\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\tH\u0016R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amplifyframework/ui/liveness/media/EncoderCallback;", "Landroid/media/MediaCodec$Callback;", "handleFrame", "Lkotlin/Function2;", "", "Landroid/media/MediaCodec$BufferInfo;", "", "onEncoderError", "Lkotlin/Function1;", "Landroid/media/MediaCodec$CodecException;", "logger", "Lcom/amplifyframework/logging/Logger;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lcom/amplifyframework/logging/Logger;)V", "onInputBufferAvailable", "codec", "Landroid/media/MediaCodec;", "index", "onOutputBufferAvailable", "info", "onOutputFormatChanged", "format", "Landroid/media/MediaFormat;", "onError", "e", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EncoderCallback extends MediaCodec.Callback {
    public static final int $stable = 8;
    private final Function2<Integer, MediaCodec.BufferInfo, Unit> handleFrame;
    private final Logger logger;
    private final Function1<MediaCodec.CodecException, Unit> onEncoderError;

    /* JADX WARN: Multi-variable type inference failed */
    public EncoderCallback(Function2<? super Integer, ? super MediaCodec.BufferInfo, Unit> handleFrame, Function1<? super MediaCodec.CodecException, Unit> onEncoderError, Logger logger) {
        Intrinsics.checkNotNullParameter(handleFrame, "handleFrame");
        Intrinsics.checkNotNullParameter(onEncoderError, "onEncoderError");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.handleFrame = handleFrame;
        this.onEncoderError = onEncoderError;
        this.logger = logger;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e2) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(e2, "e");
        if (e2.isTransient()) {
            this.logger.warn("Transient MediaCodec encoder error", e2);
        } else {
            this.logger.error("MediaCodec encoder error", e2);
            this.onEncoderError.invoke(e2);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int index) {
        Intrinsics.checkNotNullParameter(codec, "codec");
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec codec, int index, MediaCodec.BufferInfo info) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(info, "info");
        this.handleFrame.invoke(Integer.valueOf(index), info);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(format, "format");
    }
}
