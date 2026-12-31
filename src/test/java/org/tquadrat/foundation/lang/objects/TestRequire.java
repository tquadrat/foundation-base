/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.lang.objects;

import static java.lang.String.format;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.require;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary Some tests for the methods
 *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Predicate)},
 *  {@link org.tquadrat.foundation.lang.Objects#require(Object, String, Predicate)},
 *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Supplier, Predicate)}
 *  and
 *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Function, Predicate)}
 *  from
 *  {@link org.tquadrat.foundation.lang.Objects}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestRequire.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestRequire.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequire" )
public class TestRequire extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Predicate)}.}</p>
     */
    @Test
    final void testRequire1()
    {
        skipThreadTest();

        /*
         * null is valid …
         */
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );

        final var validCandidate = "valid";
        assertTrue( predicate.test( validCandidate ) );
        final var invalidCandidate = "invalid";
        assertFalse( predicate.test( invalidCandidate ) );
        final String nullCandidate = null;
        assertTrue( predicate.test( nullCandidate ) );

        String actual;

        actual = require( validCandidate, predicate );
        assertNotNull( actual );
        assertSame( validCandidate, actual );
        actual = require( nullCandidate, predicate );
        assertNull( actual );

        assertThrows( IllegalArgumentException.class, () -> require( invalidCandidate, predicate ) );
    }   //  testRequire1()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, String, Predicate)}.}</p>
     */
    @Test
    final void testRequire2()
    {
        skipThreadTest();

        /*
         * null is valid …
         */
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );

        final var validCandidate = "valid";
        assertTrue( predicate.test( validCandidate ) );
        final var invalidCandidate = "invalid";
        assertFalse( predicate.test( invalidCandidate ) );
        final String nullCandidate = null;
        assertTrue( predicate.test( nullCandidate ) );

        final var message = "message";

        String actual;

        actual = require( validCandidate, message, predicate );
        assertNotNull( actual );
        assertSame( validCandidate, actual );
        actual = require( nullCandidate, message, predicate );
        assertNull( actual );

        assertThrows( IllegalArgumentException.class, () -> require( invalidCandidate, message, predicate ) );
    }   //  testRequire2()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Supplier, Predicate)}.}</p>
     */
    @Test
    final void testRequire3()
    {
        skipThreadTest();

        /*
         * null is valid …
         */
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );

        final var validCandidate = "valid";
        assertTrue( predicate.test( validCandidate ) );
        final var invalidCandidate = "invalid";
        assertFalse( predicate.test( invalidCandidate ) );
        final String nullCandidate = null;
        assertTrue( predicate.test( nullCandidate ) );

        final var message = "message";
        final Supplier<String> messageSupplier = () -> message;

        String actual;

        actual = require( validCandidate, messageSupplier, predicate );
        assertNotNull( actual );
        assertSame( validCandidate, actual );
        actual = require( nullCandidate, messageSupplier, predicate );
        assertNull( actual );

        assertThrows( IllegalArgumentException.class, () -> require( invalidCandidate, messageSupplier, predicate ) );
    }   //  testRequire3()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Function, Predicate)}.}</p>
     */
    @Test
    final void testRequire4()
    {
        skipThreadTest();

        /*
         * null is valid …
         */
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );

        final var validCandidate = "valid";
        assertTrue( predicate.test( validCandidate ) );
        final var invalidCandidate = "invalid";
        assertFalse( predicate.test( invalidCandidate ) );
        final String nullCandidate = null;
        assertTrue( predicate.test( nullCandidate ) );

        final var message = "message";
        final var messageFormat = "%2$s: %1$s";
        final Function<Object,String> messageFunction = v -> format( messageFormat, Objects.toString( v ), message );

        String actual;

        actual = require( validCandidate, messageFunction, predicate );
        assertNotNull( actual );
        assertSame( validCandidate, actual );
        actual = require( nullCandidate, messageFunction, predicate );
        assertNull( actual );

        assertThrows( IllegalArgumentException.class, () -> require( invalidCandidate, messageFunction, predicate ) );
    }   //  testRequire4()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, String, Predicate)}.}</p>
     */
    @Test
    final void testRequireWithNullMessageArgument()
    {
        skipThreadTest();

        final var candidate = "candidate";
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );
        final String message = null;

        assertThrows( NullArgumentException.class, () -> require( candidate, message, predicate ) );
    }   //  testRequireWithNullMessageArgument

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, String, Predicate)}.}</p>
     */
    @Test
    final void testRequireWithEmptyMessageArgument()
    {
        skipThreadTest();

        final var candidate = "candidate";
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );

        assertThrows( EmptyArgumentException.class, () -> require( candidate, EMPTY_STRING, predicate ) );
    }   //  testRequireWithEmptyMessageArgument

    /**
     *  Some tests for the methods
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Predicate)},
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, String, Predicate)},
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Supplier, Predicate)}
     *  and
     *  {@link org.tquadrat.foundation.lang.Objects#require(Object, Function, Predicate)}.
     */
    @Test
    final void testRequireWithNullPredicateArgument()
    {
        skipThreadTest();

        final var candidate = "candidate";
        final Predicate<String> predicate = null;
        final var message = "message";
        final var messageFormat = "%2$s: %1$s";
        final Supplier<String> messageSupplier = () -> message;
        final Function<Object,String> messageFunction = v -> format( messageFormat, Objects.toString( v ), message );

        assertThrows( NullArgumentException.class, () -> require( candidate, predicate ) );
        assertThrows( NullArgumentException.class, () -> require( candidate, message, predicate ) );
        assertThrows( NullArgumentException.class, () -> require( candidate, messageSupplier, predicate ) );
        assertThrows( NullArgumentException.class, () -> require( candidate, messageFunction, predicate ) );
    }   //  testRequireWithNullPredicateArgument
}
//  class TestRequire

/*
 *  End of File
 */