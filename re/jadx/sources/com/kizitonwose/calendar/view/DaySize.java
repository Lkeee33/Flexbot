package com.kizitonwose.calendar.view;

import kotlin.Metadata;

/* JADX INFO: compiled from: DaySize.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/kizitonwose/calendar/view/DaySize;", "", "(Ljava/lang/String;I)V", "parentDecidesHeight", "", "getParentDecidesHeight$view_release", "()Z", "parentDecidesWidth", "getParentDecidesWidth$view_release", "Square", "Rectangle", "SeventhWidth", "FreeForm", "view_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum DaySize {
    Square,
    Rectangle,
    SeventhWidth,
    FreeForm;

    public final boolean getParentDecidesHeight$view_release() {
        return this == Rectangle;
    }

    public final boolean getParentDecidesWidth$view_release() {
        return this == Square || this == SeventhWidth || this == Rectangle;
    }
}
