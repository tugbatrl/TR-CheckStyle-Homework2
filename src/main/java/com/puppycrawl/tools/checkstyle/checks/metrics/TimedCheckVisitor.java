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

package com.puppycrawl.tools.checkstyle.checks.metrics;

// New Visitor
/**
 * Visitor of the checks whose execution time is measured.
 */
public abstract class TimedCheckVisitor {

    /** Total time of all visited checks. */
    private long totalNanos;

    /**
     * Tells whether an element with this time should be visited.
     *
     * @param nanos time spent in the element
     * @return true if some time was spent
     */
    public final boolean isInterestedIn(long nanos) {
        return nanos > 0;
    }

    /**
     * Visits the ClassFanOutComplexity check.
     *
     * @param check the visited check
     */
    public void visit(ClassFanOutComplexityCheck check) {
        totalNanos += check.getElapsedNanos();
    }

    /**
     * Visits the CyclomaticComplexity check.
     *
     * @param check the visited check
     */
    public void visit(CyclomaticComplexityCheck check) {
        totalNanos += check.getElapsedNanos();
    }

    /**
     * Returns the total time of all visited checks.
     *
     * @return total time in nanoseconds
     */
    public final long getTotalNanos() {
        return totalNanos;
    }

    /**
     * Returns the report of the collected times.
     *
     * @return the report text
     */
    public abstract String getReport();

}
