package org.jetbrains.compose.resources;

import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.vector.xmldom.Element;
import org.jetbrains.compose.resources.vector.xmldom.ElementImpl;
import org.xml.sax.InputSource;

/* JADX INFO: compiled from: ImageResources.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ImageResources_jvmAndAndroidKt {
    public static final Element toXmlElement(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        org.w3c.dom.Element documentElement = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(bArr))).getDocumentElement();
        Intrinsics.checkNotNullExpressionValue(documentElement, "getDocumentElement(...)");
        return new ElementImpl(documentElement);
    }
}
