///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle: Checks Java source code and other text files for adherence to a set of rules.
// Copyright (C) 2001-2026 the original author or authors.
//
// This library is free software; you can redistribute it and/or
// modify it under the terms of the GNU Lesser General Public
// License as published by the Free Software Foundation; either
// version 2.1 of the License, or (at your option) any later version.
//
// This library is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
// Lesser General Public License for more details.
//
// You should have received a copy of the GNU Lesser General Public
// License along with this library; if not, write to the Free Software
// Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
///////////////////////////////////////////////////////////////////////////////////////////////

package com.puppycrawl.tools.checkstyle.xpath;

import java.util.Collections;
import java.util.List;

import com.puppycrawl.tools.checkstyle.xpath.iterators.ReverseListIterator;

import net.sf.saxon.om.NodeInfo;
import net.sf.saxon.tree.iter.ArrayIterator;
import net.sf.saxon.tree.iter.AxisIterator;
import net.sf.saxon.tree.iter.EmptyIterator;
import net.sf.saxon.tree.iter.SingleNodeIterator;
import net.sf.saxon.tree.util.Navigator;

/**
 * Provider that creates axis iterators for XPath nodes.
 */
public final class AxisIteratorProvider {

    /** Constant for optimization. */
    private static final AbstractNode[] EMPTY_ABSTRACT_NODE_ARRAY = new AbstractNode[0];

    /** Creates the iterators of the descendant axis. */
    private static final AxisIteratorFactory DESCENDANT_FACTORY =
            new DescendantIteratorFactory();

    /** Creates the iterators of the descendant-or-self axis. */
    private static final AxisIteratorFactory DESCENDANT_OR_SELF_FACTORY =
            new DescendantOrSelfIteratorFactory();

    /** Creates the iterators of the following axis. */
    private static final AxisIteratorFactory FOLLOWING_FACTORY =
            new FollowingIteratorFactory();

    /** Creates the iterators of the preceding axis. */
    private static final AxisIteratorFactory PRECEDING_FACTORY =
            new PrecedingIteratorFactory();

    /**
     * Prevents instantiation, all methods are static.
     */
    private AxisIteratorProvider() {
        // no code
    }

    /**
     * Creates the iterator for the child axis.
     *
     * @param node the node whose children are iterated
     * @return iterator over the children, empty if there are none
     */
    public static AxisIterator createChildIterator(AbstractNode node) {
        final AxisIterator result;
        if (node.hasChildNodes()) {
            result = new ArrayIterator.OfNodes<>(
                    node.getChildren().toArray(EMPTY_ABSTRACT_NODE_ARRAY));
        }
        else {
            result = EmptyIterator.ofNodes();
        }
        return result;
    }

    /**
     * Creates the iterator for the descendant axis.
     *
     * @param node the node whose descendants are iterated
     * @return iterator over the descendants, empty if there are none
     */
    public static AxisIterator createDescendantIterator(AbstractNode node) {
        final AxisIterator result;
        if (node.hasChildNodes()) {
            result = DESCENDANT_FACTORY.create(node);
        }
        else {
            result = EmptyIterator.ofNodes();
        }
        return result;
    }

    /**
     * Creates the iterator for the descendant-or-self axis.
     *
     * @param node the node to start from, it is included in the iteration
     * @return iterator over the node itself and its descendants
     */
    public static AxisIterator createDescendantOrSelfIterator(AbstractNode node) {
        return DESCENDANT_OR_SELF_FACTORY.create(node);
    }

    /**
     * Creates the iterator for the ancestor and ancestor-or-self axes.
     *
     * @param node the node whose ancestors are iterated
     * @param includeSelf whether the node itself is included in the iteration
     * @return iterator over the ancestors
     */
    public static AxisIterator createAncestorIterator(AbstractNode node, boolean includeSelf) {
        return new Navigator.AncestorEnumeration(node, includeSelf);
    }

    /**
     * Creates the iterator for the following axis.
     *
     * @param node the node to start from
     * @return iterator over the nodes that follow the given node in document order
     */
    public static AxisIterator createFollowingIterator(AbstractNode node) {
        return FOLLOWING_FACTORY.create(node);
    }

    /**
     * Creates the iterator for the preceding axis.
     *
     * @param node the node to start from
     * @return iterator over the nodes that precede the given node in document order
     */
    public static AxisIterator createPrecedingIterator(AbstractNode node) {
        return PRECEDING_FACTORY.create(node);
    }

    /**
     * Creates an iterator that has no nodes.
     *
     * @return empty iterator
     */
    public static AxisIterator createEmptyIterator() {
        return EmptyIterator.ofNodes();
    }

    /**
     * Creates an iterator over a single node, used for the parent, self and attribute axes.
     *
     * @param node the only node of the iteration, may be {@code null}
     * @return iterator over the given node
     */
    public static AxisIterator createSingleNodeIterator(NodeInfo node) {
        return SingleNodeIterator.makeIterator(node);
    }

    /**
     * Creates the iterator for the following-sibling axis.
     *
     * @param parent the parent of the current node
     * @param indexAmongSiblings index of the current node among the children of the parent
     * @return iterator over the siblings after the current node, empty if there are none
     */
    public static AxisIterator createFollowingSiblingsIterator(AbstractNode parent,
            int indexAmongSiblings) {
        final AxisIterator result;
        final List<AbstractNode> siblings = parent.getChildren();
        if (indexAmongSiblings == siblings.size() - 1) {
            result = EmptyIterator.ofNodes();
        }
        else {
            result = new ArrayIterator.OfNodes<>(
                    siblings.subList(indexAmongSiblings + 1, siblings.size())
                            .toArray(EMPTY_ABSTRACT_NODE_ARRAY));
        }
        return result;
    }

    /**
     * Creates the iterator for the preceding-sibling axis.
     *
     * @param parent the parent of the current node
     * @param indexAmongSiblings index of the current node among the children of the parent
     * @return iterator over the siblings before the current node, empty if there are none
     */
    public static AxisIterator createPrecedingSiblingsIterator(AbstractNode parent,
            int indexAmongSiblings) {
        final AxisIterator result;
        if (indexAmongSiblings == 0) {
            result = EmptyIterator.ofNodes();
        }
        else {
            result = new ReverseListIterator(Collections.unmodifiableList(
                    parent.getChildren().subList(0, indexAmongSiblings)));
        }
        return result;
    }

}