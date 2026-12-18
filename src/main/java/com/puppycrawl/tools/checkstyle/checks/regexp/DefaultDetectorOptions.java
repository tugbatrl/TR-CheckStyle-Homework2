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
 * Default implementation of {@link DetectorOptions}.
 * Instances are immutable and are created by a {@link DetectorOptionsFactory}.
 */
public final class DefaultDetectorOptions implements DetectorOptions {

    /** Used for reporting violations. */
    private final AbstractViolationReporter reporter;
    /** Format of the regular expression to check for. */
    private final String format;
    /** The message to report on detection. If blank, then use the format. */
    private final String message;
    /** Minimum number of times regular expression should occur in a file. */
    private final int minimum;
    /** Maximum number of times regular expression should occur in a file. */
    private final int maximum;
    /** Used to determine whether to suppress a detected match. */
    private final MatchSuppressor suppressor;
    /** Pattern created from format, {@code null} if there is no format. */
    private final Pattern pattern;

    /**
     * Creates a new {@code DefaultDetectorOptions} instance.
     *
     * @param reporter used for reporting violations
     * @param format format of the regular expression
     * @param message the message to report on detection, {@code null} is treated as empty
     * @param minimum minimum number of times the regular expression should occur
     * @param maximum maximum number of times the regular expression should occur
     * @param suppressor used to suppress a detected match, {@code null} means never suppress
     * @param pattern pattern created from the format, {@code null} if there is no format
     */
    public DefaultDetectorOptions(AbstractViolationReporter reporter, String format,
            String message, int minimum, int maximum, MatchSuppressor suppressor,
            Pattern pattern) {
        this.reporter = reporter;
        this.format = format;
        this.message = Optional.ofNullable(message).orElse("");
        this.minimum = minimum;
        this.maximum = maximum;
        this.suppressor = Optional.ofNullable(suppressor).orElse(NeverSuppress.INSTANCE);
        this.pattern = pattern;
    }

    @Override
    public String getFormat() {
        return format;
    }

    @Override
    public AbstractViolationReporter getReporter() {
        return reporter;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public int getMinimum() {
        return minimum;
    }

    @Override
    public int getMaximum() {
        return maximum;
    }

    @Override
    public MatchSuppressor getSuppressor() {
        return suppressor;
    }

    @Override
    public Pattern getPattern() {
        return pattern;
    }

}
