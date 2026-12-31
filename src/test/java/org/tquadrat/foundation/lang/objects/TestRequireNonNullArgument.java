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

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary The tests for the method
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNullArgument(Object, String)}
 *  and
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNullArgument(Object, Object, String, String)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestRequireNonNullArgument.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestRequireNonNullArgument.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequireNonNullArgument" )
public class TestRequireNonNullArgument extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, String)}.}</p>
     */
    @Test
    final void testRequireNonNullArgument1()
    {
        skipThreadTest();

        final var arg = "arg";

        assertThrows( NullArgumentException.class, () -> requireNonNullArgument( null, arg ) );
    }   //  testRequireNonNullArgument1()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, Object, String, String)}.}</p>
     */
    @Test
    final void testRequireNonNullArgument2()
    {
        skipThreadTest();

        final var arg1 = "arg1";
        final var arg2 = "arg2";

        assertThrows( NullArgumentException.class, () -> requireNonNullArgument( null, null, arg1, arg2 ) );
    }   //  testRequireNonNullArgument2()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, String)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#nullTestArgumentProvider" )
    final void testRequireNonNullArgument1( final Object candidate )
    {
        skipThreadTest();

        assertSame( candidate, requireNonNullArgument( candidate, "message" ) );
    }   //  testRequireNonNullArgument1()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, Object, String, String)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#nullTestArgumentProvider" )
    final void testRequireNonNullArgument2( final Object candidate )
    {
        skipThreadTest();

        assertSame( candidate, requireNonNullArgument( candidate, "String", "arg1", "arg2" ) );
        assertSame( candidate, requireNonNullArgument( candidate, null, "arg1", "arg2" ) );
        var value = new Object();
        assertSame( value, requireNonNullArgument( value, candidate, "arg1", "arg2" ) );
        value = null;
        assertNull( requireNonNullArgument( value, candidate, "arg1", "arg2" ) );
    }   //  testRequireNonNullArgument2()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, String)}.}</p>
     */
    @Test
    final void testRequireNonNullArgument1WithEmptyMessage()
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> requireNonNullArgument( "value", EMPTY_STRING ) );
    }   //  testRequireNonNullArgument1WithEmptyMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, Object, String, String)}.}</p>
     */
    @Test
    final void testRequireNonNullArgument2WithEmptyMessage()
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> requireNonNullArgument( "value1", "value2", EMPTY_STRING, "arg2" ) );
        assertThrows( EmptyArgumentException.class, () -> requireNonNullArgument( "value1", "value2", "arg1", EMPTY_STRING ) );
    }   //  testRequireNonNullArgument2WithEmptyMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, String)}.}</p>
     */
    @Test
    final void testRequireNonNullArgument1WithNullMessage()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> requireNonNullArgument( "value", null ) );
    }   //  testRequireNonNullArgument1WithNullMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullArgument(Object, Object, String, String)}.}</p>
     */
    @Test
    final void testRequireNonNullArgument2WithNullMessage()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> requireNonNullArgument( "value1", "value2", null, "arg2" ) );
        assertThrows( NullArgumentException.class, () -> requireNonNullArgument( "value1", "value2", "arg1", null ) );
    }   //  testRequireNonNullArgument2WithNullMessage()
}
//  class TestRequireNonNullArgument

/*
 *  End of File
 */