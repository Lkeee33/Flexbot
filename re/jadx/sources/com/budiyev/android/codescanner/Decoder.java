package com.budiyev.android.codescanner;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.lastmile.mobile.network.barcode.discovery.DiscoveryRenderer;
import com.amazon.lastmile.mobile.network.barcode.discovery.DiscoveryRenderer$$ExternalSyntheticLambda0;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import java.util.EnumMap;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public final class Decoder {
    public volatile DecodeCallback mCallback;
    public final DecoderThread mDecoderThread;
    public final EnumMap mHints;
    public final MultiFormatReader mReader;
    public volatile State mState;
    public final StateListener mStateListener;
    public volatile DecodeTask mTask;
    public final Object mTaskLock = new Object();

    public final class DecoderThread extends Thread {
        public DecoderThread() {
            super("cs-decoder");
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0035 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0005 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            DecodeTask decodeTask;
            Result resultDecode;
            DecodeCallback decodeCallback;
            Process.setThreadPriority(10);
            while (true) {
                Decoder.access$000(Decoder.this, State.IDLE);
                while (true) {
                    try {
                        synchronized (Decoder.this.mTaskLock) {
                            try {
                                decodeTask = Decoder.this.mTask;
                                if (decodeTask != null) {
                                    break;
                                }
                                try {
                                    Decoder.this.mTaskLock.wait();
                                } catch (InterruptedException unused) {
                                    Decoder.access$000(Decoder.this, State.STOPPED);
                                    return;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        Decoder.access$000(Decoder.this, State.DECODING);
                        resultDecode = decodeTask.decode(Decoder.this.mReader);
                        if (resultDecode != null) {
                            Decoder.this.mTask = null;
                            if (!Decoder.access$000(Decoder.this, State.DECODED) && (decodeCallback = Decoder.this.mCallback) != null) {
                                DiscoveryRenderer$$ExternalSyntheticLambda0 discoveryRenderer$$ExternalSyntheticLambda0 = (DiscoveryRenderer$$ExternalSyntheticLambda0) decodeCallback;
                                DiscoveryRenderer.renderModel$lambda$0(discoveryRenderer$$ExternalSyntheticLambda0.f$0, discoveryRenderer$$ExternalSyntheticLambda0.f$1, resultDecode);
                            }
                        }
                    } catch (ReaderException unused2) {
                    }
                }
                Decoder.this.mTask = null;
                Decoder.access$000(Decoder.this, State.DECODING);
                resultDecode = decodeTask.decode(Decoder.this.mReader);
                if (resultDecode != null) {
                    Decoder.this.mTask = null;
                    if (!Decoder.access$000(Decoder.this, State.DECODED)) {
                    }
                }
            }
        }
    }

    public enum State {
        INITIALIZED,
        IDLE,
        DECODING,
        DECODED,
        STOPPED
    }

    public interface StateListener {
    }

    public Decoder(@NonNull CodeScanner.DecoderStateListener decoderStateListener, @NonNull List list, @Nullable DecodeCallback decodeCallback) {
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        this.mReader = multiFormatReader;
        this.mDecoderThread = new DecoderThread();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        this.mHints = enumMap;
        enumMap.put(DecodeHintType.POSSIBLE_FORMATS, list);
        multiFormatReader.setHints(enumMap);
        this.mCallback = decodeCallback;
        this.mStateListener = decoderStateListener;
        this.mState = State.INITIALIZED;
    }

    public static boolean access$000(Decoder decoder, State state) {
        decoder.mState = state;
        CodeScanner codeScanner = CodeScanner.this;
        if (state == State.DECODED) {
            ScanMode scanMode = codeScanner.mScanMode;
            if (scanMode == ScanMode.PREVIEW) {
                return false;
            }
            if (scanMode == ScanMode.SINGLE) {
                codeScanner.mStoppingPreview = true;
                codeScanner.mMainThreadHandler.post(codeScanner.mStopPreviewTask);
            }
        }
        return true;
    }
}
