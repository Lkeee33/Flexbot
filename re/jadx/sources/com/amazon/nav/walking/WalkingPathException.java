package com.amazon.nav.walking;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WalkingPathException.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/nav/walking/WalkingPathException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "errorCode", "", "<init>", "(Ljava/lang/String;I)V", "getErrorCode", "()I", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WalkingPathException extends RuntimeException {
    private final int errorCode;

    public WalkingPathException(String str, int i2) {
        super(str);
        this.errorCode = i2;
    }

    public /* synthetic */ WalkingPathException(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
