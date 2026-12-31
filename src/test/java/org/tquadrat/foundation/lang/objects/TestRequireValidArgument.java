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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.checkRange;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireValidArgument;
import static org.tquadrat.foundation.lang.Objects.requireValidIntegerArgument;

import java.util.function.Predicate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary Some tests for the method
 *  {@link org.tquadrat.foundation.lang.Objects#requireValidArgument(Object, String, Predicate)}
 *  from
 *  {@link org.tquadrat.foundation.lang.Objects}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestRequireValidArgument.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestRequireValidArgument.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequireValidArgument" )
public class TestRequireValidArgument extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#requireValidArgument(Object, String, Predicate)}.}</p>
     */
    @Test
    final void testRequireValidArgument()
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

        final var name = "name";

        String actual;

        actual = requireValidArgument( validCandidate, name, predicate );
        assertNotNull( actual );
        assertSame( validCandidate, actual );

        actual = requireValidArgument( nullCandidate, name, predicate );
        assertNull( actual );

        assertThrows( IllegalArgumentException.class, () -> requireValidArgument( invalidCandidate, name, predicate ) );
    }   //  testRequireValidArgument()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#requireValidArgument(Object, String, Predicate)}.}</p>
     */
    @Test
    final void testRequireValidArgumentWithEmptyNameArgument()
    {
        skipThreadTest();

        final var candidate = "candidate";
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );

        assertThrows( EmptyArgumentException.class, () -> requireValidArgument( candidate, EMPTY_STRING, predicate ) );
    }   //  testRequireValidArgumentWithEmptyNameArgument()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#requireValidArgument(Object, String, Predicate)}.}</p>
     */
    @Test
    final void testRequireValidArgumentWithNullNameArgument()
    {
        skipThreadTest();

        final var candidate = "candidate";
        final Predicate<String> predicate = s -> isNull( s ) || "valid".equals( s );
        final String name = null;

        assertThrows( NullArgumentException.class, () -> requireValidArgument( candidate, name, predicate ) );
    }   //  testRequireValidArgumentWithNullNameArgument()

    /**
     *  Some tests for the method
     *  {@link org.tquadrat.foundation.lang.Objects#requireValidArgument(Object, String, Predicate)}.
     */
    @Test
    final void testRequireValidArgumentWithNullPredicateArgument()
    {
        skipThreadTest();

        final var candidate = "candidate";
        final Predicate<String> predicate = null;
        final var name = "name";

        assertThrows( NullArgumentException.class, () -> requireValidArgument( candidate, name, predicate ) );
    }   //  testRequireValidArgumentWithNullPredicateArgument()

    /**
     *  Some tests for
     *  {@link org.tquadrat.foundation.lang.Objects#requireValidIntegerArgument(int,String,java.util.function.IntPredicate)}.
     *
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @Test
    final void testRequireValidIntegerArgument() throws Exception
    {
        skipThreadTest();

        assertThrows( IllegalArgumentException.class, () -> requireValidIntegerArgument( 42, "arg", v -> v == checkRange( v, 1, 5 ) ) );
    }   //  testRequireValidIntegerArgument()
}
//  class TestRequireValidArgument

/*
 *  End of File
 */