package com.benasher44.uuid;

import a.G$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: uuid.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class UuidKt {
    public static /* synthetic */ void Uuid$annotations() {
    }

    public static final byte[] getBytes(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<this>");
        byte[] bArrArray = ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public static final int getVariant(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<this>");
        return uuid.variant();
    }

    public static final int getVersion(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<this>");
        return uuid.version();
    }

    private static final long segmentToLong(String str, int i2, int i3) {
        long j2;
        long j3 = 0;
        do {
            if (str.charAt(i2) != '-') {
                j3 *= (long) 16;
                char cCharAt = str.charAt(i2);
                if (cCharAt != '0') {
                    if (cCharAt == '1') {
                        j2 = 1;
                    } else if (cCharAt == '2') {
                        j2 = 2;
                    } else if (cCharAt == '3') {
                        j2 = 3;
                    } else if (cCharAt == '4') {
                        j2 = 4;
                    } else if (cCharAt == '5') {
                        j2 = 5;
                    } else if (cCharAt == '6') {
                        j2 = 6;
                    } else if (cCharAt == '7') {
                        j2 = 7;
                    } else if (cCharAt == '8') {
                        j2 = 8;
                    } else if (cCharAt == '9') {
                        j2 = 9;
                    } else if (cCharAt == 'a' || cCharAt == 'A') {
                        j2 = 10;
                    } else if (cCharAt == 'b' || cCharAt == 'B') {
                        j2 = 11;
                    } else if (cCharAt == 'c' || cCharAt == 'C') {
                        j2 = 12;
                    } else if (cCharAt == 'd' || cCharAt == 'D') {
                        j2 = 13;
                    } else if (cCharAt == 'e' || cCharAt == 'E') {
                        j2 = 14;
                    } else {
                        if (cCharAt != 'f' && cCharAt != 'F') {
                            StringBuilder sb = new StringBuilder("Invalid UUID string, encountered non-hexadecimal digit `");
                            sb.append(str.charAt(i2));
                            sb.append("` at index ");
                            sb.append(i2);
                            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(sb, " in: ", str));
                        }
                        j2 = 15;
                    }
                    j3 += j2;
                }
            } else if (i2 != 8 && i2 != 13 && i2 != 18 && i2 != 23) {
                throw new IllegalArgumentException(GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(i2, "Invalid UUID string, encountered dash at index ", " but it can occur only at 8, 13, 18, or 23: ", str).toString());
            }
            i2++;
        } while (i2 < i3);
        return j3;
    }

    public static final UUID uuid4() {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return uuidRandomUUID;
    }

    public static final UUID uuidFrom(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (string.length() == 36) {
            return new UUID(segmentToLong(string, 0, 19), segmentToLong(string, 19, 36));
        }
        throw new IllegalArgumentException("Invalid UUID string, expected exactly 36 characters but got " + string.length() + ": " + string);
    }

    public static final UUID uuidOf(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length == 16) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
            return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
        }
        throw new IllegalArgumentException(("Invalid UUID bytes. Expected 16 bytes; found " + bytes.length).toString());
    }
}
