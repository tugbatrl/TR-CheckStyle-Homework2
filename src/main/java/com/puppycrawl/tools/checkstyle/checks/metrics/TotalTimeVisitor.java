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

import java.util.Locale;

// New Visitor
/**
 * Visitor that sums the execution time of the visited checks.
 */
public final class TotalTimeVisitor extends TimedCheckVisitor {

    /** Number of nanoseconds in one second. */
    private static final double NANOS_PER_SECOND = 1_000_000_000.0;

    /** Total time of the ClassFanOutComplexity check. */
    private long fanOutNanos;

    /** Total time of the CyclomaticComplexity check. */
    private long cyclomaticNanos;

    @Override
    public void visit(ClassFanOutComplexityCheck check) {
        super.visit(check);
        fanOutNanos += check.getElapsedNanos();
    }

    @Override
    public void visit(CyclomaticComplexityCheck check) {
        super.visit(check);
        cyclomaticNanos += check.getElapsedNanos();
    }

    @Override
    public String getReport() {
        return String.format(Locale.ROOT,
                "total time in check ClassFanOutComplexity = %.6f seconds%n"
                + "total time in check CyclomaticComplexity = %.6f seconds%n",
                fanOutNanos / NANOS_PER_SECOND,
                cyclomaticNanos / NANOS_PER_SECOND);
    }

}
