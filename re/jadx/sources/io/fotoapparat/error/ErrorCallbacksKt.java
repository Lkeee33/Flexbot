package io.fotoapparat.error;

import android.os.Looper;
import io.fotoapparat.exception.camera.CameraException;
import io.fotoapparat.hardware.ExecutorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorCallbacks.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ErrorCallbacksKt {
    public static final Function1<CameraException, Unit> onMainThread(final Function1<? super CameraException, Unit> receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return new Function1<CameraException, Unit>() { // from class: io.fotoapparat.error.ErrorCallbacksKt.onMainThread.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(CameraException cameraException) {
                final CameraException cameraException2 = cameraException;
                Intrinsics.checkParameterIsNotNull(cameraException2, "cameraException");
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    receiver$0.invoke(cameraException2);
                } else {
                    ExecutorKt.executeMainThread(new Function0<Unit>() { // from class: io.fotoapparat.error.ErrorCallbacksKt.onMainThread.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            receiver$0.invoke(cameraException2);
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        };
    }
}
