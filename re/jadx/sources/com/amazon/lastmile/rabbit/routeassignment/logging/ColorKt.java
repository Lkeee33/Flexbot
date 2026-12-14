package com.amazon.lastmile.rabbit.routeassignment.logging;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\f\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\f"}, d2 = {"colored", "", "color", "Lcom/amazon/lastmile/rabbit/routeassignment/logging/Color;", "cyan", "red", "green", "yellow", "white", "black", "blue", "magenta", "route-assignment-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ColorKt {
    public static final String black(String str) {
        return colored(str, Color.Black);
    }

    public static final String blue(String str) {
        return colored(str, Color.Blue);
    }

    public static final String colored(String str, Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return Exif$$ExternalSyntheticOutline0.m(color.getCode(), str, Color.Reset.getCode());
    }

    public static final String cyan(String str) {
        return colored(str, Color.Cyan);
    }

    public static final String green(String str) {
        return colored(str, Color.Green);
    }

    public static final String magenta(String str) {
        return colored(str, Color.Magenta);
    }

    public static final String red(String str) {
        return colored(str, Color.Red);
    }

    public static final String white(String str) {
        return colored(str, Color.White);
    }

    public static final String yellow(String str) {
        return colored(str, Color.Yellow);
    }
}
