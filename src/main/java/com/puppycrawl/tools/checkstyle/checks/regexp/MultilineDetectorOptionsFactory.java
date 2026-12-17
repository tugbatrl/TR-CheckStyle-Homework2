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

package com.puppycrawl.tools.checkstyle.checks.regexp;

import com.puppycrawl.tools.checkstyle.api.AbstractViolationReporter;

// New Factory
/**
 * Creates the options of a multi-line detector, the regular expression is
 * compiled with the given flags.
 */
public final class MultilineDetectorOptionsFactory extends DetectorOptionsFactory {

    /** Flags to compile the regular expression with. */
    private final int compileFlags;

    /**
     * Creates a new {@code MultilineDetectorOptionsFactory} instance.
     *
     * @param compileFlags flags to compile the regular expression with
     */
    public MultilineDetectorOptionsFactory(int compileFlags) {
        this.compileFlags = compileFlags;
    }

    @Override
    public DetectorOptions createOptions(AbstractViolationReporter reporter,
            String format, String message, int minimum, int maximum, boolean ignoreCase) {
        return new DefaultDetectorOptions(reporter, format, message, minimum, maximum,
                NeverSuppress.INSTANCE, createPattern(format, compileFlags, ignoreCase));
    }

}
