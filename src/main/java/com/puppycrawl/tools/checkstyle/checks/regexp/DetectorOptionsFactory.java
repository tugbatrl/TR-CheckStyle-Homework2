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

import java.util.Optional;
import java.util.regex.Pattern;

import com.puppycrawl.tools.checkstyle.api.AbstractViolationReporter;

// New Factory
/**
 * Creator of the factory method pattern. Every subclass decides which
 * options, for example compile flags or suppressor, the created
 * {@link DetectorOptions} get.
 */
public abstract class DetectorOptionsFactory {

    /**
     * Factory method that creates the options of a detector.
     *
     * @param reporter used for reporting violations
     * @param format format of the regular expression
     * @param message the message to report on detection
     * @param minimum minimum number of times the regular expression should occur
     * @param maximum maximum number of times the regular expression should occur
     * @param ignoreCase whether to ignore case when matching
     * @return the created options
     */
    public abstract DetectorOptions createOptions(AbstractViolationReporter reporter,
            String format, String message, int minimum, int maximum, boolean ignoreCase);

    /**
     * Creates the pattern of the given format.
     *
     * @param format format of the regular expression, may be {@code null}
     * @param compileFlags flags to compile the regular expression with
     * @param ignoreCase whether to ignore case when matching
     * @return the pattern, {@code null} if there is no format
     */
    protected static Pattern createPattern(String format, int compileFlags,
            boolean ignoreCase) {
        int options = compileFlags;
        if (ignoreCase) {
            options |= Pattern.CASE_INSENSITIVE;
        }
        final int finalOptions = options;
        return Optional.ofNullable(format)
                .map(formatValue -> Pattern.compile(formatValue, finalOptions))
                .orElse(null);
    }

}
