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

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.requireNonNull;

import java.util.function.Supplier;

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
 *  <p>{@summary The tests for the methods
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNull(Object)},
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNull(Object, String)}
 *  and
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNull(Object, Supplier)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestRequireNonNull.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestRequireNonNull.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequireNonNull" )
public class TestRequireNonNull extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNull(Object)}.}</p>
     */
    @Test
    final void testRequireNonNull()
    {
        skipThreadTest();

        assertThrows( IllegalArgumentException.class, () -> requireNonNull( null ) );
    }   //  testRequireNonNull()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNull(Object)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#nullTestArgumentProvider" )
    final void testRequireNonNull( final Object candidate )
    {
        skipThreadTest();

        assertSame( candidate, requireNonNull( candidate ) );
    }   //  testRequireNonNull()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNull(Object, String)}.}</p>
     */
    @Test
    final void testRequireNonNullWithMessage()
    {
        skipThreadTest();

        final var message = "message";
        assertThrows( IllegalArgumentException.class, () -> requireNonNull( null, message ) );
    }   //  testRequireNonNullWithMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNull(Object, String)}.}</p>
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#nullTestArgumentProvider" )
    final void testRequireNonNullWithMessage( final Object candidate )
    {
        skipThreadTest();

        assertSame( candidate, requireNonNull( candidate, "message" ) );
    }   //  testRequireNonNullWithMessage()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNull(Object, String)}.}</p>
     */
    @Test
    final void testRequireNonNullWithMessageEmpty()
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> requireNonNull( "value", EMPTY_STRING ) );
    }   //  testRequireNonNullWithMessageEmpty()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNull(Object, String)}.}</p>
     */
    @Test
    final void testRequireNonNullWithMessageNull()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> requireNonNull( "value", (String) null ) );
    }   //  testRequireNonNullWithMessageNull()

    /**
     *  Test method for
     *  {@link Objects#requireNonNull(Object,Supplier)}.
     */
    @Test
    final void testRequireNonNullWithSupplier()
    {
        skipThreadTest();

        assertThrows( IllegalArgumentException.class, () -> requireNonNull( null, () -> "message" ) );
        assertThrows( IllegalArgumentException.class, () -> requireNonNull( null, () -> "message" ) );
        assertThrows( IllegalArgumentException.class, () -> requireNonNull( null, () -> null ) );
    }   //  testRequireNonNullWithSupplier()

    /**
     *  Test method for
     *  {@link Objects#requireNonNull(Object,Supplier)}.
     *
     *  @param  candidate   The value for the test.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#nullTestArgumentProvider" )
    final void testRequireNonNullWithSupplier( final Object candidate )
    {
        skipThreadTest();

        assertSame( candidate, requireNonNull( candidate, () -> "message" ) );

        //---* supplier is allowed to be null *--------------------------------
        assertSame( candidate, requireNonNull( candidate, (Supplier<String>) null ) );

        //---* supplier is allowed to return null *------------------------
        assertSame( candidate, requireNonNull( candidate, () -> null ) );
    }   //  testRequireNonNullWithSupplier()
}
//  class TestRequireNonNull

/*
 *  End of File
 */