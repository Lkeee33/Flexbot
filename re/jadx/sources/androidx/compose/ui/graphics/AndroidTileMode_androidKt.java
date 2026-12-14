package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTileMode.android.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0002*\u00020\u0006¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"isSupported", "", "Landroidx/compose/ui/graphics/TileMode;", "isSupported-0vamqd0", "(I)Z", "toAndroidTileMode", "Landroid/graphics/Shader$TileMode;", "toAndroidTileMode-0vamqd0", "(I)Landroid/graphics/Shader$TileMode;", "toComposeTileMode", "(Landroid/graphics/Shader$TileMode;)I", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidTileMode_androidKt {

    /* JADX INFO: compiled from: AndroidTileMode.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-0vamqd0, reason: not valid java name */
    public static final boolean m6506isSupported0vamqd0(int i2) {
        return true;
    }

    /* JADX INFO: renamed from: toAndroidTileMode-0vamqd0, reason: not valid java name */
    public static final Shader.TileMode m6507toAndroidTileMode0vamqd0(int i2) {
        TileMode.Companion companion = TileMode.INSTANCE;
        if (TileMode.m6997equalsimpl0(i2, companion.m7001getClamp3opZhB0())) {
            return Shader.TileMode.CLAMP;
        }
        if (TileMode.m6997equalsimpl0(i2, companion.m7004getRepeated3opZhB0())) {
            return Shader.TileMode.REPEAT;
        }
        if (TileMode.m6997equalsimpl0(i2, companion.m7003getMirror3opZhB0())) {
            return Shader.TileMode.MIRROR;
        }
        return TileMode.m6997equalsimpl0(i2, companion.m7002getDecal3opZhB0()) ? TileModeVerificationHelper.INSTANCE.getFrameworkTileModeDecal() : Shader.TileMode.CLAMP;
    }

    public static final int toComposeTileMode(Shader.TileMode tileMode) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[tileMode.ordinal()];
        if (i2 == 1) {
            return TileMode.INSTANCE.m7001getClamp3opZhB0();
        }
        if (i2 == 2) {
            return TileMode.INSTANCE.m7003getMirror3opZhB0();
        }
        if (i2 != 3) {
            return tileMode == Shader.TileMode.DECAL ? TileModeVerificationHelper.INSTANCE.m7005getComposeTileModeDecal3opZhB0() : TileMode.INSTANCE.m7001getClamp3opZhB0();
        }
        return TileMode.INSTANCE.m7004getRepeated3opZhB0();
    }
}
