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
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.isNull;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.ErrorHandler;
import org.tquadrat.foundation.lang.Status;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary Some tests for
 *  {@link Status#onSuccess(Consumer)},
 *  {@link Status#onSuccess(Function, ErrorHandler)}
 *  and
 *  {@link Status#onSuccess(Consumer, ErrorHandler)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version TestIsFailure: HexUtils.java 747 2020-12-01 12:40:38Z tquadrat $
 */
@ClassVersion( sourceVersion = "TestIsFailure: HexUtils.java 747 2020-12-01 12:40:38Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.status.TestOnSuccess" )
public class TestOnSuccess extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Some tests for
     *  {@link Status#onSuccess(Consumer)}.}</p>
     */
    @Test
    final void testOnSuccess1()
    {
        skipThreadTest();

        final var target = new ArrayList<String>();

        final var errorCode = new IllegalArgumentException();
        final var result = "result";

        final var action = (Consumer<String>) target::add;

        var candidate = new Status<String,Throwable>( null, errorCode );
        assertNotNull( candidate.errorCode() );
        assertTrue( candidate.isFailure() );

        assertTrue( target.isEmpty() );
        candidate.onSuccess( action );
        assertTrue( target.isEmpty() );

        candidate = new Status<>( result,null );
        assertNull( candidate.errorCode() );
        assertTrue( candidate.isSuccess() );

        assertTrue( target.isEmpty() );
        candidate.onSuccess( action );
        assertFalse( target.isEmpty() );
        assertTrue( target.contains( result ) );
    }   //  testOnSuccess1()

    /**
     *  <p>{@summary Some tests for
     *  {@link Status#onSuccess(Consumer, ErrorHandler)}.}</p>
     */
    @Test
    final void testOnSuccess2()
    {
        skipThreadTest();

        skipThreadTest();

        final var target = new ArrayList<String>();

        final var errorCode = new IllegalArgumentException();
        final Class<? extends RuntimeException> expectedException = errorCode.getClass();
        final var result = "result";

        final var action = (Consumer<String>) target::add;
        final var errorHandler = (ErrorHandler<RuntimeException>) e -> e;

        var candidate = new Status<String,RuntimeException>( null, errorCode );
        assertNotNull( candidate.errorCode() );
        assertTrue( candidate.isFailure() );

        assertTrue( target.isEmpty() );

        assertThrows( expectedException, () -> new Status<String,RuntimeException>( null, errorCode ).onSuccess( action, errorHandler ) );
        assertTrue( target.isEmpty() );

        candidate = new Status<>( result,null );
        assertNull( candidate.errorCode() );
        assertTrue( candidate.isSuccess() );

        assertTrue( target.isEmpty() );
        candidate.onSuccess( action );
        assertFalse( target.isEmpty() );
        assertTrue( target.contains( result ) );
    }   //  testOnSuccess2()

    /**
     *  <p>{@summary Some tests for
     *  {@link Status#onSuccess(Function, ErrorHandler)}.}</p>
     */
    @Test
    final void testOnSuccess3()
    {
        skipThreadTest();

        final RuntimeException errorCode = new IllegalArgumentException();
        final Class<? extends Throwable> expectedException = errorCode.getClass();
        final var result = "result";
        final var expected = result.toUpperCase( ROOT );

        final Function<String,String> conversion = s -> isNull( s ) ? EMPTY_STRING : s.toUpperCase( ROOT );
        final ErrorHandler<RuntimeException> errorHandler = e -> e;

        final var candidate1 = new Status<String,RuntimeException>( null, errorCode );
        assertNotNull( candidate1.errorCode() );
        assertTrue( candidate1.isFailure() );

        assertThrows( expectedException, () -> candidate1.onSuccess( conversion, errorHandler ) );

        final var candidate2 = new Status<>( result,(RuntimeException) null );
        assertNull( candidate2.errorCode() );
        assertTrue( candidate2.isSuccess() );

        final String actual = assertDoesNotThrow( () -> candidate2.onSuccess( conversion, errorHandler ) );
        assertEquals( expected, actual );
    }   //  testOnSuccess3()

    /**
     *  <p>{@summary Some tests for
     *  {@link Status#onSuccess(Consumer)},
     *  {@link Status#onSuccess(Function, ErrorHandler)}
     *  and
     *  {@link Status#onSuccess(Consumer, ErrorHandler)}.}</p>
     */
    @Test
    final void testOnSuccessWithNullArgument()
    {
        skipThreadTest();

        final var errorCode = new IllegalArgumentException();
        final var result = "result";

        final var action = (Consumer<String>) _ -> { /* Does nothing */ };
        final var conversion = (Function<String, String>) s -> isNull( s ) ? EMPTY_STRING : s.toUpperCase( ROOT );
        final var errorHandler = (ErrorHandler<RuntimeException>) e -> e;

        final var candidate1 = new Status<String,RuntimeException>( null, errorCode );
        assertNotNull( candidate1.errorCode() );
        assertTrue( candidate1.isFailure() );

        assertThrows( NullArgumentException.class, () -> candidate1.onSuccess( null ) );
        assertThrows( NullArgumentException.class, () -> candidate1.onSuccess( action, null ) );
        assertThrows( NullArgumentException.class, () -> candidate1.onSuccess( (Consumer<? super String>) null, errorHandler ) );
        assertThrows( NullArgumentException.class, () -> candidate1.onSuccess( conversion, null ) );
        //noinspection TypeParameterExplicitlyExtendsObject
        assertThrows( NullArgumentException.class, () -> candidate1.onSuccess( (Function<? super String, ? extends Object>) null, errorHandler ) );

        //---* For the success case … *----------------------------------------
        final var candidate2 = new Status<>( result, (RuntimeException) null );
        assertNull( candidate2.errorCode() );
        assertTrue( candidate2.isSuccess() );

        assertThrows( NullArgumentException.class, () -> candidate2.onSuccess( null ) );
        assertThrows( NullArgumentException.class, () -> candidate2.onSuccess( action, null ) );
        assertThrows( NullArgumentException.class, () -> candidate2.onSuccess( (Consumer<? super String>) null, errorHandler ) );
        assertThrows( NullArgumentException.class, () -> candidate2.onSuccess( conversion, null ) );
        //noinspection TypeParameterExplicitlyExtendsObject
        assertThrows( NullArgumentException.class, () -> candidate2.onSuccess( (Function<? super String, ? extends Object>) null, errorHandler ) );
    }   //  testOnSuccessWithNullArgument()
}
//  class TestOnSuccess

/*
 *  End of File
 */