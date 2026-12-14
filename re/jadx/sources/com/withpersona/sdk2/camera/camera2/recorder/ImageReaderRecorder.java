package com.withpersona.sdk2.camera.camera2.recorder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.HandlerThread;
import com.withpersona.sdk2.inquiry.shared.files.SdkFilesManager;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: ImageReaderRecorder.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ImageReaderRecorder {
    public static final Companion Companion = new Companion(0);
    private static final int I_FRAME_INTERVAL_SECONDS = 1;
    private static final int MAX_PENDING_SAMPLE_BYTES = 3145728;
    private static final long STOP_TIMEOUT_MS = 2000;
    private static final String VIDEO_MIME_TYPE = "video/avc";
    public final int bitrate;
    public final ImageReaderRecorder$codecCallback$1 codecCallback;
    public RecordingSession currentRecordingSession;
    public final int fps;
    public final int height;
    public final Object lock;
    public final int orientationHint;
    public final boolean recordAudio;
    public final SdkFilesManager sdkFilesManager;
    public final int width;

    /* JADX INFO: compiled from: ImageReaderRecorder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/camera/camera2/recorder/ImageReaderRecorder$Companion;", "", "<init>", "()V", "VIDEO_MIME_TYPE", "", "I_FRAME_INTERVAL_SECONDS", "", "STOP_TIMEOUT_MS", "", "MAX_PENDING_SAMPLE_BYTES", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: ImageReaderRecorder.kt */
    public static final class ImageReaderRecorderException extends RuntimeException {
    }

    /* JADX INFO: compiled from: ImageReaderRecorder.kt */
    public static final class PendingSample {
        public final byte[] data;
        public final int flags;
        public final long presentationTimeUs;
        public final int track;

        public PendingSample(int i2, int i3, long j2, byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.track = i2;
            this.data = data;
            this.presentationTimeUs = j2;
            this.flags = i3;
        }
    }

    /* JADX INFO: compiled from: ImageReaderRecorder.kt */
    public static final class RecordingSession {
        public final AudioEncoder audioEncoder;
        public int audioTrack;
        public final HandlerThread codecThread;
        public final CountDownLatch endOfStreamLatch;
        public boolean endOfStreamQueued;
        public ImageReaderRecorderException error;
        public long firstTimestampNs;
        public final ArrayDeque<Integer> freeInputBuffers;
        public boolean hasEncodedFrame;
        public long lastPresentationTimeUs;
        public final MediaMuxer muxer;
        public boolean muxerStarted;
        public final File outputFile;
        public final ArrayList pendingSamples;
        public final long startTime;
        public boolean stopCalled;
        public final MediaCodec videoCodec;
        public int videoTrack;

        public RecordingSession(File outputFile, MediaCodec videoCodec, AudioEncoder audioEncoder, MediaMuxer muxer, HandlerThread codecThread, CountDownLatch endOfStreamLatch, long j2) {
            ArrayDeque<Integer> freeInputBuffers = new ArrayDeque<>();
            ArrayList pendingSamples = new ArrayList();
            Intrinsics.checkNotNullParameter(outputFile, "outputFile");
            Intrinsics.checkNotNullParameter(videoCodec, "videoCodec");
            Intrinsics.checkNotNullParameter(muxer, "muxer");
            Intrinsics.checkNotNullParameter(codecThread, "codecThread");
            Intrinsics.checkNotNullParameter(endOfStreamLatch, "endOfStreamLatch");
            Intrinsics.checkNotNullParameter(freeInputBuffers, "freeInputBuffers");
            Intrinsics.checkNotNullParameter(pendingSamples, "pendingSamples");
            this.outputFile = outputFile;
            this.videoCodec = videoCodec;
            this.audioEncoder = audioEncoder;
            this.muxer = muxer;
            this.codecThread = codecThread;
            this.endOfStreamLatch = endOfStreamLatch;
            this.startTime = j2;
            this.freeInputBuffers = freeInputBuffers;
            this.stopCalled = false;
            this.endOfStreamQueued = false;
            this.error = null;
            this.firstTimestampNs = Long.MIN_VALUE;
            this.lastPresentationTimeUs = Long.MIN_VALUE;
            this.videoTrack = -1;
            this.audioTrack = -1;
            this.muxerStarted = false;
            this.pendingSamples = pendingSamples;
            this.hasEncodedFrame = false;
        }

        public final void onError(String message, Exception e2) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(e2, "e");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(e2, "e");
            this.error = new ImageReaderRecorderException(message, e2);
            AudioEncoder audioEncoder = this.audioEncoder;
            if (audioEncoder != null) {
                audioEncoder.stopRequested = true;
            }
        }
    }

    /* JADX INFO: compiled from: ImageReaderRecorder.kt */
    public static final class VideoRecordingResult {
        public final Throwable audioError;
        public final List<File> files;
        public final long startTime;
        public final Throwable videoError;

        public VideoRecordingResult(List files, Throwable th, RuntimeException runtimeException, long j2) {
            Intrinsics.checkNotNullParameter(files, "files");
            this.files = files;
            this.videoError = th;
            this.audioError = runtimeException;
            this.startTime = j2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.withpersona.sdk2.camera.camera2.recorder.ImageReaderRecorder$codecCallback$1] */
    public ImageReaderRecorder(int i2, int i3, int i4, int i5, int i6, boolean z2, SdkFilesManager sdkFilesManager) {
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.width = i2;
        this.height = i3;
        this.fps = i4;
        this.bitrate = i5;
        this.orientationHint = i6;
        this.recordAudio = z2;
        this.sdkFilesManager = sdkFilesManager;
        this.lock = new Object();
        this.codecCallback = new MediaCodec.Callback() { // from class: com.withpersona.sdk2.camera.camera2.recorder.ImageReaderRecorder$codecCallback$1
            @Override // android.media.MediaCodec.Callback
            public final void onError(MediaCodec codec, MediaCodec.CodecException e2) {
                Intrinsics.checkNotNullParameter(codec, "codec");
                Intrinsics.checkNotNullParameter(e2, "e");
                Object obj = this.this$0.lock;
                ImageReaderRecorder imageReaderRecorder = this.this$0;
                synchronized (obj) {
                    ImageReaderRecorder.RecordingSession recordingSession = imageReaderRecorder.currentRecordingSession;
                    if (recordingSession == null) {
                        return;
                    }
                    if (recordingSession.videoCodec != codec) {
                        return;
                    }
                    recordingSession.onError("MediaCodec errored.", e2);
                    Unit unit = Unit.INSTANCE;
                }
            }

            @Override // android.media.MediaCodec.Callback
            public final void onInputBufferAvailable(MediaCodec mediaCodec, int i7) {
                Intrinsics.checkNotNullParameter(mediaCodec, "mediaCodec");
                Object obj = this.this$0.lock;
                ImageReaderRecorder imageReaderRecorder = this.this$0;
                synchronized (obj) {
                    try {
                        ImageReaderRecorder.RecordingSession recordingSession = imageReaderRecorder.currentRecordingSession;
                        if (recordingSession == null) {
                            return;
                        }
                        if (mediaCodec == recordingSession.videoCodec && !recordingSession.endOfStreamQueued) {
                            if (recordingSession.stopCalled) {
                                imageReaderRecorder.queueEndOfStreamBuffer(mediaCodec, i7);
                            } else {
                                recordingSession.freeInputBuffers.addLast(Integer.valueOf(i7));
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // android.media.MediaCodec.Callback
            public final void onOutputBufferAvailable(MediaCodec codec, int i7, MediaCodec.BufferInfo bufferInfo) {
                Intrinsics.checkNotNullParameter(codec, "codec");
                Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
                Object obj = this.this$0.lock;
                ImageReaderRecorder imageReaderRecorder = this.this$0;
                synchronized (obj) {
                    try {
                        ImageReaderRecorder.RecordingSession recordingSession = imageReaderRecorder.currentRecordingSession;
                        if (recordingSession == null) {
                            return;
                        }
                        MediaCodec mediaCodec = recordingSession.videoCodec;
                        if (mediaCodec != codec) {
                            return;
                        }
                        try {
                            boolean z3 = (bufferInfo.flags & 2) == 0;
                            if (bufferInfo.size > 0 && z3) {
                                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i7);
                                if (outputBuffer == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                outputBuffer.position(bufferInfo.offset);
                                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                imageReaderRecorder.writeEncodedSample(recordingSession.videoTrack, outputBuffer, bufferInfo);
                            }
                            mediaCodec.releaseOutputBuffer(i7, false);
                            if ((bufferInfo.flags & 4) != 0) {
                                recordingSession.endOfStreamLatch.countDown();
                            }
                        } catch (Exception e2) {
                            recordingSession.onError("onOutputBufferAvailable", e2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // android.media.MediaCodec.Callback
            public final void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
                Intrinsics.checkNotNullParameter(codec, "codec");
                Intrinsics.checkNotNullParameter(format, "format");
                Object obj = this.this$0.lock;
                ImageReaderRecorder imageReaderRecorder = this.this$0;
                synchronized (obj) {
                    try {
                        ImageReaderRecorder.RecordingSession recordingSession = imageReaderRecorder.currentRecordingSession;
                        if (recordingSession == null) {
                            return;
                        }
                        if (recordingSession.videoCodec != codec) {
                            return;
                        }
                        try {
                            if (recordingSession.videoTrack != -1) {
                                throw new IllegalStateException("Video encoder output format changed more than once.");
                            }
                            recordingSession.videoTrack = recordingSession.muxer.addTrack(format);
                            imageReaderRecorder.maybeStartMuxer();
                            Unit unit = Unit.INSTANCE;
                        } catch (Exception e2) {
                            recordingSession.onError("Error setting up video track", e2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start_d1pmJ48$lambda$9$lambda$1(ImageReaderRecorder imageReaderRecorder, MediaFormat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        synchronized (imageReaderRecorder.lock) {
            try {
                RecordingSession recordingSession = imageReaderRecorder.currentRecordingSession;
                if (recordingSession != null) {
                    MediaMuxer mediaMuxer = recordingSession.muxer;
                    try {
                        if (recordingSession.audioTrack != -1) {
                            throw new IllegalStateException("Audio encoder output format changed more than once.");
                        }
                        recordingSession.audioTrack = mediaMuxer.addTrack(it);
                        imageReaderRecorder.maybeStartMuxer();
                    } catch (Exception e2) {
                        recordingSession.onError("Error setting up audio track.", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start_d1pmJ48$lambda$9$lambda$2(ImageReaderRecorder imageReaderRecorder, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
        synchronized (imageReaderRecorder.lock) {
            RecordingSession recordingSession = imageReaderRecorder.currentRecordingSession;
            if (recordingSession != null) {
                try {
                    imageReaderRecorder.writeEncodedSample(recordingSession.audioTrack, byteBuffer, bufferInfo);
                } catch (Exception e2) {
                    recordingSession.onError("Error writing audio data to track", e2);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start_d1pmJ48$lambda$9$lambda$4(ImageReaderRecorder imageReaderRecorder, CountDownLatch countDownLatch) {
        synchronized (imageReaderRecorder.lock) {
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    public final void maybeStartMuxer() {
        synchronized (this.lock) {
            try {
                RecordingSession recordingSession = this.currentRecordingSession;
                if (recordingSession == null) {
                    return;
                }
                MediaMuxer mediaMuxer = recordingSession.muxer;
                if (!recordingSession.muxerStarted && recordingSession.videoTrack != -1 && (recordingSession.audioEncoder == null || recordingSession.audioTrack != -1)) {
                    mediaMuxer.start();
                    recordingSession.muxerStarted = true;
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    for (PendingSample pendingSample : recordingSession.pendingSamples) {
                        bufferInfo.set(0, pendingSample.data.length, pendingSample.presentationTimeUs, pendingSample.flags);
                        mediaMuxer.writeSampleData(pendingSample.track, ByteBuffer.wrap(pendingSample.data), bufferInfo);
                        if (pendingSample.track == recordingSession.videoTrack) {
                            recordingSession.hasEncodedFrame = true;
                        }
                    }
                    recordingSession.pendingSamples.clear();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void queueEndOfStreamBuffer(MediaCodec mediaCodec, int i2) {
        synchronized (this.lock) {
            RecordingSession recordingSession = this.currentRecordingSession;
            if (recordingSession == null) {
                return;
            }
            try {
                mediaCodec.queueInputBuffer(i2, 0, 0, RangesKt___RangesKt.coerceAtLeast(recordingSession.lastPresentationTimeUs + 1, 0L), 4);
                recordingSession.endOfStreamQueued = true;
            } catch (Exception e2) {
                recordingSession.onError("Failed to queue end-of-stream input buffer.", e2);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final File release(boolean z2) {
        Object objM21538constructorimpl;
        synchronized (this.lock) {
            try {
                RecordingSession recordingSession = this.currentRecordingSession;
                File file = null;
                if (recordingSession == null) {
                    return null;
                }
                this.currentRecordingSession = null;
                File file2 = recordingSession.outputFile;
                MediaCodec mediaCodec = recordingSession.videoCodec;
                MediaMuxer mediaMuxer = recordingSession.muxer;
                try {
                    Result.Companion companion = Result.Companion;
                    mediaCodec.stop();
                    Result.m21538constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m21538constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    mediaCodec.release();
                    Result.m21538constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    Result.m21538constructorimpl(ResultKt.createFailure(th2));
                }
                try {
                    mediaMuxer.stop();
                    objM21538constructorimpl = Result.m21538constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th3));
                }
                boolean zM21545isSuccessimpl = Result.m21545isSuccessimpl(objM21538constructorimpl);
                try {
                    mediaMuxer.release();
                    Result.m21538constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion5 = Result.Companion;
                    Result.m21538constructorimpl(ResultKt.createFailure(th4));
                }
                recordingSession.codecThread.quitSafely();
                AudioEncoder audioEncoder = recordingSession.audioEncoder;
                if (audioEncoder != null) {
                    audioEncoder.thread.interrupt();
                    audioEncoder.releaseResources();
                }
                while (recordingSession.endOfStreamLatch.getCount() > 0) {
                    recordingSession.endOfStreamLatch.countDown();
                }
                if (z2 || !zM21545isSuccessimpl) {
                    file2.delete();
                } else {
                    file = file2;
                }
                return file;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final void writeEncodedSample(int i2, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.lock) {
            RecordingSession recordingSession = this.currentRecordingSession;
            if (recordingSession == null) {
                return;
            }
            MediaMuxer mediaMuxer = recordingSession.muxer;
            if (i2 < 0) {
                return;
            }
            if (recordingSession.muxerStarted) {
                mediaMuxer.writeSampleData(i2, byteBuffer, bufferInfo);
                if (i2 == recordingSession.videoTrack) {
                    recordingSession.hasEncodedFrame = true;
                }
                return;
            }
            Iterator it = recordingSession.pendingSamples.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += ((PendingSample) it.next()).data.length;
            }
            int i3 = bufferInfo.size;
            if (length + i3 > MAX_PENDING_SAMPLE_BYTES) {
                recordingSession.onError("muxer failed to start before sample buffer saturated", new RuntimeException());
                return;
            }
            byte[] bArr = new byte[i3];
            byteBuffer.get(bArr);
            recordingSession.pendingSamples.add(new PendingSample(i2, bufferInfo.flags, bufferInfo.presentationTimeUs, bArr));
        }
    }
}
