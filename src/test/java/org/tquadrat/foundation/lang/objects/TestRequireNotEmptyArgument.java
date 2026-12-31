/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 *
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.lang.objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_String_ARRAY;
import static org.tquadrat.foundation.lang.CommonConstants.NULL_STRING;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary The tests for the methods
 *  {@link org.tquadrat.foundation.lang.Objects#requireNotEmptyArgument(Object, String)}
 *  and
 *  {@link org.tquadrat.foundation.lang.Objects#requireNotEmptyArgument(Optional, String)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestRequireNotEmptyArgument.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestRequireNotEmptyArgument.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequireNotEmptyArgument" )
public class TestRequireNotEmptyArgument extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object, String)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#notEmptyTestArgumentProvider" )
    public final void testRequireNotEmptyArgument1( final Object candidate )
    {
        skipThreadTest();

        assertEquals( candidate, requireNotEmptyArgument( candidate, "message" ) );
        assertSame( candidate, requireNotEmptyArgument( candidate, "message" ) );
    }   //  testRequireNotEmptyArgument1()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object, String)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#emptyTestArgumentProvider" )
    public final void testRequireNotEmptyArgument1WithEmptyArgument( final Object candidate )
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( candidate, "arg" ) );
    }   //  testRequireNotEmptyArgument1WithEmptyArgument()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Optional, String)}.}</p>
     */
    @SuppressWarnings( "OptionalAssignedToNull" )
    @Test
    final void testRequireNotEmptyArgument2()
    {
        skipThreadTest();

        //---* The message is null *-------------------------------------------
        assertThrows( NullArgumentException.class, () -> requireNotEmptyArgument( Optional.of( "value" ), null ) );

        //---* The message is empty *------------------------------------------
        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( Optional.of( "value" ), EMPTY_STRING ) );

        //---* The argument is null *------------------------------------------
        assertThrows( NullArgumentException.class, () -> requireNotEmptyArgument( (Optional<?>) null, "arg" ) );

        //---* The argument is empty *-----------------------------------------
        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( Optional.empty(), "arg" ) );
    }   //  testRequireNotEmptyArgument2()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Optional, String)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#notEmptyTestArgumentProvider" )
    public final void testRequireNotEmptyArgument2( final Object candidate )
    {
        skipThreadTest();

        final var value = Optional.of( candidate );
        assertEquals( candidate, requireNotEmptyArgument( value, "message" ) );
        assertSame( candidate, requireNotEmptyArgument( candidate, "message" ) );
    }   //  testRequireNotEmptyArgument2()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object, String)}.}</p>
     */
    @Test
    final void testRequireNotEmptyArgumentWithBlankMessage()
    {
        skipThreadTest();

        assertThrows( BlankArgumentException.class, () -> requireNotEmptyArgument( "value", " " ) );
        assertThrows( BlankArgumentException.class, () -> requireNotEmptyArgument( Optional.of( "value" ), " " ) );
    }   //  testRequireNotEmptyArgumentWithEmptyMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object, String)}.}</p>
     */
    @Test
    final void testRequireNotEmptyArgumentWithEmptyMessage()
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( "value", EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( Optional.of( "value" ), EMPTY_STRING ) );
    }   //  testRequireNotEmptyArgumentWithEmptyMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object, String)}
     *  and
     *  {@link Objects#requireNotEmptyArgument(Optional, String)}.}</p>
     */
    @SuppressWarnings( "OptionalAssignedToNull" )
    @Test
    final void testRequireNotEmptyArgumentWithNullArgument()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> requireNotEmptyArgument( (Object) null, "arg" ) );
        assertThrows( NullArgumentException.class, () -> requireNotEmptyArgument( (Optional<?>) null, "arg" ) );
    }   //  testRequireNotEmptyArgumentWithNullArgument()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object,String)}
     *  and
     *  {@link Objects#requireNotEmptyArgument(Optional,String)}.}</p>
     */
    @Test
    final void testRequireNotEmptyArgumentWithNullMessage()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> requireNotEmptyArgument( "value", null ) );
        assertThrows( NullArgumentException.class, () -> requireNotEmptyArgument( Optional.of( "value" ), null ) );
    }   //  testRequireNotEmptyArgumentWithNullMessage()

    /**
     *  Test method for
     *  {@link Objects#requireNotEmptyArgument(Object,String)}.
     */
    @SuppressWarnings( "SpellCheckingInspection" )
    @Test
    final void testRequireNotEmptyArgumentWithStringArrayArgument()
    {
        skipThreadTest();

        final var name = "XXmessageXX";
        final var exception = assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( EMPTY_String_ARRAY, name ) );
        assertTrue( exception.getMessage().contains( name ) );

        final var candidate = new String[] {NULL_STRING, EMPTY_STRING, "value"};
        assertTrue( Arrays.deepEquals( candidate, requireNotEmptyArgument( candidate, name ) ) );
    }   //  testRequireNotEmptyArgumentWithStringArrayArgument()
}
//  class TestRequireNotEmptyArgument

/*
 *  End of File
 */