package com.bugsnag.android;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.security.DigestOutputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.StringCompanionObject;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: compiled from: Deliverable.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface Deliverable {

    /* JADX INFO: compiled from: Deliverable.kt */
    public static final class DefaultImpls {
        public static String getIntegrityToken(Deliverable deliverable) {
            try {
                Result.Companion companion = Result.Companion;
                MessageDigest messageDigest = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);
                StringBuilder sb = new StringBuilder("sha1 ");
                DigestOutputStream digestOutputStream = new DigestOutputStream(new NullOutputStream(), messageDigest);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(digestOutputStream, 8192);
                    try {
                        bufferedOutputStream.write(deliverable.toByteArray());
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                        for (byte b2 : messageDigest.digest()) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                            sb.append(str);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(digestOutputStream, null);
                        return sb.toString();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(digestOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                Result.Companion companion2 = Result.Companion;
                if (Result.m21541exceptionOrNullimpl(Result.m21538constructorimpl(ResultKt.createFailure(th5))) != null) {
                    return null;
                }
                throw new KotlinNothingValueException();
            }
        }
    }

    byte[] toByteArray() throws IOException;
}
