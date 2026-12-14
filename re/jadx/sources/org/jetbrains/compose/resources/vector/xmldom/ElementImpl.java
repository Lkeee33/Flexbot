package org.jetbrains.compose.resources.vector.xmldom;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElementImpl.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
public final class ElementImpl extends NodeImpl implements Element {
    public static final int $stable = 8;
    public final org.w3c.dom.Element element;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementImpl(org.w3c.dom.Element element) {
        super(element);
        Intrinsics.checkNotNullParameter(element, "element");
        this.element = element;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Element
    public final String getAttribute() {
        Intrinsics.checkNotNullParameter("name", "name");
        String attribute = this.element.getAttribute("name");
        Intrinsics.checkNotNullExpressionValue(attribute, "getAttribute(...)");
        return attribute;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Element
    public final String getAttributeNS(String nameSpaceURI, String localName) {
        Intrinsics.checkNotNullParameter(nameSpaceURI, "nameSpaceURI");
        Intrinsics.checkNotNullParameter(localName, "localName");
        String attributeNS = this.element.getAttributeNS(nameSpaceURI, localName);
        Intrinsics.checkNotNullExpressionValue(attributeNS, "getAttributeNS(...)");
        return attributeNS;
    }
}
