package com.amazon.rabbit.smartpackage.qr;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrPayloadPaginator.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/QrCodePayload;", "", "content", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@JvmInline
public final class QrCodePayload {
    private final String content;

    private /* synthetic */ QrCodePayload(String str) {
        this.content = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ QrCodePayload m19577boximpl(String str) {
        return new QrCodePayload(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m19578constructorimpl(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return content;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m19579equalsimpl(String str, Object obj) {
        return (obj instanceof QrCodePayload) && Intrinsics.areEqual(str, ((QrCodePayload) obj).m19583unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m19580equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m19581hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m19582toStringimpl(String str) {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("QrCodePayload(content=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public boolean equals(Object obj) {
        return m19579equalsimpl(this.content, obj);
    }

    public final String getContent() {
        return this.content;
    }

    public int hashCode() {
        return m19581hashCodeimpl(this.content);
    }

    public String toString() {
        return m19582toStringimpl(this.content);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m19583unboximpl() {
        return this.content;
    }
}
