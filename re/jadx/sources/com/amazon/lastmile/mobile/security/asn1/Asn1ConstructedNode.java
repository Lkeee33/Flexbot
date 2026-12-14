package com.amazon.lastmile.mobile.security.asn1;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Asn1ConstructedNode.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0003R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/lastmile/mobile/security/asn1/Asn1ConstructedNode;", "Lcom/amazon/lastmile/mobile/security/asn1/Asn1Node;", "tag", "", "tagClass", "Lcom/amazon/lastmile/mobile/security/asn1/TagClass;", "children", "", "<init>", "(ILcom/amazon/lastmile/mobile/security/asn1/TagClass;Ljava/util/List;)V", "getTag", "()I", "getTagClass", "()Lcom/amazon/lastmile/mobile/security/asn1/TagClass;", "getChildren", "()Ljava/util/List;", "explicitNodeWith", "nodeWith", "nodeAt", "index", "explicitPrimitiveWith", "Lcom/amazon/lastmile/mobile/security/asn1/Asn1PrimitiveNode;", "primitiveWith", "primitiveAt", "explicitConstructedWith", "constructedWith", "constructedAt", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Asn1ConstructedNode implements Asn1Node {
    private final List<Asn1Node> children;
    private final int tag;
    private final TagClass tagClass;

    /* JADX WARN: Multi-variable type inference failed */
    public Asn1ConstructedNode(int i2, TagClass tagClass, List<? extends Asn1Node> children) {
        Intrinsics.checkNotNullParameter(tagClass, "tagClass");
        Intrinsics.checkNotNullParameter(children, "children");
        this.tag = i2;
        this.tagClass = tagClass;
        this.children = children;
    }

    private final Asn1Node explicitNodeWith(int tag) {
        Asn1ConstructedNode asn1ConstructedNodeConstructedWith = constructedWith(tag);
        if (asn1ConstructedNodeConstructedWith != null) {
            return asn1ConstructedNodeConstructedWith.nodeAt(0);
        }
        return null;
    }

    private final Asn1Node nodeAt(int index) {
        return (Asn1Node) CollectionsKt___CollectionsKt.getOrNull(this.children, index);
    }

    private final Asn1Node nodeWith(int tag) {
        Object next;
        Iterator<T> it = this.children.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((Asn1Node) next).getTag() == tag) {
                return (Asn1Node) next;
            }
        }
        next = null;
        return (Asn1Node) next;
    }

    public final Asn1ConstructedNode constructedAt(int index) {
        Asn1Node asn1NodeNodeAt = nodeAt(index);
        if (asn1NodeNodeAt instanceof Asn1ConstructedNode) {
            return (Asn1ConstructedNode) asn1NodeNodeAt;
        }
        return null;
    }

    public final Asn1ConstructedNode constructedWith(int tag) {
        Asn1Node asn1NodeNodeWith = nodeWith(tag);
        if (asn1NodeNodeWith instanceof Asn1ConstructedNode) {
            return (Asn1ConstructedNode) asn1NodeNodeWith;
        }
        return null;
    }

    public final Asn1ConstructedNode explicitConstructedWith(int tag) {
        Asn1Node asn1NodeExplicitNodeWith = explicitNodeWith(tag);
        if (asn1NodeExplicitNodeWith instanceof Asn1ConstructedNode) {
            return (Asn1ConstructedNode) asn1NodeExplicitNodeWith;
        }
        return null;
    }

    public final Asn1PrimitiveNode explicitPrimitiveWith(int tag) {
        Asn1Node asn1NodeExplicitNodeWith = explicitNodeWith(tag);
        if (asn1NodeExplicitNodeWith instanceof Asn1PrimitiveNode) {
            return (Asn1PrimitiveNode) asn1NodeExplicitNodeWith;
        }
        return null;
    }

    public final List<Asn1Node> getChildren() {
        return this.children;
    }

    @Override // com.amazon.lastmile.mobile.security.asn1.Asn1Node
    public int getTag() {
        return this.tag;
    }

    @Override // com.amazon.lastmile.mobile.security.asn1.Asn1Node
    public TagClass getTagClass() {
        return this.tagClass;
    }

    public final Asn1PrimitiveNode primitiveAt(int index) {
        Asn1Node asn1NodeNodeAt = nodeAt(index);
        if (asn1NodeNodeAt instanceof Asn1PrimitiveNode) {
            return (Asn1PrimitiveNode) asn1NodeNodeAt;
        }
        return null;
    }

    public final Asn1PrimitiveNode primitiveWith(int tag) {
        Asn1Node asn1NodeNodeWith = nodeWith(tag);
        if (asn1NodeNodeWith instanceof Asn1PrimitiveNode) {
            return (Asn1PrimitiveNode) asn1NodeNodeWith;
        }
        return null;
    }
}
