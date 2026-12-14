package io.fotoapparat.view;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Preview.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lio/fotoapparat/view/Preview;", "", "()V", "Surface", "Texture", "Lio/fotoapparat/view/Preview$Texture;", "Lio/fotoapparat/view/Preview$Surface;", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
public abstract class Preview {

    /* JADX INFO: compiled from: Preview.kt */
    public static final class Surface extends Preview {
        public final SurfaceHolder surfaceHolder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Surface(SurfaceHolder surfaceHolder) {
            super(0);
            Intrinsics.checkParameterIsNotNull(surfaceHolder, "surfaceHolder");
            this.surfaceHolder = surfaceHolder;
        }

        public static Surface copy$default(Surface surface, SurfaceHolder surfaceHolder, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                surfaceHolder = surface.surfaceHolder;
            }
            surface.getClass();
            Intrinsics.checkParameterIsNotNull(surfaceHolder, "surfaceHolder");
            return new Surface(surfaceHolder);
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Surface) && Intrinsics.areEqual(this.surfaceHolder, ((Surface) obj).surfaceHolder);
            }
            return true;
        }

        public final int hashCode() {
            SurfaceHolder surfaceHolder = this.surfaceHolder;
            if (surfaceHolder != null) {
                return surfaceHolder.hashCode();
            }
            return 0;
        }

        public final String toString() {
            return "Surface(surfaceHolder=" + this.surfaceHolder + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Preview.kt */
    public static final class Texture extends Preview {
        public final SurfaceTexture surfaceTexture;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Texture(SurfaceTexture surfaceTexture) {
            super(0);
            Intrinsics.checkParameterIsNotNull(surfaceTexture, "surfaceTexture");
            this.surfaceTexture = surfaceTexture;
        }

        public static Texture copy$default(Texture texture, SurfaceTexture surfaceTexture, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                surfaceTexture = texture.surfaceTexture;
            }
            texture.getClass();
            Intrinsics.checkParameterIsNotNull(surfaceTexture, "surfaceTexture");
            return new Texture(surfaceTexture);
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Texture) && Intrinsics.areEqual(this.surfaceTexture, ((Texture) obj).surfaceTexture);
            }
            return true;
        }

        public final int hashCode() {
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            if (surfaceTexture != null) {
                return surfaceTexture.hashCode();
            }
            return 0;
        }

        public final String toString() {
            return "Texture(surfaceTexture=" + this.surfaceTexture + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private Preview() {
    }

    public /* synthetic */ Preview(int i2) {
        this();
    }
}
