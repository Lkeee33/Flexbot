package org.jetbrains.kotlinx.multik.api;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: Multik.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lorg/jetbrains/kotlinx/multik/api/Multik;", "", "<init>", "()V", "", "", "Lorg/jetbrains/kotlinx/multik/api/EngineType;", "_engines", "Ljava/util/Map;", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Multik {
    public static final Multik INSTANCE = new Multik();
    private static final Map<String, EngineType> _engines = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(TakePhotoTaskHandlerContractKt.DEFAULT, DefaultEngineType.INSTANCE), TuplesKt.to("KOTLIN", KEEngineType.INSTANCE), TuplesKt.to("NATIVE", NativeEngineType.INSTANCE));

    private Multik() {
    }
}
