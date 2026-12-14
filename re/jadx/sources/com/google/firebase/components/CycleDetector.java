package com.google.firebase.components;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public class CycleDetector {

    public static class ComponentNode {
        public final Component<?> component;
        public final HashSet dependencies = new HashSet();
        public final HashSet dependents = new HashSet();

        public ComponentNode(Component<?> component) {
            this.component = component;
        }
    }

    public static class Dep {
        public final Qualified<?> anInterface;
        public final boolean set;

        public Dep(Qualified qualified, boolean z2) {
            this.anInterface = qualified;
            this.set = z2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Dep) {
                Dep dep = (Dep) obj;
                if (dep.anInterface.equals(this.anInterface) && dep.set == this.set) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.valueOf(this.set).hashCode() ^ ((this.anInterface.hashCode() ^ 1000003) * 1000003);
        }
    }

    public static void detect(List<Component<?>> list) {
        Set<ComponentNode> graph = toGraph(list);
        Set<ComponentNode> roots = getRoots(graph);
        int i2 = 0;
        while (!roots.isEmpty()) {
            ComponentNode next = roots.iterator().next();
            roots.remove(next);
            i2++;
            for (ComponentNode componentNode : next.dependencies) {
                componentNode.dependents.remove(next);
                if (componentNode.dependents.isEmpty()) {
                    roots.add(componentNode);
                }
            }
        }
        if (i2 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ComponentNode componentNode2 : graph) {
            if (!componentNode2.dependents.isEmpty() && !componentNode2.dependencies.isEmpty()) {
                arrayList.add(componentNode2.component);
            }
        }
        throw new DependencyCycleException("Dependency cycle detected: " + Arrays.toString(arrayList.toArray()));
    }

    private static Set<ComponentNode> getRoots(Set<ComponentNode> set) {
        HashSet hashSet = new HashSet();
        for (ComponentNode componentNode : set) {
            if (componentNode.dependents.isEmpty()) {
                hashSet.add(componentNode);
            }
        }
        return hashSet;
    }

    private static Set<ComponentNode> toGraph(List<Component<?>> list) {
        HashMap map = new HashMap(list.size());
        for (Component<?> component : list) {
            ComponentNode componentNode = new ComponentNode(component);
            for (Qualified<? super Object> qualified : component.providedInterfaces) {
                Dep dep = new Dep(qualified, !(component.type == 0));
                if (!map.containsKey(dep)) {
                    map.put(dep, new HashSet());
                }
                Set set = (Set) map.get(dep);
                if (!set.isEmpty() && !dep.set) {
                    throw new IllegalArgumentException("Multiple components provide " + qualified + InstructionFileId.DOT);
                }
                set.add(componentNode);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (ComponentNode componentNode2 : (Set) it.next()) {
                for (Dependency dependency : componentNode2.component.dependencies) {
                    if (dependency.injection == 0) {
                        Set<ComponentNode> set2 = (Set) map.get(new Dep(dependency.anInterface, dependency.type == 2));
                        if (set2 != null) {
                            for (ComponentNode componentNode3 : set2) {
                                componentNode2.dependencies.add(componentNode3);
                                componentNode3.dependents.add(componentNode2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        return hashSet;
    }
}
