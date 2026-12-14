package com.amazon.lastmile.mobile.network;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: AddressSerializers.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b \u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H$J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH$J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/network/RegexAddressSerializer;", "Lcom/amazon/lastmile/mobile/network/AddressSerializer;", MetricsConfigurationConstants.SIZE_KEY, "", "regex", "", "separator", "", "<init>", "(ILjava/lang/String;Ljava/lang/CharSequence;)V", "Lkotlin/text/Regex;", "toByte", "", "string", "toString", "byte", "isValid", "", "bytes", "", "toBytes", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RegexAddressSerializer implements AddressSerializer {
    private final Regex regex;
    private final CharSequence separator;
    private final int size;

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.network.RegexAddressSerializer$toString$1, reason: invalid class name */
    /* JADX INFO: compiled from: AddressSerializers.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Byte, String> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RegexAddressSerializer.class, "toString", "toString(B)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Byte b2) {
            return invoke(b2.byteValue());
        }

        public final String invoke(byte b2) {
            return ((RegexAddressSerializer) this.receiver).toString(b2);
        }
    }

    public RegexAddressSerializer(int i2, String regex, CharSequence separator) {
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(separator, "separator");
        this.size = i2;
        this.separator = separator;
        this.regex = new Regex(regex);
    }

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public boolean isValid(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.size == bytes.length;
    }

    public abstract byte toByte(String string);

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public byte[] toBytes(Iterator<String> address) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (!address.hasNext()) {
            throw new IllegalArgumentException("Missing address part");
        }
        String next = address.next();
        MatchResult matchResultMatchEntire = this.regex.matchEntire(next);
        if (matchResultMatchEntire == null) {
            throw new IllegalArgumentException("Invalid address part: ".concat(next).toString());
        }
        List<String> groupValues = matchResultMatchEntire.getGroupValues();
        int size = groupValues.size() - 1;
        byte[] bArr = new byte[size];
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            bArr[i2] = toByte(groupValues.get(i3));
            i2 = i3;
        }
        return bArr;
    }

    public abstract String toString(byte b2);

    @Override // com.amazon.lastmile.mobile.network.AddressSerializer
    public String toString(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return ArraysKt___ArraysKt.joinToString$default(bytes, this.separator, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new AnonymousClass1(this), 30, (Object) null);
    }
}
