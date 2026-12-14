package com.amazon.camel.droid.fragmentation;

import com.amazon.camel.droid.fragmentation.exceptions.FragmentationException;
import com.amazon.camel.droid.serializers.readers.model.Payload;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public interface IFrade {
    Payload parsePayload(byte[] bArr) throws FragmentationException;

    List<byte[]> payloadGenerator(byte[] bArr, int i2, Integer num) throws FragmentationException;
}
