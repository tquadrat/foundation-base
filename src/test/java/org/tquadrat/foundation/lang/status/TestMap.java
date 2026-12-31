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

package org.tquadrat.foundation.lang.status;

import static java.util.Locale.ROOT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.isNull;

import java.util.function.Function;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.Status;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary Some tests for
 *  {@link Status#map(Function)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version TestIsFailure: HexUtils.java 747 2020-12-01 12:40:38Z tquadrat $
 */
@ClassVersion( sourceVersion = "TestIsFailure: HexUtils.java 747 2020-12-01 12:40:38Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.status.TestMap" )
public class TestMap extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Some tests for
     *  {@link Status#map(Function)}.}</p>
     */
    @Test
    final void testMapFailure()
    {
        skipThreadTest();

        final var errorCode = new IllegalArgumentException();

        final var candidate = new Status<String,Throwable>( null, errorCode );
        assertNotNull( candidate.errorCode() );
        assertTrue( candidate.isFailure() );

        final var actual = candidate.map( s -> isNull( s ) ? EMPTY_STRING : s.toUpperCase( ROOT ) );
        assertNotNull( actual );
        assertTrue( actual.isEmpty() );
    }   //  testMapFailure()

    /**
     *  <p>{@summary Some tests for
     *  {@link Status#map(Function)}.}</p>
     */
    @Test
    final void testMapSuccess()
    {
        skipThreadTest();

        final var candidate = new Status<String,Throwable>( "result",null );
        assertNotNull( candidate.result() );
        final var expected = candidate.result().toUpperCase( ROOT );
        assertNull( candidate.errorCode() );
        assertTrue( candidate.isSuccess() );

        final var actual = candidate.map( s -> isNull( s ) ? EMPTY_STRING : s.toUpperCase( ROOT ) );
        assertNotNull( actual );
        assertTrue( actual.isPresent() );
        assertEquals( expected, actual.get() );
    }   //  testMapSuccess()

    /**
     *  <p>{@summary Some tests for
     *  {@link Status#map(Function)}.}</p>
     */
    @Test
    final void testMapWithNullArgument()
    {
        skipThreadTest();

        final var errorCode = new IllegalArgumentException();
        final var result = "result";

        final var candidate1 = new Status<String,Throwable>( null, errorCode );
        assertNotNull( candidate1.errorCode() );
        assertTrue( candidate1.isFailure() );

        assertThrows( NullArgumentException.class, () -> candidate1.map( null ) );

        final var candidate2 = new Status<>( result, null );
        assertNull( candidate2.errorCode() );
        assertTrue( candidate2.isSuccess() );

        assertThrows( NullArgumentException.class, () -> candidate2.map( null ) );
    }   //  testMapWithNullArgument()
}
//  class TestMap

/*
 *  End of File
 */